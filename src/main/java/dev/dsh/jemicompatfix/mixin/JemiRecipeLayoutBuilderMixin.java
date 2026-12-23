package dev.dsh.jemicompatfix.mixin;

import mezz.jei.api.gui.builder.IIngredientAcceptor;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.Shadow;

import java.util.Collection;

@Pseudo
@Mixin(targets = "dev.emi.emi.jemi.impl.JemiRecipeLayoutBuilder", remap = false)
public abstract class JemiRecipeLayoutBuilderMixin {

    @Shadow(remap = false)
    public abstract void createFocusLink(IIngredientAcceptor<?>... slots);

    public void createFocusLink(Collection<? extends IIngredientAcceptor<?>> slots) {
        if (slots != null && !slots.isEmpty()) {
            createFocusLink(slots.toArray(new IIngredientAcceptor<?>[0]));
        }
    }
}
