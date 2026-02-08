package com.rlplugin.gearswitcher;

import com.google.inject.Provides;
import javax.inject.Inject;
import lombok.Getter;
import lombok.extern.slf4j.Slf4j;
import net.runelite.api.Actor;
import net.runelite.api.Client;
import net.runelite.api.GameState;
import net.runelite.api.NPC;
import net.runelite.api.events.AnimationChanged;
import net.runelite.api.events.GameStateChanged;
import net.runelite.api.events.InteractingChanged;
import net.runelite.client.config.ConfigManager;
import net.runelite.client.eventbus.Subscribe;
import net.runelite.client.input.KeyManager;
import net.runelite.client.plugins.Plugin;
import net.runelite.client.plugins.PluginDescriptor;
import net.runelite.client.ui.overlay.OverlayManager;
import net.runelite.client.util.HotkeyListener;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

@Slf4j
@PluginDescriptor(
        name = "Gear Switcher",
        description = "Highlights gear in inventory for quick switching based on combat events and keybinds",
        tags = {"gear", "switch", "combat", "pvm", "pvp", "highlight"}
)
public class GearSwitcherPlugin extends Plugin
{
    @Inject
    private Client client;

    @Inject
    private GearSwitcherConfig config;

    @Inject
    private OverlayManager overlayManager;

    @Inject
    private GearSwitcherOverlay overlay;

    @Inject
    private GearSwitcherLabelOverlay labelOverlay;

    @Inject
    private KeyManager keyManager;

    /**
     * The set of item IDs that should currently be highlighted in the inventory.
     */
    @Getter
    private final Set<Integer> highlightedItemIds = new HashSet<>();

    /**
     * The name of the currently active preset (for overlay display).
     */
    @Getter
    private String activePresetName = "";

    private final HotkeyListener preset1Hotkey = new HotkeyListener(() -> config.preset1Keybind())
    {
        @Override
        public void hotkeyPressed()
        {
            activatePreset(config.preset1Name(), config.preset1ItemIds());
        }
    };

    private final HotkeyListener preset2Hotkey = new HotkeyListener(() -> config.preset2Keybind())
    {
        @Override
        public void hotkeyPressed()
        {
            activatePreset(config.preset2Name(), config.preset2ItemIds());
        }
    };

    private final HotkeyListener preset3Hotkey = new HotkeyListener(() -> config.preset3Keybind())
    {
        @Override
        public void hotkeyPressed()
        {
            activatePreset(config.preset3Name(), config.preset3ItemIds());
        }
    };

    private final HotkeyListener clearHotkey = new HotkeyListener(() -> config.clearKeybind())
    {
        @Override
        public void hotkeyPressed()
        {
            clearHighlights();
        }
    };

    @Override
    protected void startUp()
    {
        overlayManager.add(overlay);
        overlayManager.add(labelOverlay);
        keyManager.registerKeyListener(preset1Hotkey);
        keyManager.registerKeyListener(preset2Hotkey);
        keyManager.registerKeyListener(preset3Hotkey);
        keyManager.registerKeyListener(clearHotkey);
        log.info("Gear Switcher plugin started");
    }

    @Override
    protected void shutDown()
    {
        overlayManager.remove(overlay);
        overlayManager.remove(labelOverlay);
        keyManager.unregisterKeyListener(preset1Hotkey);
        keyManager.unregisterKeyListener(preset2Hotkey);
        keyManager.unregisterKeyListener(preset3Hotkey);
        keyManager.unregisterKeyListener(clearHotkey);
        clearHighlights();
        log.info("Gear Switcher plugin stopped");
    }

    @Provides
    GearSwitcherConfig provideConfig(ConfigManager configManager)
    {
        return configManager.getConfig(GearSwitcherConfig.class);
    }

    @Subscribe
    public void onGameStateChanged(GameStateChanged event)
    {
        if (event.getGameState() == GameState.LOGIN_SCREEN)
        {
            clearHighlights();
        }
    }

    @Subscribe
    public void onInteractingChanged(InteractingChanged event)
    {
        if (!config.autoDetectCombat())
        {
            return;
        }

        Actor source = event.getSource();
        Actor target = event.getTarget();

        // An NPC started targeting the local player
        if (source instanceof NPC && target == client.getLocalPlayer())
        {
            NPC npc = (NPC) source;
            triggerPresetForNpc(npc);
        }
    }

