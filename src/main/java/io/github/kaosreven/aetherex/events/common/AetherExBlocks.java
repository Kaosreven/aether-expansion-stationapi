package io.github.kaosreven.aetherex.events.common;

import com.slainlight.stonewall.block.WallBlock;
import io.github.kaosreven.aetherex.block.AdvancedIncubator;
import io.github.kaosreven.aetherex.block.LoreBookshelf;
import io.github.kaosreven.aetherex.block.VoidLeaves;
import io.github.kaosreven.aetherex.block.VoidLog;
import io.github.kaosreven.aetherex.block.template.*;
import io.github.kaosreven.aetherex.blockentity.block.BlockEntityAdvancedIncubator;
import io.github.kaosreven.aetherex.blockentity.block.BlockEntityLoreBookshelf;
import net.mine_diver.unsafeevents.listener.EventListener;
import net.minecraft.block.Block;
import net.minecraft.block.PressurePlateActivationRule;
import net.minecraft.block.material.Material;
import net.modificationstation.stationapi.api.event.block.entity.BlockEntityRegisterEvent;
import net.modificationstation.stationapi.api.event.registry.BlockRegistryEvent;

import static io.github.kaosreven.aetherex.AetherEx.*;

public class AetherExBlocks {
    public static Block AdvancedIncubator;
    public static Block VoidWood;
    public static Block VoidLeaves;
    public static Block BookshelfOfLore;

    public static Block SkyrootStairs;
    public static Block HolystoneStairs;
    public static Block MossyHolystoneStairs;
    public static Block CarvedStairs;
    public static Block CarvedLitStairs;
    public static Block AngelicStairs;
    public static Block AngelicLitStairs;
    public static Block HellfireStairs;
    public static Block HellfireLitStairs;
    public static Block AerogelStairs;

    public static Block SkyrootSlab;
    public static Block HolystoneSlab;
    public static Block MossyHolystoneSlab;
    public static Block CarvedSlab;
    public static Block CarvedLitSlab;
    public static Block AngelicSlab;
    public static Block AngelicLitSlab;
    public static Block HellfireSlab;
    public static Block HellfireLitSlab;
    public static Block AerogelSlab;

    public static Block SkyrootPlate;
    public static Block HolystonePlate;
    public static Block MossyHolystonePlate;
    public static Block CarvedPlate;
    public static Block CarvedLitPlate;
    public static Block AngelicPlate;
    public static Block AngelicLitPlate;
    public static Block HellfirePlate;
    public static Block HellfireLitPlate;

    public static Block HolystoneWall;
    public static Block MossyHolystoneWall;
    public static Block CarvedWall;
    public static Block AngelicWall;
    public static Block HellfireWall;

