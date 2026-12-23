package dev.dsh.jemicompatfix;

import dev.emi.emi.jemi.impl.JemiTooltipBuilder;
import dev.emi.emi.jemi.impl.extras.JemiWidgetBuilder;
import mezz.jei.api.gui.drawable.IDrawable;
import mezz.jei.api.gui.placement.HorizontalAlignment;
import mezz.jei.api.gui.placement.IPlaceable;
import mezz.jei.api.gui.placement.VerticalAlignment;
import mezz.jei.api.gui.widgets.IButtonWidget;
import mezz.jei.api.gui.widgets.ICycleButtonWidget;
import mezz.jei.api.gui.widgets.IDrawableWidget;
import mezz.jei.api.gui.widgets.IRecipeWidgetTooltipCallback;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipComponent;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.FormattedText;
import net.minecraft.world.inventory.tooltip.TooltipComponent;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;

public final class JemiDrawableWidgetAdapter implements IDrawableWidget {
    private final JemiWidgetBuilder backing;
    private IRecipeWidgetTooltipCallback tooltipCallback;
    private boolean tooltipRegistered;
    private final List<JemiWidgetBuilder> ownerWidgets;

    public JemiDrawableWidgetAdapter(IPlaceable<?> placeable, List<JemiWidgetBuilder> ownerWidgets) {
        this.ownerWidgets = ownerWidgets;
        if (placeable instanceof JemiWidgetBuilder wb) {
            this.backing = wb;
        } else {
            this.backing = new JemiWidgetBuilder(
                placeable != null ? placeable.getWidth() : 0,
                placeable != null ? placeable.getHeight() : 0,
                (b, holder) -> {}
            );
        }
    }

    public static int computeAlignedX(int areaX, int areaWidth, int width, HorizontalAlignment align) {
        if (align == null) return areaX;
        return areaX + align.getXPos(areaWidth, width);
    }

    public static int computeAlignedY(int areaY, int areaHeight, int height, VerticalAlignment align) {
        if (align == null) return areaY;
        return areaY + align.getYPos(areaHeight, height);
    }

    private void ensureTooltipWidgetRegistered() {
        if (tooltipRegistered || ownerWidgets == null) {
            return;
        }
        tooltipRegistered = true;
        ownerWidgets.add(new JemiWidgetBuilder(0, 0, (ignored, holder) -> {
            if (tooltipCallback == null) {
                return;
            }
            int w = Math.max(0, backing.width);
            int h = Math.max(0, backing.height);
            if (w <= 0 || h <= 0) {
                return;
            }
            holder.addTooltip((mx, my) -> {
                if (tooltipCallback == null) {
                    return Collections.emptyList();
                }
                JemiTooltipBuilder tb = new JemiTooltipBuilder();
                tooltipCallback.onTooltip(tb);
                return tb.tooltip;
            }, backing.x, backing.y, w, h);
        }));
    }

    @Override
    public IDrawableWidget setPosition(int x, int y) {
        backing.setPosition(x, y);
        return this;
    }

    @Override
    public IDrawableWidget setPosition(
        int areaX, int areaY, int areaWidth, int areaHeight,
        HorizontalAlignment horizontalAlignment, VerticalAlignment verticalAlignment
    ) {
        int x = computeAlignedX(areaX, areaWidth, backing.width, horizontalAlignment);
        int y = computeAlignedY(areaY, areaHeight, backing.height, verticalAlignment);
        backing.setPosition(x, y);
        return this;
    }

    @Override
    public int getWidth() {
        return backing.getWidth();
    }

    @Override
    public int getHeight() {
        return backing.getHeight();
    }

    @Override
    public IDrawableWidget setTooltip(FormattedText text) {
        return setTooltip(tb -> {
            if (text != null) tb.add(text);
        });
    }

    @Override
    public IDrawableWidget setTooltip(Collection<? extends FormattedText> lines) {
        return setTooltip(tb -> {
            if (lines != null) tb.addAll(lines);
        });
    }

    @Override
    public IDrawableWidget setTooltip(TooltipComponent component) {
        return setTooltip(tb -> {
            if (component != null) tb.add(component);
        });
    }

    @Override
    public IDrawableWidget setTooltip(IRecipeWidgetTooltipCallback callback) {
        this.tooltipCallback = callback;
        ensureTooltipWidgetRegistered();
        return this;
    }

    public static ClientTooltipComponent toClientTooltip(FormattedText text) {
        Component comp = (text instanceof Component c) ? c : Component.m_237113_(text.getString());
        return ClientTooltipComponent.m_169948_(comp.m_7532_());
    }

    public static Component toComponent(FormattedText text) {
        return (text instanceof Component c) ? c : Component.m_237113_(text.getString());
    }

    /** Minimal safe stub for JEI 15.75 button widgets when called by JEI plugins under EMI. */
    public static class StubButtonWidget<THIS extends IButtonWidget<THIS>> implements IButtonWidget<THIS> {
        protected final int width;
        protected final int height;
        protected int x;
        protected int y;

        public StubButtonWidget(int width, int height) {
            this.width = width;
            this.height = height;
        }

        @SuppressWarnings("unchecked")
        protected THIS self() {
            return (THIS) this;
        }

        @Override
        public THIS setPosition(int x, int y) {
            this.x = x;
            this.y = y;
            return self();
        }

        @Override
        public THIS setPosition(int ax, int ay, int aw, int ah, HorizontalAlignment h, VerticalAlignment v) {
            this.x = computeAlignedX(ax, aw, width, h);
            this.y = computeAlignedY(ay, ah, height, v);
            return self();
        }

        @Override
        public int getWidth() {
            return width;
        }

        @Override
        public int getHeight() {
            return height;
        }

        @Override
        public THIS setTooltip(FormattedText text) { return self(); }

        @Override
        public THIS setTooltip(Collection<? extends FormattedText> lines) { return self(); }

        @Override
        public THIS setTooltip(TooltipComponent component) { return self(); }

        @Override
        public THIS setTooltip(IRecipeWidgetTooltipCallback callback) { return self(); }

        @Override
        public THIS setMessage(Component message) { return self(); }

        @Override
        public THIS setIcon(IDrawable icon) { return self(); }

        @Override
        public THIS setActive(boolean active) { return self(); }

        @Override
        public THIS setVisible(boolean visible) { return self(); }
    }

    public static final class StubCycleButtonWidget<T>
        extends StubButtonWidget<ICycleButtonWidget<T>>
        implements ICycleButtonWidget<T> {
        private T value;
        private final Consumer<T> onChanged;

        public StubCycleButtonWidget(T initialValue, int width, int height, Consumer<T> onChanged) {
            super(width, height);
            this.value = initialValue;
            this.onChanged = onChanged;
        }

        @Override
        public ICycleButtonWidget<T> setMessage(Function<T, Component> messageFunction) { return this; }

        @Override
        public ICycleButtonWidget<T> setIcon(Function<T, IDrawable> iconFunction) { return this; }

        @Override
        public T getValue() { return value; }

        @Override
        public ICycleButtonWidget<T> setValue(T value) {
            this.value = value;
            if (onChanged != null) {
                onChanged.accept(value);
            }
            return this;
        }
    }
}
