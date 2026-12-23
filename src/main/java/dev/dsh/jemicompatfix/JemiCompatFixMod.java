package dev.dsh.jemicompatfix;

import net.minecraftforge.fml.common.Mod;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@Mod(JemiCompatFixMod.MOD_ID)
public class JemiCompatFixMod {
    public static final String MOD_ID = "jemi_compat_fix";
    public static final Logger LOGGER = LogManager.getLogger("JemiCompatFix");

    public JemiCompatFixMod() {
        LOGGER.info("[JemiCompatFix] Loaded EMI 1.1.x <-> JEI 15.75+ JEMI compatibility mixins.");
    }
}