    @EventListener
    public void registerBlocks(BlockRegistryEvent event) {
        VoidWood = (new VoidLog(NAMESPACE.id("void_log"))).setHardness(2.0F).setSoundGroup(Block.WOOD_SOUND_GROUP);
        VoidLeaves = (new VoidLeaves(NAMESPACE.id("void_leaves"))).setHardness(0.2F).setOpacity(1).setSoundGroup(Block.DIRT_SOUND_GROUP);
        AdvancedIncubator = (new AdvancedIncubator(NAMESPACE.id("advanced_incubator"))).setHardness(2.0F);
        BookshelfOfLore = (new LoreBookshelf(NAMESPACE.id("lore_bookshelf"))).setHardness(2.0F).setSoundGroup(Block.WOOD_SOUND_GROUP);

        if (!isNFCAddonPresent) {
            SkyrootStairs = (new StairsBlockTemplate(NAMESPACE.id("skyroot_stairs"), Block.PLANKS).setHardness(2.0F).setResistance(5.0F).setSoundGroup(Block.WOOD_SOUND_GROUP));
            HolystoneStairs = (new StairsBlockTemplate(NAMESPACE.id("holystone_stairs"), Block.STONE).setHardness(0.5F).setSoundGroup(Block.STONE_SOUND_GROUP));
            MossyHolystoneStairs = (new StairsBlockTemplate(NAMESPACE.id("mossy_holystone_stairs"), Block.STONE).setHardness(0.5F).setSoundGroup(Block.STONE_SOUND_GROUP));
            CarvedStairs = (new StairsBlockTemplate(NAMESPACE.id("carved_stairs"), Block.STONE).setHardness(0.5F).setSoundGroup(Block.STONE_SOUND_GROUP));
            CarvedLitStairs = (new StairsBlockTemplate(NAMESPACE.id("carved_lit_stairs"), Block.STONE).setLuminance(0.75F).setHardness(0.5F).setSoundGroup(Block.STONE_SOUND_GROUP));
            AngelicStairs = (new StairsBlockTemplate(NAMESPACE.id("angelic_stairs"), Block.STONE).setHardness(0.5F).setSoundGroup(Block.STONE_SOUND_GROUP));
            AngelicLitStairs = (new StairsBlockTemplate(NAMESPACE.id("angelic_lit_stairs"), Block.STONE).setLuminance(0.75F).setHardness(0.5F).setSoundGroup(Block.STONE_SOUND_GROUP));
            HellfireStairs = (new StairsBlockTemplate(NAMESPACE.id("hellfire_stairs"), Block.STONE).setHardness(0.5F).setSoundGroup(Block.STONE_SOUND_GROUP));
            HellfireLitStairs = (new StairsBlockTemplate(NAMESPACE.id("hellfire_lit_stairs"), Block.STONE).setLuminance(0.75F).setHardness(0.5F).setSoundGroup(Block.STONE_SOUND_GROUP));
            AerogelStairs = (new TransparentStairsBlockTemplate(NAMESPACE.id("aerogel_stairs"), Block.STONE).setHardness(1.0F).setResistance(2000.0F).setOpacity(3).setSoundGroup(Block.STONE_SOUND_GROUP));

            SkyrootSlab = (new SlabBlockTemplate(NAMESPACE.id("skyroot_slab"), Block.PLANKS).setHardness(2.0F).setResistance(5.0F).setSoundGroup(Block.WOOD_SOUND_GROUP));
            HolystoneSlab = (new SlabBlockTemplate(NAMESPACE.id("holystone_slab"), Block.STONE).setHardness(0.5F).setSoundGroup(Block.STONE_SOUND_GROUP));
            MossyHolystoneSlab = (new SlabBlockTemplate(NAMESPACE.id("mossy_holystone_slab"), Block.STONE).setHardness(0.5F).setSoundGroup(Block.STONE_SOUND_GROUP));
            CarvedSlab = (new SlabBlockTemplate(NAMESPACE.id("carved_slab"), Block.STONE).setHardness(0.5F).setSoundGroup(Block.STONE_SOUND_GROUP));
            CarvedLitSlab = (new SlabBlockTemplate(NAMESPACE.id("carved_lit_slab"), Block.STONE).setLuminance(0.75F).setHardness(0.5F).setSoundGroup(Block.STONE_SOUND_GROUP));
            AngelicSlab = (new SlabBlockTemplate(NAMESPACE.id("angelic_slab"), Block.STONE).setHardness(0.5F).setSoundGroup(Block.STONE_SOUND_GROUP));
            AngelicLitSlab = (new SlabBlockTemplate(NAMESPACE.id("angelic_lit_slab"), Block.STONE).setLuminance(0.75F).setHardness(0.5F).setSoundGroup(Block.STONE_SOUND_GROUP));
            HellfireSlab = (new SlabBlockTemplate(NAMESPACE.id("hellfire_slab"), Block.STONE).setHardness(0.5F).setSoundGroup(Block.STONE_SOUND_GROUP));
            HellfireLitSlab = (new SlabBlockTemplate(NAMESPACE.id("hellfire_lit_slab"), Block.STONE).setLuminance(0.75F).setHardness(0.5F).setSoundGroup(Block.STONE_SOUND_GROUP));
            AerogelSlab = (new TransparentSlabBlockTemplate(NAMESPACE.id("aerogel_slab"), Block.STONE).setHardness(1.0F).setResistance(2000.0F).setOpacity(3).setSoundGroup(Block.STONE_SOUND_GROUP));

            SkyrootPlate = (new PressurePlateTemplate(NAMESPACE.id("skyroot_plate"), PressurePlateActivationRule.EVERYTHING, Material.WOOD).setHardness(2.0F).setResistance(5.0F).setSoundGroup(Block.WOOD_SOUND_GROUP));
            HolystonePlate = (new PressurePlateTemplate(NAMESPACE.id("holystone_plate"), PressurePlateActivationRule.MOBS, Material.STONE).setHardness(0.5F).setSoundGroup(Block.STONE_SOUND_GROUP));
            MossyHolystonePlate = (new PressurePlateTemplate(NAMESPACE.id("mossy_holystone_plate"), PressurePlateActivationRule.MOBS, Material.STONE).setHardness(0.5F).setSoundGroup(Block.STONE_SOUND_GROUP));
            CarvedPlate = (new PressurePlateTemplate(NAMESPACE.id("carved_plate"), PressurePlateActivationRule.PLAYERS, Material.STONE).setHardness(0.5F).setSoundGroup(Block.STONE_SOUND_GROUP));
            CarvedLitPlate = (new PressurePlateTemplate(NAMESPACE.id("carved_lit_plate"), PressurePlateActivationRule.EVERYTHING, Material.STONE).setLuminance(0.75F).setHardness(0.5F).setSoundGroup(Block.STONE_SOUND_GROUP));
            AngelicPlate = (new PressurePlateTemplate(NAMESPACE.id("angelic_plate"), PressurePlateActivationRule.PLAYERS, Material.STONE).setHardness(0.5F).setSoundGroup(Block.STONE_SOUND_GROUP));
            AngelicLitPlate = (new PressurePlateTemplate(NAMESPACE.id("angelic_lit_plate"), PressurePlateActivationRule.EVERYTHING, Material.STONE).setLuminance(0.75F).setHardness(0.5F).setSoundGroup(Block.STONE_SOUND_GROUP));
            HellfirePlate = (new PressurePlateTemplate(NAMESPACE.id("hellfire_plate"), PressurePlateActivationRule.PLAYERS, Material.STONE).setHardness(0.5F).setSoundGroup(Block.STONE_SOUND_GROUP));
            HellfireLitPlate = (new PressurePlateTemplate(NAMESPACE.id("hellfire_lit_plate"), PressurePlateActivationRule.EVERYTHING, Material.STONE).setLuminance(0.75F).setHardness(0.5F).setSoundGroup(Block.STONE_SOUND_GROUP));
        }

        if (isStoneWallPresent) {
            HolystoneWall = (new WallBlock(NAMESPACE.id("holystone_wall"), Material.STONE).setHardness(0.5F).setSoundGroup(Block.STONE_SOUND_GROUP));
            MossyHolystoneWall = (new WallBlock(NAMESPACE.id("mossy_holystone_wall"), Material.STONE).setHardness(0.5F).setSoundGroup(Block.STONE_SOUND_GROUP));
            CarvedWall = (new WallBlock(NAMESPACE.id("carved_wall"), Material.STONE).setHardness(0.5F).setSoundGroup(Block.STONE_SOUND_GROUP));
            AngelicWall = (new WallBlock(NAMESPACE.id("angelic_wall"), Material.STONE).setHardness(0.5F).setSoundGroup(Block.STONE_SOUND_GROUP));
            HellfireWall = (new WallBlock(NAMESPACE.id("hellfire_wall"), Material.STONE).setHardness(0.5F).setSoundGroup(Block.STONE_SOUND_GROUP));
        }
    }

    @EventListener
    public void registerTileEntities(BlockEntityRegisterEvent event) {
        event.register(NAMESPACE.id("advanced_incubator"), BlockEntityAdvancedIncubator.class);
        event.register(NAMESPACE.id("lore_bookshelf"), BlockEntityLoreBookshelf.class);
    }
}