    @Subscribe
    public void onAnimationChanged(AnimationChanged event)
    {
        if (!config.autoDetectCombat())
        {
            return;
        }

        Actor actor = event.getActor();

        // Detect when an NPC targeting us changes animation (attack style switch)
        if (actor instanceof NPC)
        {
            NPC npc = (NPC) actor;
            if (npc.getInteracting() == client.getLocalPlayer())
            {
                int animationId = npc.getAnimation();
                if (animationId != -1)
                {
                    triggerPresetForAnimation(npc, animationId);
                }
            }
        }
    }

    /**
     * Triggers a preset highlight based on NPC name matching.
     */
    private void triggerPresetForNpc(NPC npc)
    {
        String npcName = npc.getName();
        if (npcName == null)
        {
            return;
        }

        String npcNameLower = npcName.toLowerCase();

        if (matchesNpcFilter(config.preset1NpcFilter(), npcNameLower))
        {
            activatePreset(config.preset1Name(), config.preset1ItemIds());
        }
        else if (matchesNpcFilter(config.preset2NpcFilter(), npcNameLower))
        {
            activatePreset(config.preset2Name(), config.preset2ItemIds());
        }
        else if (matchesNpcFilter(config.preset3NpcFilter(), npcNameLower))
        {
            activatePreset(config.preset3Name(), config.preset3ItemIds());
        }
    }

    /**
     * Triggers a preset highlight based on NPC animation IDs.
     * This is useful for bosses that switch attack styles with different animations.
     */
    private void triggerPresetForAnimation(NPC npc, int animationId)
    {
        if (matchesAnimationFilter(config.preset1AnimationIds(), animationId))
        {
            activatePreset(config.preset1Name(), config.preset1ItemIds());
        }
        else if (matchesAnimationFilter(config.preset2AnimationIds(), animationId))
        {
            activatePreset(config.preset2Name(), config.preset2ItemIds());
        }
        else if (matchesAnimationFilter(config.preset3AnimationIds(), animationId))
        {
            activatePreset(config.preset3Name(), config.preset3ItemIds());
        }
    }

    /**
     * Activates a gear preset by parsing the item ID string and highlighting those items.
     */
    private void activatePreset(String presetName, String itemIdString)
    {
        Set<Integer> itemIds = parseItemIds(itemIdString);
        if (itemIds.isEmpty())
        {
            return;
        }

        highlightedItemIds.clear();
        highlightedItemIds.addAll(itemIds);
        activePresetName = presetName;
        log.debug("Activated gear preset: {} with items: {}", presetName, itemIds);
    }

    private void clearHighlights()
    {
        highlightedItemIds.clear();
        activePresetName = "";
    }

    /**
     * Parses a comma-separated string of item IDs into a Set.
     */
    static Set<Integer> parseItemIds(String input)
    {
        if (input == null || input.isBlank())
        {
            return Collections.emptySet();
        }

        Set<Integer> ids = new HashSet<>();
        for (String part : input.split(","))
        {
            String trimmed = part.trim();
            if (!trimmed.isEmpty())
            {
                try
                {
                    ids.add(Integer.parseInt(trimmed));
                }
                catch (NumberFormatException e)
                {
                    log.warn("Invalid item ID in preset config: {}", trimmed);
                }
            }
        }
        return ids;
    }

    private boolean matchesNpcFilter(String filter, String npcNameLower)
    {
        if (filter == null || filter.isBlank())
        {
            return false;
        }
        for (String name : filter.split(","))
        {
            if (npcNameLower.contains(name.trim().toLowerCase()))
            {
                return true;
            }
        }
        return false;
    }

    private boolean matchesAnimationFilter(String animationIds, int animationId)
    {
        if (animationIds == null || animationIds.isBlank())
        {
            return false;
        }
        for (String id : animationIds.split(","))
        {
            String trimmed = id.trim();
            if (!trimmed.isEmpty())
            {
                try
                {
                    if (Integer.parseInt(trimmed) == animationId)
                    {
                        return true;
                    }
                }
                catch (NumberFormatException e)
                {
                    log.warn("Invalid animation ID in config: {}", trimmed);
                }
            }
        }
        return false;
    }
}
