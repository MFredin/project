package com.rlplugin.gearswitcher;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics2D;
import javax.inject.Inject;
import net.runelite.client.ui.overlay.Overlay;
import net.runelite.client.ui.overlay.OverlayPosition;
import net.runelite.client.ui.overlay.OverlayPriority;
import net.runelite.client.ui.overlay.components.PanelComponent;
import net.runelite.client.ui.overlay.components.TitleComponent;

public class GearSwitcherLabelOverlay extends Overlay
{
    private final GearSwitcherPlugin plugin;
    private final GearSwitcherConfig config;
    private final PanelComponent panelComponent = new PanelComponent();

    @Inject
    GearSwitcherLabelOverlay(GearSwitcherPlugin plugin, GearSwitcherConfig config)
    {
        this.plugin = plugin;
        this.config = config;
        setPosition(OverlayPosition.ABOVE_CHATBOX_RIGHT);
        setPriority(OverlayPriority.HIGH);
    }

    @Override
    public Dimension render(Graphics2D graphics)
    {
        String presetName = plugin.getActivePresetName();
        if (!config.showPresetLabel() || presetName == null || presetName.isEmpty())
        {
            return null;
        }

        panelComponent.getChildren().clear();
        panelComponent.getChildren().add(
                TitleComponent.builder()
                        .text("Switch: " + presetName)
                        .color(config.highlightBorderColor())
                        .build()
        );

        return panelComponent.render(graphics);
    }
}
