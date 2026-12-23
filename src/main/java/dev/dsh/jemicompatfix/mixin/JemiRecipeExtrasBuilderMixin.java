package dev.dsh.jemicompatfix.mixin;

import dev.dsh.jemicompatfix.JemiDrawableWidgetAdapter;
import dev.emi.emi.jemi.impl.extras.JemiWidgetBuilder;
import mezz.jei.api.gui.drawable.IDrawable;
import mezz.jei.api.gui.placement.IPlaceable;
import mezz.jei.api.gui.widgets.IButtonWidget;
import mezz.jei.api.gui.widgets.ICycleButtonWidget;
import mezz.jei.api.gui.widgets.IDrawableWidget;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.Shadow;

import java.util.List;
import java.util.function.Consumer;

@Pseudo
@Mixin(targets = "dev.emi.emi.jemi.impl.extras.JemiRecipeExtrasBuilder", remap = false)
public abstract class JemiRecipeExtrasBuilderMixin {

    @Shadow(remap = false)
    public List<JemiWidgetBuilder> widgets;

    @Shadow(remap = false)
    public abstract IPlaceable<?> addDrawable(IDrawable drawable);

    @Shadow(remap = false)
    public abstract IPlaceable<?> addRecipeArrow();

    @Shadow(remap = false)
    public abstract IPlaceable<?> addRecipePlusSign();

    @Shadow(remap = false)
    public abstract IPlaceable<?> addAnimatedRecipeArrow(int cookTime);

    @Shadow(remap = false)
    public abstract IPlaceable<?> addAnimatedRecipeFlame(int burnTime);

    public IDrawableWidget addDrawableWidget(IDrawable drawable) {
        return new JemiDrawableWidgetAdapter(addDrawable(drawable), this.widgets);
    }

    public IDrawableWidget addTooltipArea(int x, int y, int width, int height) {
        JemiWidgetBuilder wb = new JemiWidgetBuilder(width, height, (b, holder) -> {});
        wb.setPosition(x, y);
        this.widgets.add(wb);
        return new JemiDrawableWidgetAdapter(wb, this.widgets);
    }

    public IDrawableWidget addRecipeArrowWidget() {
        return new JemiDrawableWidgetAdapter(addRecipeArrow(), this.widgets);
    }

    public IDrawableWidget addRecipePlusSignWidget() {
        return new JemiDrawableWidgetAdapter(addRecipePlusSign(), this.widgets);
    }

    public IDrawableWidget addAnimatedRecipeArrowWidget(int cookTime) {
        return new JemiDrawableWidgetAdapter(addAnimatedRecipeArrow(cookTime), this.widgets);
    }

    public IDrawableWidget addAnimatedRecipeFlameWidget(int burnTime) {
        return new JemiDrawableWidgetAdapter(addAnimatedRecipeFlame(burnTime), this.widgets);
    }

    public IButtonWidget<?> addButton(int width, int height, Runnable onPress) {
        return new JemiDrawableWidgetAdapter.StubButtonWidget<>(width, height);
    }

    public <T> ICycleButtonWidget<T> addCycleButton(
        List<T> values, T initialValue, int width, int height, Consumer<T> onValueChanged
    ) {
        return new JemiDrawableWidgetAdapter.StubCycleButtonWidget<>(initialValue, width, height, onValueChanged);
    }
}
