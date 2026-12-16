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

## Measuring

- [ ] **Tape measure tool** — drag between two points to read a distance without turning dimensions back on. **S**
- [ ] **Optional dimensions toggle** — a layer for room sizes and wall lengths, off by default. **S**
- [ ] **Scale check** — set the true length of one wall and rescale the whole plan (the plan is currently sized to the 27′ × 24′ blueprint). **M**
- [ ] **Clearance warnings** — show when a door swing or walkway is blocked by furniture. **M**

## Wiring and HVAC

- [ ] **Run lengths and shopping list** — total length per wire, tube and duct type, plus counts of outlets, boxes and fittings, exported as a list. **M**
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

## Library

- [ ] **Favourites and recently used** at the top of the library. **S**
- [ ] **Long thin aquarium** preset (about 3′ × 8–10″) for the planted tank, with a stand. **S**
- [ ] **Item heights** — store a height for every piece (needed for 3D and elevations). **M**
- [ ] **Share custom pieces** — export and import just your sketched pieces. **S**
- [ ] **Cat tree** — library piece (a few sizes: small tower, tall multi-level, corner). **S**

## Notes and planning

- [ ] **Checklists in room notes** — tickable to-dos per room. **S**
- [ ] **Budget per room** — cost per piece or task, with room and floor totals. **M**
- [ ] **Photos on pieces** — attach a product photo or link to a placed item. **S**
- [ ] **Mark up photos** — draw arrows and circles on room photos. **M**
- [ ] **Search notes** across all rooms and tabs. **S**

## Phone app

- [ ] **Full-screen plan mode** — hide the top bar and panels while arranging. **S**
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
