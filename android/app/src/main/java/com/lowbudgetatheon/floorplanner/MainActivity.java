package com.lowbudgetatheon.floorplanner;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.provider.DocumentsContract;
import android.provider.MediaStore;
import android.util.Base64;
import android.view.View;
import android.view.Window;
import android.webkit.JavascriptInterface;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;

import androidx.core.content.FileProvider;
import androidx.webkit.WebViewAssetLoader;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.List;

/**
 * A thin shell around the planner in assets/www. Pages load from
 * https://appassets.androidplatform.net so browser storage (plans, notes, photos)
 * works normally and stays on the phone. The "FP" bridge adds: saving exported
 * files where the user picks, sharing them, clipboard copy, the app version and
 * status bar colors. The file picker can also take a photo with the camera.
 * No internet permission: nothing leaves the phone unless the user shares it.
 */
public class MainActivity extends Activity {
    private static final String HOST = "appassets.androidplatform.net";
    private static final String START = "https://" + HOST + "/assets/www/index.html";
    private static final String AUTH = "com.lowbudgetatheon.floorplanner.files";
    private static final int PICK_FILE = 42;
    private static final int SAVE_ONE = 43;
    private static final int SAVE_MANY = 44;

    private WebView web;
    private ValueCallback<Uri[]> fileCallback;
    private Uri cameraUri;
    private List<Out> pending;
    private final Handler ui = new Handler(Looper.getMainLooper());

    /** One file handed over from the page */
    static class Out {
        String name, mime;
        byte[] bytes;
    }

    @Override
    protected void onCreate(Bundle saved) {
        super.onCreate(saved);
        web = new WebView(this);
        boolean night = (getResources().getConfiguration().uiMode & Configuration.UI_MODE_NIGHT_MASK) == Configuration.UI_MODE_NIGHT_YES;
        web.setBackgroundColor(Color.parseColor(night ? "#0C1720" : "#FFFFFF"));
        setContentView(web);

        WebSettings s = web.getSettings();
        s.setJavaScriptEnabled(true);
        s.setDomStorageEnabled(true);
        s.setDatabaseEnabled(true);
        s.setAllowFileAccess(false);
        s.setAllowContentAccess(false);
        s.setTextZoom(100);

        final WebViewAssetLoader loader = new WebViewAssetLoader.Builder()
                .addPathHandler("/assets/", new WebViewAssetLoader.AssetsPathHandler(this))
                .build();
        web.setWebViewClient(new WebViewClient() {
            @Override
            public WebResourceResponse shouldInterceptRequest(WebView view, WebResourceRequest req) {
                return loader.shouldInterceptRequest(req.getUrl());
            }

            @Override
            public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest req) {
                Uri u = req.getUrl();
                if (HOST.equals(u.getHost())) return false;
                try { startActivity(new Intent(Intent.ACTION_VIEW, u)); } catch (Exception ignored) { }
                return true; // outside links open in the phone's browser
            }
        });
        // <input type="file">: photos (gallery or camera, several at once), plan files, tracing images
        web.setWebChromeClient(new WebChromeClient() {
            @Override
            public boolean onShowFileChooser(WebView view, ValueCallback<Uri[]> cb, FileChooserParams params) {
                if (fileCallback != null) fileCallback.onReceiveValue(null);
                fileCallback = cb;
                cameraUri = null;
                String[] acc = params.getAcceptTypes();
                boolean image = acc != null && acc.length > 0 && acc[0] != null && acc[0].startsWith("image");
                boolean multi = params.getMode() == FileChooserParams.MODE_OPEN_MULTIPLE;
                try {
                    Intent pick = new Intent(Intent.ACTION_GET_CONTENT);
                    pick.addCategory(Intent.CATEGORY_OPENABLE);
                    pick.setType(image ? "image/*" : "*/*");
                    if (multi) pick.putExtra(Intent.EXTRA_ALLOW_MULTIPLE, true);
                    Intent chooser = Intent.createChooser(pick, image ? "Add photos" : "Choose a file");
                    if (image) {
                        try {
                            File dir = new File(getCacheDir(), "camera");
                            dir.mkdirs();
                            File f = new File(dir, "photo-" + System.currentTimeMillis() + ".jpg");
                            cameraUri = FileProvider.getUriForFile(MainActivity.this, AUTH, f);
                            Intent cam = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
                            cam.putExtra(MediaStore.EXTRA_OUTPUT, cameraUri);
                            cam.addFlags(Intent.FLAG_GRANT_WRITE_URI_PERMISSION | Intent.FLAG_GRANT_READ_URI_PERMISSION);
                            cam.setClipData(ClipData.newRawUri("photo", cameraUri));
                            chooser.putExtra(Intent.EXTRA_INITIAL_INTENTS, new Intent[]{cam});
                        } catch (Exception e) { cameraUri = null; }
                    }
                    startActivityForResult(chooser, PICK_FILE);
                } catch (Exception e) {
                    fileCallback = null;
                    return false;
                }
                return true;
            }
        });
        web.addJavascriptInterface(new Bridge(), "FP");

