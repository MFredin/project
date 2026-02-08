package com.rlplugin.gearswitcher;

import net.runelite.client.config.Config;
import net.runelite.client.config.ConfigGroup;
import net.runelite.client.config.ConfigItem;
import net.runelite.client.config.ConfigSection;
import net.runelite.client.config.Keybind;

import java.awt.Color;
import java.awt.event.InputEvent;
import java.awt.event.KeyEvent;

@ConfigGroup("gearswitcher")
public interface GearSwitcherConfig extends Config
{
    // ========== General Settings ==========

    @ConfigSection(
            name = "General",
            description = "General plugin settings",
            position = 0
    )
    String generalSection = "general";

    @ConfigItem(
            keyName = "autoDetectCombat",
            name = "Auto-detect combat events",
            description = "Automatically highlight gear presets when NPCs attack or switch styles",
            section = generalSection,
            position = 0
    )
    default boolean autoDetectCombat()
    {
        return true;
    }

    @ConfigItem(
            keyName = "highlightColor",
            name = "Highlight color",
            description = "Color used to highlight items in inventory",
            section = generalSection,
            position = 1
    )
    default Color highlightColor()
    {
        return new Color(0, 255, 128, 140);
    }

    @ConfigItem(
            keyName = "highlightBorderColor",
            name = "Highlight border color",
            description = "Border color for highlighted items",
            section = generalSection,
            position = 2
    )
    default Color highlightBorderColor()
    {
        return new Color(0, 200, 100, 200);
    }

    @ConfigItem(
            keyName = "showPresetLabel",
            name = "Show preset label",
            description = "Show the active preset name as an overlay",
            section = generalSection,
            position = 3
    )
    default boolean showPresetLabel()
    {
        return true;
    }

    @ConfigItem(
            keyName = "clearKeybind",
            name = "Clear highlights",
            description = "Keybind to clear all highlights",
            section = generalSection,
            position = 4
    )
    default Keybind clearKeybind()
    {
        return new Keybind(KeyEvent.VK_ESCAPE, 0);
    }

    // ========== Preset 1 ==========

    @ConfigSection(
            name = "Preset 1",
            description = "First gear preset configuration",
            position = 10
    )
    String preset1Section = "preset1";

    @ConfigItem(
            keyName = "preset1Name",
            name = "Name",
            description = "Name for this preset (e.g. 'Melee', 'Mage switch')",
            section = preset1Section,
            position = 0
    )
    default String preset1Name()
    {
        return "Preset 1";
    }

    @ConfigItem(
            keyName = "preset1ItemIds",
            name = "Item IDs",
            description = "Comma-separated item IDs to highlight (e.g. 4151,6585,11832)",
            section = preset1Section,
            position = 1
    )
    default String preset1ItemIds()
    {
        return "";
    }

    @ConfigItem(
            keyName = "preset1Keybind",
            name = "Keybind",
            description = "Hotkey to activate this preset",
            section = preset1Section,
            position = 2
    )
    default Keybind preset1Keybind()
    {
        return new Keybind(KeyEvent.VK_F1, InputEvent.SHIFT_DOWN_MASK);
    }

    @ConfigItem(
            keyName = "preset1NpcFilter",
            name = "NPC filter",
            description = "Comma-separated NPC names that trigger this preset on combat",
            section = preset1Section,
            position = 3
    )
    default String preset1NpcFilter()
    {
        return "";
    }

    @ConfigItem(
            keyName = "preset1AnimationIds",
            name = "Animation IDs",
            description = "Comma-separated NPC animation IDs that trigger this preset",
            section = preset1Section,
            position = 4
    )
    default String preset1AnimationIds()
    {
        return "";
    }

    // ========== Preset 2 ==========

    @ConfigSection(
            name = "Preset 2",
            description = "Second gear preset configuration",
            position = 20
    )
    String preset2Section = "preset2";

    @ConfigItem(
            keyName = "preset2Name",
            name = "Name",
            description = "Name for this preset",
            section = preset2Section,
            position = 0
    )
    default String preset2Name()
    {
        return "Preset 2";
    }

    @ConfigItem(
            keyName = "preset2ItemIds",
            name = "Item IDs",
            description = "Comma-separated item IDs to highlight",
            section = preset2Section,
            position = 1
    )
    default String preset2ItemIds()
    {
        return "";
    }

    @ConfigItem(
            keyName = "preset2Keybind",
            name = "Keybind",
            description = "Hotkey to activate this preset",
            section = preset2Section,
            position = 2
    )
    default Keybind preset2Keybind()
    {
        return new Keybind(KeyEvent.VK_F2, InputEvent.SHIFT_DOWN_MASK);
    }

    @ConfigItem(
            keyName = "preset2NpcFilter",
            name = "NPC filter",
            description = "Comma-separated NPC names that trigger this preset on combat",
            section = preset2Section,
            position = 3
    )
    default String preset2NpcFilter()
    {
        return "";
    }

    @ConfigItem(
            keyName = "preset2AnimationIds",
            name = "Animation IDs",
            description = "Comma-separated NPC animation IDs that trigger this preset",
            section = preset2Section,
            position = 4
    )
    default String preset2AnimationIds()
    {
        return "";
    }

    // ========== Preset 3 ==========

    @ConfigSection(
            name = "Preset 3",
            description = "Third gear preset configuration",
            position = 30
    )
    String preset3Section = "preset3";

    @ConfigItem(
            keyName = "preset3Name",
            name = "Name",
            description = "Name for this preset",
            section = preset3Section,
            position = 0
    )
    default String preset3Name()
    {
        return "Preset 3";
    }

    @ConfigItem(
            keyName = "preset3ItemIds",
            name = "Item IDs",
            description = "Comma-separated item IDs to highlight",
            section = preset3Section,
            position = 1
    )
    default String preset3ItemIds()
    {
        return "";
    }

    @ConfigItem(
            keyName = "preset3Keybind",
            name = "Keybind",
            description = "Hotkey to activate this preset",
            section = preset3Section,
            position = 2
    )
    default Keybind preset3Keybind()
    {
        return new Keybind(KeyEvent.VK_F3, InputEvent.SHIFT_DOWN_MASK);
    }

    @ConfigItem(
            keyName = "preset3NpcFilter",
            name = "NPC filter",
            description = "Comma-separated NPC names that trigger this preset on combat",
            section = preset3Section,
            position = 3
    )
    default String preset3NpcFilter()
    {
        return "";
    }

    @ConfigItem(
            keyName = "preset3AnimationIds",
            name = "Animation IDs",
            description = "Comma-separated NPC animation IDs that trigger this preset",
            section = preset3Section,
            position = 4
    )
    default String preset3AnimationIds()
    {
        return "";
    }
}
