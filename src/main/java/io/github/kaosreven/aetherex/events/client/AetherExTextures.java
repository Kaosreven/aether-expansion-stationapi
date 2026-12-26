package io.github.kaosreven.aetherex.events.client;

import com.matthewperiut.aether.block.AetherBlocks;
import com.matthewperiut.aether.block.DungeonBlock;
import com.matthewperiut.aether.block.Holystone;
import com.matthewperiut.aether.client.texture.AetherTextures;
import io.github.kaosreven.aetherex.block.*;
import io.github.kaosreven.aetherex.events.common.AetherExBlocks;
import io.github.kaosreven.aetherex.events.common.AetherExItems;
import io.github.kaosreven.aetherex.item.misc.ItemBaseMoaStaff;
import io.github.kaosreven.aetherex.item.misc.ItemCandy;
import io.github.kaosreven.aetherex.item.misc.ItemHalloweenBag;
import io.github.kaosreven.aetherex.item.tool.ItemHealingStaff;
import io.github.kaosreven.aetherex.item.tool.ItemPhoenixSword;
import net.mine_diver.unsafeevents.listener.EventListener;
import net.modificationstation.stationapi.api.client.event.texture.TextureRegisterEvent;
import net.modificationstation.stationapi.api.client.texture.atlas.Atlases;
import net.modificationstation.stationapi.api.client.texture.atlas.ExpandableAtlas;

import static io.github.kaosreven.aetherex.AetherEx.NAMESPACE;
import static io.github.kaosreven.aetherex.AetherEx.isNFCAddonPresent;

public class AetherExTextures {
    public static int Shield;
    public static int MoaEgg;

    @EventListener
    public static void registerTextures(TextureRegisterEvent event) {
        ExpandableAtlas terrain = Atlases.getTerrain();
        ExpandableAtlas items = Atlases.getGuiItems();
        setBlockTextures(terrain);
        setItemTextures(items);
    }

    public static void setBlockTextures(ExpandableAtlas terrain) {
        VoidLog.sprTop = terrain.addTexture(NAMESPACE.id("block/VoidLogTop")).index;
        VoidLog.sprSide = terrain.addTexture(NAMESPACE.id("block/VoidLogSide")).index;
        VoidLeaves.sprVoid = terrain.addTexture(NAMESPACE.id("block/VoidLeaves")).index;
        AdvancedIncubator.topTexture = terrain.addTexture(NAMESPACE.id("block/AdvancedIncubatorTop")).index;
        AdvancedIncubator.sideTexture = terrain.addTexture(NAMESPACE.id("block/AdvancedIncubatorSide")).index;
        LoreBookshelf.topTexture = terrain.addTexture(NAMESPACE.id("block/BookshelfOfLoreTop")).index;
        LoreBookshelf.sideTexture = terrain.addTexture(NAMESPACE.id("block/BookshelfOfLoreSide")).index;

        if (!isNFCAddonPresent) {
            AetherExBlocks.SkyrootPlate.textureId = AetherBlocks.Plank.textureId;
            AetherExBlocks.HolystonePlate.textureId = Holystone.sprNormal;
            AetherExBlocks.MossyHolystonePlate.textureId = Holystone.sprMossy;
            AetherExBlocks.CarvedPlate.textureId = DungeonBlock.sprBronze;
            AetherExBlocks.CarvedLitPlate.textureId = DungeonBlock.sprBronzeLit;
            AetherExBlocks.AngelicPlate.textureId = DungeonBlock.sprSilver;
            AetherExBlocks.AngelicLitPlate.textureId = DungeonBlock.sprSilverLit;
            AetherExBlocks.HellfirePlate.textureId = DungeonBlock.sprGold;
            AetherExBlocks.HellfireLitPlate.textureId = DungeonBlock.sprGoldLit;

            AetherExBlocks.SkyrootSlab.textureId = AetherBlocks.Plank.textureId;
            AetherExBlocks.HolystoneSlab.textureId = Holystone.sprNormal;
            AetherExBlocks.MossyHolystoneSlab.textureId = Holystone.sprMossy;
            AetherExBlocks.CarvedSlab.textureId = DungeonBlock.sprBronze;
            AetherExBlocks.CarvedLitSlab.textureId = DungeonBlock.sprBronzeLit;
            AetherExBlocks.AngelicSlab.textureId = DungeonBlock.sprSilver;
            AetherExBlocks.AngelicLitSlab.textureId = DungeonBlock.sprSilverLit;
            AetherExBlocks.HellfireSlab.textureId = DungeonBlock.sprGold;
            AetherExBlocks.HellfireLitSlab.textureId = DungeonBlock.sprGoldLit;
            AetherExBlocks.AerogelSlab.textureId = AetherBlocks.Aerogel.textureId;
        }
    }