        if (saved != null) web.restoreState(saved);
        else web.loadUrl(START);
    }

    @Override
    protected void onActivityResult(int request, int result, Intent data) {
        if (request == PICK_FILE && fileCallback != null) {
            Uri[] picked = null;
            if (result == RESULT_OK) {
                if (data != null && data.getClipData() != null && data.getClipData().getItemCount() > 0
                        && data.getData() == null && !isCamera(data.getClipData())) {
                    ClipData c = data.getClipData();
                    picked = new Uri[c.getItemCount()];
                    for (int i = 0; i < c.getItemCount(); i++) picked[i] = c.getItemAt(i).getUri();
                } else if (data != null && data.getData() != null) {
                    picked = new Uri[]{data.getData()};
                } else if (cameraUri != null) {
                    picked = new Uri[]{cameraUri}; // the camera app wrote straight to our file
                }
            }
            fileCallback.onReceiveValue(picked);
            fileCallback = null;
            return;
        }
        if (request == SAVE_ONE || request == SAVE_MANY) {
            int written = 0;
            if (result == RESULT_OK && data != null && data.getData() != null && pending != null) {
                ContentResolver cr = getContentResolver();
                if (request == SAVE_ONE) {
                    if (write(cr, data.getData(), pending.get(0).bytes)) written = 1;
                } else {
                    Uri tree = data.getData();
                    try {
                        Uri dir = DocumentsContract.buildDocumentUriUsingTree(tree, DocumentsContract.getTreeDocumentId(tree));
                        for (Out o : pending) {
                            Uri doc = DocumentsContract.createDocument(cr, dir, o.mime, o.name);
                            if (doc != null && write(cr, doc, o.bytes)) written++;
                        }
                    } catch (Exception ignored) { }
                }
            }
            boolean cancelled = result != RESULT_OK;
            int total = pending == null ? 0 : pending.size();
            pending = null;
            done(written > 0, cancelled ? "declined" : (written == 0 ? "Couldn't save the file" : (written < total ? "Saved " + written + " of " + total : "")));
            return;
        }
        super.onActivityResult(request, result, data);
    }

    private boolean isCamera(ClipData c) {
        return cameraUri != null && c.getItemCount() == 1 && cameraUri.equals(c.getItemAt(0).getUri());
    }

    private static boolean write(ContentResolver cr, Uri uri, byte[] bytes) {
        try (OutputStream os = cr.openOutputStream(uri, "w")) {
            if (os == null) return false;
            os.write(bytes);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    /** Tells the page how a save or share went */
    private void done(boolean ok, String msg) {
        String m = JSONObject.quote(msg == null ? "" : msg);
        ui.post(() -> web.evaluateJavascript("window.__fpDone && window.__fpDone(" + ok + "," + m + ")", null));
    }

    private static List<Out> parse(String json) throws Exception {
        JSONArray a = new JSONArray(json);
        List<Out> list = new ArrayList<>();
        for (int i = 0; i < a.length(); i++) {
            JSONObject o = a.getJSONObject(i);
            Out f = new Out();
            f.name = o.optString("name", "export");
            f.mime = o.optString("mime", "application/octet-stream");
            f.bytes = Base64.decode(o.optString("b64", ""), Base64.DEFAULT);
            list.add(f);
        }
        return list;
    }

    @Override
    protected void onSaveInstanceState(Bundle out) {
        super.onSaveInstanceState(out);
        web.saveState(out);
    }

    @Override
    public void onBackPressed() {
        // The page closes dialogs, drawing, selection and room focus first; otherwise the app closes.
        web.evaluateJavascript("(window.fpBack && window.fpBack()) === true", v -> {
            if (!"true".equals(v)) leave();
        });
    }

    private void leave() { super.onBackPressed(); }

    @Override
    protected void onDestroy() {
        web.destroy();
        super.onDestroy();
    }

    class Bridge {
        @JavascriptInterface
        public String version() {
            try { return getPackageManager().getPackageInfo(getPackageName(), 0).versionName; }
            catch (Exception e) { return ""; }
        }

        @JavascriptInterface
        public void copy(String text) {
            ClipboardManager cm = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
            if (cm != null) cm.setPrimaryClip(ClipData.newPlainText("Floor Planner", text));
        }

        /* Save exported files: one file → pick its name and place; several → pick a folder */
        @JavascriptInterface
        public void saveFiles(String json) {
            ui.post(() -> {
                try {
                    pending = parse(json);
                    if (pending.isEmpty()) { pending = null; done(false, "Nothing to save"); return; }
                    Intent i;
                    if (pending.size() == 1) {
                        i = new Intent(Intent.ACTION_CREATE_DOCUMENT);
                        i.addCategory(Intent.CATEGORY_OPENABLE);
                        i.setType(pending.get(0).mime);
                        i.putExtra(Intent.EXTRA_TITLE, pending.get(0).name);
                        startActivityForResult(i, SAVE_ONE);
                    } else {
                        i = new Intent(Intent.ACTION_OPEN_DOCUMENT_TREE);
                        startActivityForResult(i, SAVE_MANY);
                    }
                } catch (Exception e) {
                    pending = null;
                    done(false, "Couldn't save the file");
                }
            });
        }

        /* Share exported files with another app (Drive, email, messages…) */
        @JavascriptInterface
        public void share(String json) {
            ui.post(() -> {
                try {
                    List<Out> files = parse(json);
                    File dir = new File(getCacheDir(), "share");
                    dir.mkdirs();
                    File[] old = dir.listFiles();
                    if (old != null) for (File f : old) f.delete();
                    ArrayList<Uri> uris = new ArrayList<>();
                    String type = null;
                    for (Out o : files) {
                        File f = new File(dir, o.name.replaceAll("[\\\\/:*?\"<>|]", " "));
                        try (FileOutputStream fo = new FileOutputStream(f)) { fo.write(o.bytes); }
                        uris.add(FileProvider.getUriForFile(MainActivity.this, AUTH, f));
                        type = type == null ? o.mime : (type.equals(o.mime) ? type : "*/*");
                    }
                    if (uris.isEmpty()) { done(false, "Nothing to share"); return; }
                    Intent send;
                    if (uris.size() == 1) {
                        send = new Intent(Intent.ACTION_SEND);
                        send.putExtra(Intent.EXTRA_STREAM, uris.get(0));
                    } else {
                        send = new Intent(Intent.ACTION_SEND_MULTIPLE);
                        send.putParcelableArrayListExtra(Intent.EXTRA_STREAM, uris);
                    }
                    send.setType(type);
                    ClipData clip = ClipData.newRawUri("export", uris.get(0));
                    for (int i = 1; i < uris.size(); i++) clip.addItem(new ClipData.Item(uris.get(i)));
                    send.setClipData(clip);
                    send.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
                    startActivity(Intent.createChooser(send, "Share export"));
                    done(true, "");
                } catch (Exception e) {
                    done(false, "Couldn't share the file");
                }
            });
        }

        @JavascriptInterface
        public void setBarColor(final String hex, final boolean light) {
            ui.post(() -> {
                try {
                    int c = Color.parseColor(hex);
                    Window w = getWindow();
                    w.setStatusBarColor(c);
                    w.setNavigationBarColor(c);
                    View dv = w.getDecorView();
                    int lightFlags = View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR | View.SYSTEM_UI_FLAG_LIGHT_NAVIGATION_BAR;
                    int f = dv.getSystemUiVisibility();
                    dv.setSystemUiVisibility(light ? (f | lightFlags) : (f & ~lightFlags));
                } catch (Exception ignored) { }
            });
        }
    }
}
