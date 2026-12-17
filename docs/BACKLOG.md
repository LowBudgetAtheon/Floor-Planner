# Feature backlog

Living list of what Floor Planner could do next. Tick items off as they ship, move
anything to **Up next** when it's time to build it, and add new ideas anywhere.

Sizes: **S** = small tweak · **M** = a feature · **L** = a big project

## Up next

- [ ] **Fix 3D flicker** — pieces and walls pop in and out of view while turning the 3D view, because pieces are drawn in the wrong order. Switch to proper depth handling (WebGL with a depth buffer) so nearer things always cover farther ones. **M**
- [ ] **Detailed 3D models** — real shapes instead of plain boxes: beds with mattress, pillows and headboard; sofas and chairs with seat, back and arms; tables and desks with legs; shelves with shelf boards; doors, windows with frames and sills, stair treads. Custom sketched pieces built up from their shapes. **L**
- [ ] **Fix overlapping buttons on the plan** — on a phone, the "Select area" and "Library ›" buttons sit on top of the layout tabs. Move them below the tabs or into the toolbar. **S**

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

### Shipped in 1.1

- **Floors**: the app opens to Main Floor, 2nd Floor or Basement. Each floor has its own base layout and layout tabs; Fresh layout and Reset go back to that floor's base. Import a traced plan as a floor's base, or use any layout as the base. The traced-image underlay is gone. Main Floor base traced from the cleaned first-floor plan; Basement starts empty until its base is ready.
- **Views**: 3D view (orbit, walk-around, low walls) with Save picture; wall elevation with Save picture; ceiling heights and sloped ceilings per room (hatched on the plan); floor finish and wall colour per room (plan, exports and 3D)
- **Layouts**: layout differences (ignores small nudges, shows changes on the plan); before/after slider; compare side by side (swipe on a phone); shells of walls and openings; dated snapshots with restore; drag tabs to reorder, move left/right, duplicate
- **Wiring and HVAC**: circuits with colours and names; runs that stay attached to outlets and other pieces; quick runs between two points, shortest path or following walls through doorways
- **Editing**: multi-select (Shift-drag, Shift-click, Select area, Ctrl+A) with move, rotate, duplicate, delete, lock and layer; copy and paste between tabs and floors; lock pieces and walls; align and space evenly; undo for layer changes; clearance warnings (door swings, walkways, too tall for the ceiling); find on plan; fold the library away (optionally when a piece is selected)
- **Library**: favourites and recently used; height and off-the-floor height for every piece; export and import your sketched pieces; cat trees, litter boxes, feeding station, cat shelves, cat bridge, cat house in a new Pets category
- **Notes**: checklists per room; photos and a product link on any piece; mark up photos with arrows, circles and a pen; search notes across every floor and layout
- **Phone**: full-screen plan mode (plan on top, library or tools below); long-press menu on a piece; backup reminder; direct PDF export
- **Housekeeping**: build actions moved to checkout, setup-node, setup-java and upload-artifact v5

