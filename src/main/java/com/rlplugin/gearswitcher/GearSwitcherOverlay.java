package com.rlplugin.gearswitcher;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import javax.inject.Inject;
import net.runelite.api.widgets.WidgetInfo;
import net.runelite.api.widgets.WidgetItem;
import net.runelite.client.ui.overlay.WidgetItemOverlay;

public class GearSwitcherOverlay extends WidgetItemOverlay
{
    private final GearSwitcherPlugin plugin;
    private final GearSwitcherConfig config;

    @Inject
    GearSwitcherOverlay(GearSwitcherPlugin plugin, GearSwitcherConfig config)
    {
        this.plugin = plugin;
        this.config = config;
        showOnInventory();
    }

    @Override
    public void renderItemOverlay(Graphics2D graphics, int itemId, WidgetItem widgetItem)
    {
        if (!plugin.getHighlightedItemIds().contains(itemId))
        {
            return;
        }

        Rectangle bounds = widgetItem.getCanvasBounds();
        if (bounds == null)
        {
            return;
        }

        // Draw filled highlight
        Color fillColor = config.highlightColor();
        graphics.setColor(fillColor);
        graphics.fillRect(bounds.x, bounds.y, bounds.width, bounds.height);

        // Draw border
        Color borderColor = config.highlightBorderColor();
        graphics.setColor(borderColor);
        graphics.drawRect(bounds.x, bounds.y, bounds.width, bounds.height);
    }
}
