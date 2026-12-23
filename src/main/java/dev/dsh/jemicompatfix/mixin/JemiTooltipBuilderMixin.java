package dev.dsh.jemicompatfix.mixin;

import com.mojang.datafixers.util.Either;
import dev.dsh.jemicompatfix.JemiDrawableWidgetAdapter;
import mezz.jei.api.runtime.IJeiKeyMapping;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipComponent;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.FormattedText;
import net.minecraft.world.inventory.tooltip.TooltipComponent;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.List;

@Pseudo
@Mixin(targets = "dev.emi.emi.jemi.impl.JemiTooltipBuilder", remap = false)
public abstract class JemiTooltipBuilderMixin {

    @Shadow(remap = false)
    @Final
    public List<ClientTooltipComponent> tooltip;

    @Shadow(remap = false)
    @Final
    private List<Component> legacyText;

    @Shadow(remap = false)
    public abstract void add(FormattedText component);

    @Unique
    private final List<Either<FormattedText, TooltipComponent>> jemiFix$lines = new ArrayList<>();

    @Unique
    private List<Either<FormattedText, TooltipComponent>> jemiFix$syncedLinesView;

    @Inject(method = "add(Lnet/minecraft/network/chat/FormattedText;)V", at = @At("TAIL"), remap = false)
    private void jemiFix$trackFormattedText(FormattedText component, CallbackInfo ci) {
        if (component != null) {
            if (!(component instanceof Component)) {
                Component wrapped = JemiDrawableWidgetAdapter.toComponent(component);
                this.tooltip.add(ClientTooltipComponent.m_169948_(wrapped.m_7532_()));
                this.legacyText.add(wrapped);
            }
            this.jemiFix$lines.add(Either.left(component));
        }
    }

    @Inject(method = "add(Lnet/minecraft/world/inventory/tooltip/TooltipComponent;)V", at = @At("TAIL"), remap = false)
    private void jemiFix$trackTooltipComponent(TooltipComponent component, CallbackInfo ci) {
        if (component != null) {
            this.jemiFix$lines.add(Either.right(component));
        }
    }

    @Unique
    private void jemiFix$rebuildBackingLists() {
        this.tooltip.clear();
        this.legacyText.clear();
        for (Either<FormattedText, TooltipComponent> line : this.jemiFix$lines) {
            if (line == null) continue;
            line.ifLeft(ft -> {
                Component c = JemiDrawableWidgetAdapter.toComponent(ft);
                this.tooltip.add(ClientTooltipComponent.m_169948_(c.m_7532_()));
                this.legacyText.add(c);
            });
            line.ifRight(tc -> {
                try {
                    this.tooltip.add(ClientTooltipComponent.m_169950_(tc));
                } catch (Exception ignored) {
                }
            });
        }
    }

    public List<Either<FormattedText, TooltipComponent>> getLines() {
        if (this.jemiFix$syncedLinesView == null) {
            this.jemiFix$syncedLinesView = new AbstractList<>() {
                @Override
                public Either<FormattedText, TooltipComponent> get(int index) {
                    return jemiFix$lines.get(index);
                }

                @Override
                public int size() {
                    return jemiFix$lines.size();
                }

                @Override
                public Either<FormattedText, TooltipComponent> set(int index, Either<FormattedText, TooltipComponent> element) {
                    Either<FormattedText, TooltipComponent> old = jemiFix$lines.set(index, element);
                    jemiFix$rebuildBackingLists();
                    return old;
                }

                @Override
                public void add(int index, Either<FormattedText, TooltipComponent> element) {
                    jemiFix$lines.add(index, element);
                    jemiFix$rebuildBackingLists();
                }

                @Override
                public Either<FormattedText, TooltipComponent> remove(int index) {
                    Either<FormattedText, TooltipComponent> old = jemiFix$lines.remove(index);
                    jemiFix$rebuildBackingLists();
                    return old;
                }
            };
        }
        return this.jemiFix$syncedLinesView;
    }

    public void clear() {
        this.jemiFix$lines.clear();
        this.tooltip.clear();
        this.legacyText.clear();
    }

    public void clearIngredient() {
        // No-op in JEMI
    }

    public void addKeyUsageComponent(String translationKey, IJeiKeyMapping keyMapping) {
        if (translationKey != null && keyMapping != null) {
            add(Component.m_237110_(translationKey, keyMapping.getTranslatedKeyMessage()));
        }
    }
}
