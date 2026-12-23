package dev.dsh.jemicompatfix.mixin;

import net.minecraft.client.gui.GuiGraphics;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;

@Pseudo
@Mixin(targets = "dev.emi.emi.jemi.impl.JemiRecipeSlotDrawable", remap = false)
public abstract class JemiRecipeSlotDrawableMixin {

    public void drawTooltip(GuiGraphics guiGraphics, int mouseX, int mouseY) {
        // EMI renders slot tooltips natively through JemiSlotWidget
    }
}
