package dev.dsh.jemicompatfix.mixin;

import dev.dsh.jemicompatfix.JemiDrawableWidgetAdapter;
import mezz.jei.api.gui.ingredient.IRecipeSlotDrawable;
import mezz.jei.api.gui.placement.HorizontalAlignment;
import mezz.jei.api.gui.placement.VerticalAlignment;
import mezz.jei.api.gui.widgets.IScrollGridWidget;
import mezz.jei.api.gui.widgets.ScrollbarVisibility;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.Shadow;

import java.util.List;

@Pseudo
@Mixin(targets = "dev.emi.emi.jemi.impl.extras.JemiScrollGridWidget", remap = false)
public abstract class JemiScrollGridWidgetMixin {

    @Shadow(remap = false)
    public List<IRecipeSlotDrawable> slots;

    @Shadow(remap = false)
    public int width;

    @Shadow(remap = false)
    public int height;

    @Shadow(remap = false)
    public abstract IScrollGridWidget setPosition(int x, int y);

    public IScrollGridWidget setPosition(
        int areaX, int areaY, int areaWidth, int areaHeight,
        HorizontalAlignment horizontalAlignment, VerticalAlignment verticalAlignment
    ) {
        int nx = JemiDrawableWidgetAdapter.computeAlignedX(areaX, areaWidth, this.width, horizontalAlignment);
        int ny = JemiDrawableWidgetAdapter.computeAlignedY(areaY, areaHeight, this.height, verticalAlignment);
        return setPosition(nx, ny);
    }

    public IScrollGridWidget setScrollbarVisibility(ScrollbarVisibility visibility) {
        return (IScrollGridWidget) (Object) this;
    }

    public IScrollGridWidget setSlots(List<IRecipeSlotDrawable> slots) {
        if (slots != null) {
            this.slots = slots;
        }
        return (IScrollGridWidget) (Object) this;
    }
}
