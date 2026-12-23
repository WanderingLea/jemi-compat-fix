package dev.dsh.jemicompatfix.mixin;

import mezz.jei.api.ingredients.ITypedIngredient;
import net.minecraft.tags.TagKey;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.Shadow;

import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;

@Pseudo
@Mixin(targets = "dev.emi.emi.jemi.impl.JemiRecipeSlot", remap = false)
public abstract class JemiRecipeSlotMixin {

    @Shadow(remap = false)
    public abstract Stream<ITypedIngredient<?>> getAllIngredients();

    @Shadow(remap = false)
    public abstract Optional<ITypedIngredient<?>> getDisplayedIngredient();

    public List<ITypedIngredient<?>> getAllIngredientsList() {
        return getAllIngredients().toList();
    }

    public Stream<ITypedIngredient<?>> getDisplayedIngredients() {
        return getDisplayedIngredient().stream();
    }

    public Optional<TagKey<?>> getTagKey() {
        return Optional.empty();
    }
}
