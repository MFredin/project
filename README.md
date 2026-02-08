# Gear Switcher - RuneLite Plugin

A RuneLite plugin that helps you switch gear during combat by highlighting items in your inventory based on combat events and configurable keybinds.

## Features

- **3 configurable gear presets** - Define sets of item IDs to highlight
- **Keybind activation** - Press a hotkey to highlight a gear preset (default: Shift+F1/F2/F3)
- **Combat auto-detection** - Automatically suggest gear switches when:
  - An NPC targets you (filtered by NPC name)
  - An NPC changes attack animation (useful for bosses that switch styles)
- **Visual highlights** - Colored overlay on inventory items you need to equip
- **Preset label overlay** - Shows which preset is currently active
- **Customizable colors** - Configure highlight and border colors

## Configuration

### General Settings
| Setting | Description | Default |
|---------|-------------|---------|
| Auto-detect combat | Trigger presets from NPC events | Enabled |
| Highlight color | Fill color for highlighted items | Green (semi-transparent) |
| Border color | Border color for highlighted items | Dark green |
| Show preset label | Display active preset name | Enabled |
| Clear highlights | Keybind to dismiss highlights | Escape |

### Per-Preset Settings (x3)
| Setting | Description |
|---------|-------------|
| Name | Display name for the preset |
| Item IDs | Comma-separated OSRS item IDs to highlight |
| Keybind | Hotkey to activate this preset |
| NPC filter | Comma-separated NPC names that trigger this preset |
| Animation IDs | Comma-separated NPC animation IDs that trigger this preset |

## Example: Zulrah Gear Switches

1. **Preset 1 "Mage"**: Set item IDs for your mage switch gear, animation IDs for Zulrah's ranged attack
2. **Preset 2 "Range"**: Set item IDs for your range switch gear, animation IDs for Zulrah's mage attack
3. When Zulrah changes attack style, the plugin highlights the gear you need to equip

## Building

```bash
mvn clean package
```

The compiled plugin JAR will be in `target/`.

## Installation

Copy the built JAR into your RuneLite plugins directory, or load it via the RuneLite Plugin Hub (if published).

## Important Note

This plugin does **not** automate any clicks or actions. It only provides visual highlights to assist with manual gear switching, which is compliant with RuneLite and Jagex rules.
