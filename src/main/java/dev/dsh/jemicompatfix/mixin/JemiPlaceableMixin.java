package dev.dsh.jemicompatfix.mixin;

import dev.dsh.jemicompatfix.JemiDrawableWidgetAdapter;
import mezz.jei.api.gui.placement.HorizontalAlignment;
import mezz.jei.api.gui.placement.IPlaceable;
import mezz.jei.api.gui.placement.VerticalAlignment;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.Shadow;

@Pseudo
@Mixin(targets = "dev.emi.emi.jemi.impl.extras.JemiPlaceable", remap = false)
public abstract class JemiPlaceableMixin<T extends IPlaceable<T>> {

    @Shadow(remap = false)
    public int width;

    @Shadow(remap = false)
    public int height;

    @Shadow(remap = false)
    public abstract T setPosition(int x, int y);

    public T setPosition(
        int areaX, int areaY, int areaWidth, int areaHeight,
        HorizontalAlignment horizontalAlignment, VerticalAlignment verticalAlignment
    ) {
        int nx = JemiDrawableWidgetAdapter.computeAlignedX(areaX, areaWidth, this.width, horizontalAlignment);
        int ny = JemiDrawableWidgetAdapter.computeAlignedY(areaY, areaHeight, this.height, verticalAlignment);
        return setPosition(nx, ny);
    }
}
