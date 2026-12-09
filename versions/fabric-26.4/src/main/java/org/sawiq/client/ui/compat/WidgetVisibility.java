package org.sawiq.client.ui.compat;

import net.minecraft.client.gui.components.AbstractWidget;

/** Widget visibility, which Minecraft 26.4 moved behind accessors. */
public final class WidgetVisibility {
    private WidgetVisibility() {
    }

    public static boolean isVisible(AbstractWidget widget) {
        return widget.isVisible();
    }

    public static void setVisible(AbstractWidget widget, boolean visible) {
        widget.setVisible(visible);
    }
}
