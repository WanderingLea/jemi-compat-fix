package dev.dsh.jemicompatfix.mixin;

import dev.dsh.jemicompatfix.JemiDrawableWidgetAdapter;
import mezz.jei.api.gui.builder.IRecipeSlotBuilder;
import mezz.jei.api.gui.drawable.TilingDirection;
import mezz.jei.api.gui.placement.HorizontalAlignment;
import mezz.jei.api.gui.placement.VerticalAlignment;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.Shadow;

@Pseudo
@Mixin(targets = "dev.emi.emi.jemi.impl.JemiRecipeSlotBuilder", remap = false)
public abstract class JemiRecipeSlotBuilderMixin {

    @Shadow(remap = false)
    public abstract IRecipeSlotBuilder setFluidRenderer(long capacity, boolean showCapacity, int width, int height);

    @Shadow(remap = false)
    public abstract IRecipeSlotBuilder setPosition(int x, int y);

    @Shadow(remap = false)
    public abstract int getWidth();

    @Shadow(remap = false)
    public abstract int getHeight();

    public IRecipeSlotBuilder setFluidRenderer(
        long capacity, boolean showCapacity, int width, int height, TilingDirection tilingDirection
    ) {
        return setFluidRenderer(capacity, showCapacity, width, height);
    }

    public IRecipeSlotBuilder setHoverPadding(int top, int bottom, int left, int right) {
        return (IRecipeSlotBuilder) (Object) this;
    }

    public IRecipeSlotBuilder setPosition(
        int areaX, int areaY, int areaWidth, int areaHeight,
        HorizontalAlignment horizontalAlignment, VerticalAlignment verticalAlignment
    ) {
        int nx = JemiDrawableWidgetAdapter.computeAlignedX(areaX, areaWidth, getWidth(), horizontalAlignment);
        int ny = JemiDrawableWidgetAdapter.computeAlignedY(areaY, areaHeight, getHeight(), verticalAlignment);
        return setPosition(nx, ny);
    }
}
