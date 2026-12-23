package dev.dsh.jemicompatfix.mixin;

import dev.dsh.jemicompatfix.JemiDrawableWidgetAdapter;
import dev.emi.emi.jemi.impl.extras.JemiPlaceable;
import mezz.jei.api.gui.placement.HorizontalAlignment;
import mezz.jei.api.gui.placement.VerticalAlignment;
import mezz.jei.api.gui.widgets.IRecipeWidgetTooltipCallback;
import mezz.jei.api.gui.widgets.ITextWidget;
import net.minecraft.network.chat.FormattedText;
import net.minecraft.world.inventory.tooltip.TooltipComponent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;

import java.util.Collection;

@Pseudo
@Mixin(targets = "dev.emi.emi.jemi.impl.extras.JemiTextWidget", remap = false)
public abstract class JemiTextWidgetMixin {

    public ITextWidget setPosition(int x, int y) {
        JemiPlaceable<?> self = (JemiPlaceable<?>) (Object) this;
        self.x = x;
        self.y = y;
        return (ITextWidget) (Object) this;
    }

    public ITextWidget setPosition(
        int areaX, int areaY, int areaWidth, int areaHeight,
        HorizontalAlignment horizontalAlignment, VerticalAlignment verticalAlignment
    ) {
        JemiPlaceable<?> self = (JemiPlaceable<?>) (Object) this;
        self.x = JemiDrawableWidgetAdapter.computeAlignedX(areaX, areaWidth, self.width, horizontalAlignment);
        self.y = JemiDrawableWidgetAdapter.computeAlignedY(areaY, areaHeight, self.height, verticalAlignment);
        return (ITextWidget) (Object) this;
    }

    public ITextWidget setTooltip(FormattedText text) {
        return (ITextWidget) (Object) this;
    }

    public ITextWidget setTooltip(Collection<? extends FormattedText> lines) {
        return (ITextWidget) (Object) this;
    }

    public ITextWidget setTooltip(TooltipComponent component) {
        return (ITextWidget) (Object) this;
    }

    public ITextWidget setTooltip(IRecipeWidgetTooltipCallback callback) {
        return (ITextWidget) (Object) this;
    }
}
