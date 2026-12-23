package dev.dsh.jemicompatfix.mixin;

import mezz.jei.api.gui.widgets.IScrollBoxWidget;
import mezz.jei.api.gui.widgets.ScrollbarVisibility;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;

@Pseudo
@Mixin(targets = "dev.emi.emi.jemi.impl.extras.JemiScrollBoxWidget", remap = false)
public abstract class JemiScrollBoxWidgetMixin {

    public IScrollBoxWidget setScrollbarVisibility(ScrollbarVisibility visibility) {
        return (IScrollBoxWidget) (Object) this;
    }
}