    public static void setItemTextures(ExpandableAtlas items) {
        Shield = items.addTexture(NAMESPACE.id("item/Shield")).index;
        MoaEgg = items.addTexture(NAMESPACE.id("item/MoaEgg")).index;

        AetherExItems.PurpleCape.setTextureId(AetherTextures.CapeTexture);
        AetherExItems.PinkCape.setTextureId(AetherTextures.CapeTexture);
        AetherExItems.OrangeCape.setTextureId(AetherTextures.CapeTexture);
        AetherExItems.BrownCape.setTextureId(AetherTextures.CapeTexture);
        AetherExItems.LimeCape.setTextureId(AetherTextures.CapeTexture);
        AetherExItems.BlackCape.setTextureId(AetherTextures.CapeTexture);
        AetherExItems.HalloweenCape.setTexture(NAMESPACE.id("item/HalloweenCape"));
        AetherExItems.SpeedRing.setTextureId(AetherTextures.Ring);
        AetherExItems.ValkyrieRing.setTexture(NAMESPACE.id("item/ValkyrieRing"));
        AetherExItems.HealMatrix.setTexture(NAMESPACE.id("item/HealingMatrix"));
        AetherExItems.FlameGem.setTexture(NAMESPACE.id("item/FlamingGemstone"));
        AetherExItems.AerShield.setTextureId(Shield);
        AetherExItems.LuckyPendant.setTexture(NAMESPACE.id("item/LuckyPendant"));
        AetherExItems.JebShield.setTexture(NAMESPACE.id("item/JebShield"));
        AetherExItems.ResurrectionPendant.setTexture(NAMESPACE.id("item/ResurrectionPendant"));
        AetherExItems.ChainGloves.setTexture(NAMESPACE.id("item/ChainGloves"));

        ItemCandy.candy1 = items.addTexture(NAMESPACE.id("item/Candy1")).index;
        ItemCandy.candy2 = items.addTexture(NAMESPACE.id("item/Candy2")).index;
        ItemCandy.candy3 = items.addTexture(NAMESPACE.id("item/Candy3")).index;
        ItemCandy.candy4 = items.addTexture(NAMESPACE.id("item/Candy4")).index;
        ItemHalloweenBag.commonBag = items.addTexture(NAMESPACE.id("item/CommonBag")).index;
        ItemHalloweenBag.rareBag = items.addTexture(NAMESPACE.id("item/RareBag")).index;
        ItemHalloweenBag.legendaryBag = items.addTexture(NAMESPACE.id("item/LegendaryBag")).index;
        AetherExItems.VileEssence.setTexture(NAMESPACE.id( "item/VileEssence"));
        AetherExItems.VoidTomato.setTexture(NAMESPACE.id("item/VoidTomato"));
        AetherExItems.GoldenBrew.setTexture(NAMESPACE.id("item/GoldenBrew"));
        AetherExItems.GoldenElixir.setTexture(NAMESPACE.id("item/GoldenElixir"));
        AetherExItems.IronMoaArmor.setTexture(NAMESPACE.id("item/IronMoaArmor"));
        AetherExItems.GoldMoaArmor.setTexture(NAMESPACE.id("item/GoldMoaArmor"));
        AetherExItems.DiamondMoaArmor.setTexture(NAMESPACE.id("item/DiamondMoaArmor"));
        AetherExItems.ZaniteMoaArmor.setTexture(NAMESPACE.id("item/ZaniteMoaArmor"));
        AetherExItems.GravititeMoaArmor.setTexture(NAMESPACE.id("item/GravititeMoaArmor"));
        AetherExItems.OrangeMoaEgg.setTextureId(MoaEgg);
        AetherExItems.UnholyArrow.setTexture(NAMESPACE.id("item/UnholyArrow"));

        AetherExItems.JebHammer.setTexture(NAMESPACE.id("item/HammerOfJeb"));
        AetherExItems.VileSword.setTexture(NAMESPACE.id("item/VileBlade"));
        AetherExItems.MineFist.setTexture(NAMESPACE.id("item/MineFist"));
        ItemBaseMoaStaff.moaStaffBlue = items.addTexture(NAMESPACE.id("item/moastaff/MoaStaffBlue")).index;
        ItemBaseMoaStaff.moaStaffWhite = items.addTexture(NAMESPACE.id("item/moastaff/MoaStaffWhite")).index;
        ItemBaseMoaStaff.moaStaffBlack = items.addTexture(NAMESPACE.id("item/moastaff/MoaStaffBlack")).index;
        ItemBaseMoaStaff.moaStaffBlueUnusable = items.addTexture(NAMESPACE.id("item/moastaff/MoaStaffBlueUnusable")).index;
        ItemBaseMoaStaff.moaStaffWhiteUnusable = items.addTexture(NAMESPACE.id("item/moastaff/MoaStaffWhiteUnusable")).index;
        ItemBaseMoaStaff.moaStaffBlackUnusable = items.addTexture(NAMESPACE.id("item/moastaff/MoaStaffBlackUnusable")).index;
        ItemHealingStaff.LesserHealingLow = items.addTexture(NAMESPACE.id("item/healingwand/LesserHealingLow")).index;
        ItemHealingStaff.LesserHealingMiddle = items.addTexture(NAMESPACE.id("item/healingwand/LesserHealingMiddle")).index;
        ItemHealingStaff.LesserHealingHigh = items.addTexture(NAMESPACE.id("item/healingwand/LesserHealingHigh")).index;
        ItemHealingStaff.HealingLow = items.addTexture(NAMESPACE.id("item/healingwand/HealingLow")).index;
        ItemHealingStaff.HealingMiddle = items.addTexture(NAMESPACE.id("item/healingwand/HealingMiddle")).index;
        ItemHealingStaff.HealingHigh = items.addTexture(NAMESPACE.id("item/healingwand/HealingHigh")).index;
        AetherExItems.PhoenixPick.setTexture(NAMESPACE.id("item/PhoenixPickaxe"));
        AetherExItems.PhoenixAxe.setTexture(NAMESPACE.id("item/PhoenixAxe"));
        AetherExItems.PhoenixShovel.setTexture(NAMESPACE.id("item/PhoenixShovel"));
        AetherExItems.PhoenixSword.setTexture(NAMESPACE.id("item/animations/PhoenixFlameAnim"));
        ItemPhoenixSword.PhoenixSwordTexture = items.addTexture(NAMESPACE.id("item/PhoenixSword")).index;
        ItemPhoenixSword.PhoenixAnimTexture = items.addTexture(NAMESPACE.id("item/animations/PhoenixFlameAnim")).index;
        AetherExItems.SentryShield.setTexture(NAMESPACE.id("item/SentryShield"));
        AetherExItems.AerCape.setTexture(NAMESPACE.id("item/AerCape"));
        AetherExItems.UnholySword.setTexture(NAMESPACE.id("item/UnholySword"));
        AetherExItems.UnholyBow.setTexture(NAMESPACE.id("item/UnholyBow"));
        AetherExItems.ZaniteShears.setTexture(NAMESPACE.id("item/ZaniteShears"));

        AetherExItems.LabyrinthDisc.setTexture(NAMESPACE.id("item/discs/DiscLabyrinth"));
        AetherExItems.ApproachesDisc.setTexture(NAMESPACE.id("item/discs/DiscApproaches"));
        AetherExItems.CrepusculumDisc.setTexture(NAMESPACE.id("item/discs/DiscCrepusculum"));
        AetherExItems.BriseDisc.setTexture(NAMESPACE.id("item/discs/DiscBrise"));
        AetherExItems.AscendingDisc.setTexture(NAMESPACE.id("item/discs/DiscAscending"));
        AetherExItems.LightNightDisc.setTexture(NAMESPACE.id("item/discs/DiscLightNight"));
    }


}
