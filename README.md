# JWorldEdit

**Advanced world editing plugin for Nukkit / Lumi servers.** Provides fast, asynchronous block operations, geometric shape generation, clipboard system, and compressed schematic saving — inspired by WorldEdit for Bukkit.

> **Version:** 1.1.0  
> **Author:** Natro  
> **API:** 1.0.0

---

## Features

- **Selection tools** — Wand-based area selection with `//pos1` and `//pos2`.
- **Block operations** — Set, replace, copy, paste, cut, and delete blocks in your selection.
- **Geometric shapes** — Generate cylinders, hollow cylinders, spheres, hollow spheres, and walls.
- **Clipboard system** — Copy and paste selections with undo/redo support.
- **Schematic system** — Save and load structures as compressed NBT files.
- **Async processing** — All operations run off the main thread for zero server lag.
- **Rotation** — Rotate clipboard contents around any axis.

---

## Installation

1. Build with `./gradlew build` or download the prebuilt jar.
2. Place `JWorldEdit.jar` into your server's `plugins/` folder.
3. Restart the server.

---

## Commands

### Selection

| Command | Description |
|---|---|
| `//pos1` or `//1` | Set first selection position |
| `//pos2` or `//2` | Set second selection position |
| `//wand` | Give the selection wand (axe) |
| `//desel` or `//deselect` | Clear current selection |

### Editing

| Command | Description |
|---|---|
| `//set <block>` | Fill selection with a block |
| `//replace <from> <to>` | Replace blocks in selection |
| `//cut` | Cut selection to clipboard |
| `//copy` | Copy selection to clipboard |
| `//paste` | Paste clipboard at your position |
| `//undo` | Undo the last operation |

### Shapes

| Command | Description |
|---|---|
| `//walls <block>` | Create walls around selection |
| `//cyl <block> <radius>` | Create a cylinder |
| `//hcyl <block> <radius>` | Create a hollow cylinder |
| `//sphere <block> <radius>` | Create a sphere |
| `//hsphere <block> <radius>` | Create a hollow sphere |

### Schematics

| Command | Description |
|---|---|
| `//schem save <name>` | Save selection as a schematic |
| `//schem paste <name>` | Paste a saved schematic |

### Utility

| Command | Description |
|---|---|
| `//rotate <axis> <degrees>` | Rotate clipboard contents |
| `//jump` | Teleport to the targeted block |
| `//thru` | Pass through the targeted block |

---

## Block Specification

Blocks can be specified in these formats:

| Format | Example |
|---|---|
| Numeric ID | `1`, `5:2` |
| Block name | `stone`, `oak_planks` |
| Full name | `minecraft:stone` |

---

## Permissions

| Permission | Default | Description |
|---|---|---|
| `jworldedit.use` | `op` | Use JWorldEdit commands |
| `jworldedit.schematic` | `op` | Save and load schematics |

---

## Building

```bash
./gradlew build
```

The compiled jar is placed in `build/libs/`.

---

## License

MIT License — see [LICENSE](LICENSE).
