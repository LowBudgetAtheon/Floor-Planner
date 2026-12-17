# Setup and maintenance

## One-time: add the signing key to GitHub

The APK is signed with a release key so each new version installs over the old one
and keeps your plans, notes and photos. The key lives in GitHub as Actions secrets;
it is never committed to the repo.

1. On GitHub, open the repo → **Settings** → **Secrets and variables** → **Actions** →
   **New repository secret**.
2. Add these secrets (values are in the `Floor Planner signing key secrets.txt` file from Claude):
   - `ANDROID_KEYSTORE_BASE64`: the long base64 text
   - `ANDROID_KEYSTORE_PASSWORD`: the password
   - `ANDROID_KEY_ALIAS`: `floor`
3. Go to **Actions** → **Build APK** → **Run workflow**.

Keep a private backup of the secrets file (a password manager is ideal). If the key is
lost, future versions can't install over the existing app: you'd have to export your
plan data, uninstall, install the new version and import it again.

## Getting the app

Each build publishes a GitHub Release named "Floor Planner 1.0.N" with the APK attached.
Open **Releases** on the phone, download the `.apk` and open it. Android asks once to
allow installs from the browser.

## Where the data lives

- Plans, layout tabs, layers, notes and your own pieces are kept in the app's storage on
  the phone; room photos are kept in the app's photo store. The app has no internet permission.
- A fresh install opens to a choice of floor. Main Floor and 2nd Floor start from their traced
  base layouts; Basement starts empty until its base is imported with **More → Import base
  layout**. Bring your plans in with **More → Import plan** (a JSON file exported from the
  planner). An older single-floor export goes into the 2nd Floor.

## Exports in the app

**Export** saves PNG pictures, a printable HTML page or plan data (JSON). **Save** asks where
to put the file (or, for several room pictures at once, which folder); **Share** sends it to
another app such as Drive, Gmail or Messages. **Add photos** in a room's notes offers the
gallery or the camera.

## Repo layout

- `web/`: the app (one HTML file plus `fonts.css`). Open `web/index.html` through a local
  web server to try it in a desktop browser; saving falls back to showing the images.
- `android/`: the Android shell (one WebView activity with a small "FP" bridge for saving,
  sharing, the clipboard and the camera).
- `.github/workflows/build-apk.yml`: builds the signed APK and publishes the Release.
  It also bundles the Figtree font so the app looks right offline.
