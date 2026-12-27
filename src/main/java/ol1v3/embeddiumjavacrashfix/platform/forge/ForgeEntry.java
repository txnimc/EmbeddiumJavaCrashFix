package ol1v3.embeddiumjavacrashfix.platform.forge;

import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.loading.FMLEnvironment;
import ol1v3.embeddiumjavacrashfix.EmbeddiumJavaCrashFix;

@Mod(EmbeddiumJavaCrashFix.MOD_ID)
public final class ForgeEntry {
    public ForgeEntry() {
        if (FMLEnvironment.dist == Dist.CLIENT) EmbeddiumJavaCrashFix.init();
    }
}
