package io.github.kaosreven.aetherex;

import com.matthewperiut.aether.blockentity.block.BlockEntityEnchanter;
import io.github.kaosreven.aetherex.events.common.AetherExLore;
import io.github.kaosreven.aetherex.events.common.AetherExItems;
import io.github.kaosreven.aetherex.optional.AetherExConfig;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.modificationstation.stationapi.api.recipe.CraftingRegistry;
import net.modificationstation.stationapi.api.util.Namespace;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.Calendar;

public class AetherEx implements ModInitializer {
    @SuppressWarnings("UnstableApiUsage")
    public static final Namespace NAMESPACE = Namespace.resolve();
    public static Logger LOGGER = LogManager.getLogger("AetherEx");
    public static boolean isHal;
    public static boolean isXmas;
    public static boolean speedRingToggle = true;
    public static boolean shieldToggle = true;
    public static boolean moaGuiToogle = false;
    public static boolean isNFCAddonPresent = FabricLoader.getInstance().isModLoaded("nfccompataddon");
    public static boolean isStoneWallPresent = FabricLoader.getInstance().isModLoaded("stonewall");

    @Override
    public void onInitialize() {
        if (FabricLoader.getInstance().isModLoaded("aether") && FabricLoader.getInstance().getEnvironmentType() == EnvType.CLIENT) {
            AetherExLore.registerLore();
        }
        isHal();
        isXmas();
        if (isHal) {
            CraftingRegistry.addShapedRecipe(new ItemStack(AetherExItems.VileSword), "XXX", "XYX", "XXX", 'X', AetherExItems.VileEssence, 'Y', Item.GOLDEN_SWORD);
            BlockEntityEnchanter.addEnchantment(new ItemStack(Block.SOUL_SAND, 1), new ItemStack(AetherExItems.VileEssence, 1), 2500);
        }
    }

    private void isHal() {
        Calendar cal = Calendar.getInstance();
        int day = cal.get(5);
        int month = cal.get(2);
        isHal = day >= 18 && day <= 31 && month == 9;
        if(AetherExConfig.CONFIG.forceHal) {
            isHal = true;
        }
    }

    private void isXmas() {
        Calendar cal = Calendar.getInstance();
        int day = cal.get(5);
        int month = cal.get(2);
        isXmas = (day >= 24 && day <= 31 && month == 12) || (day >= 1 && day <= 6 && month == 1);
        if(AetherExConfig.CONFIG.forceXmas) {
            isXmas = true;
        }
    }
}
