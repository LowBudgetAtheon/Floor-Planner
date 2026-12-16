# Feature backlog

Living list of what Floor Planner could do next. Tick items off as they ship, move
anything to **Up next** when it's time to build it, and add new ideas anywhere.

Sizes: **S** = small tweak · **M** = a feature · **L** = a big project

## Up next

- [ ] _(empty — move items here when you pick them)_

## Views and renders

- [ ] **3D view of a room** — walk-around view built from the walls, doors, windows and furniture (heights per piece). Supports the end goal of render pictures. **L**
- [ ] **Render export** — save a 3D picture of a room alongside the existing PNG / printable exports. **L** (needs the 3D view)
- [ ] **Wall elevation view** — flat side view of one wall showing outlets, shelves, TV height, window sills. **M**
- [ ] **Ceiling heights and slopes** — mark sloped ceilings, knee walls and low spots under the roof so furniture placement accounts for them. **M**
- [ ] **Floor and paint colours per room** — pick a flooring look and wall colour; shows on the plan and in exports. **M**

## Layouts and versions

- [ ] **Floors** — the app opens to a choice of **Main Floor**, **2nd Floor** or **Basement**. Each floor has its own base layout (the traced walls, doors, windows and openings) and its own layout tabs. "Reset this layout" and "Fresh layout" go back to that floor's base. A traced floor plan file from Claude is imported as a floor's base layout. The traced-image underlay option is removed (not needed once a floor is modelled). **L**
- [ ] **Layout differences** — automatic list of what changed between two tabs: walls added, removed or moved, and pieces added, removed or moved. Ignores small nudges (a wall or piece shifted only a few inches) so only real changes show. **M**
- [ ] **Before/after slider** — drag a divider across the plan to compare two layouts. **M**
- [ ] **Shell templates** — save an empty layout (walls, doors, windows and openings only, no furniture) and start new layouts from it. **S**
- [ ] **Snapshots** — save dated versions of a layout and go back to any of them. **M**

## Wiring and HVAC

- [ ] **Circuit tags** — group outlets and runs by breaker circuit and colour them. **M**
- [ ] **Connection points** — runs that stay attached to an outlet or fan when it's moved. **M**
- [ ] **Quick snap wires** — pick a start and an end (e.g. two outlets) and the run draws itself. Options: *shortest path* (straight line, through walls) or *follow walls* (routes along walls and through doorways, with right-angle bends). **M**

## Editing

- [ ] **Multi-select** — drag a box to select several pieces; move, rotate, copy or delete them together. **M**
- [ ] **Copy and paste between layout tabs.** **S**
- [ ] **Lock pieces** — stop finished walls or furniture from being moved by accident. **S**
- [ ] **Align and distribute** — line pieces up along an edge or space them evenly. **S**
- [ ] **Reorder and duplicate layout tabs.** **S**
- [ ] **Undo for layer changes** (show/hide, rename, colour). **S**
- [ ] **Clearance warnings** — show when a door swing or walkway is blocked by furniture. **M**
- [ ] **Find on plan** — type a word (e.g. "outlet") and every matching piece, run or room lights up. **S**
- [ ] **Collapsible library** — fold the library panel away (and optionally fold it automatically when a piece is selected) so the selected piece's tools (rotate, flip, size, layer, delete) are right there, especially on the phone. **S**

## Library

- [ ] **Favourites and recently used** at the top of the library. **S**
- [ ] **Item heights** — store a height for every piece (needed for 3D and elevations). **M**
- [ ] **Share custom pieces** — export and import just your sketched pieces. **S**
- [ ] **Cat tree** — library piece (a few sizes: small tower, tall multi-level, corner). **S**
- [ ] **Pet pieces** — litter box, feeding station, wall-mounted cat shelves and a cat bridge. **S**

## Notes and planning

- [ ] **Checklists in room notes** — tickable to-dos per room. **S**
- [ ] **Photos on pieces** — attach a product photo or link to a placed item. **S**
- [ ] **Mark up photos** — draw arrows and circles on room photos. **M**
- [ ] **Search notes** across all rooms and tabs. **S**

## Phone app

- [ ] **Full-screen plan mode** — hides the top bar. The plan fills the top 75% of the screen; the bottom 25% is a panel that switches between the library and the selected piece's tools (toggle between them). **M**
- [ ] **Long-press menu on a piece** — rotate, duplicate, delete, layer. **S**
- [ ] **Compare layouts side by side** — two tabs next to each other, or swipe between them. **M**
- [ ] **Automatic backup reminder** — prompt to export a JSON backup every so often. **S**
- [ ] **Direct PDF export** instead of the printable HTML page. **M**

## Housekeeping

- [ ] Update the build to `actions/setup-java@v5` and other Node 24 actions (GitHub deprecation warnings). **S**
- [ ] Keep the web planner and the app's `web/index.html` in sync when features are added. **S**

## Shipped

- Traced floor plan with editable walls (corners, sliding walls, drawing, thickness) and room outlines
- Drag-and-drop library: beds, bedroom, bath, utility, seating, tables, storage, display cases, kitchenette, electronics, wire racks, grow room, heat & cool, outlets & power, projector & AV, record players, folding screens, Murphy couch and bed
- Doors, openings, windows and wall features that snap into walls; walls & structure pieces
- Sketch pad for custom pieces
- Resize handles (sides and proportional corner), hide piece names, snap on/off
- Room focus with fade, blur or fog; room renaming; notes with photos
- Layout tabs, layers with custom layers, wiring and HVAC runs with real-size tubing and ducts
- Exports: room picture, legend, notes, photos, every room, whole floor; PNG, printable page, JSON
- Android app with save, share, camera and back button; signed APK published on every change
