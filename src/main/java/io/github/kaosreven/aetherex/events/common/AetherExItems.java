package io.github.kaosreven.aetherex.events.common;

import com.matthewperiut.aether.item.accessory.ItemCape;
import com.matthewperiut.aether.item.accessory.ItemMoreArmor;
import com.matthewperiut.aether.item.misc.ItemAetherRecord;
import io.github.kaosreven.aetherex.item.accessory.*;
import io.github.kaosreven.aetherex.item.misc.*;
import io.github.kaosreven.aetherex.item.tool.*;
import net.mine_diver.unsafeevents.listener.EventListener;
import net.minecraft.item.Item;
import net.minecraft.item.ToolMaterial;
import net.modificationstation.stationapi.api.event.registry.ItemRegistryEvent;
import net.modificationstation.stationapi.api.item.tool.ToolLevel;
import net.modificationstation.stationapi.api.item.tool.ToolMaterialFactory;
import net.modificationstation.stationapi.api.template.item.TemplateItem;
import net.modificationstation.stationapi.api.template.item.TemplateShearsItem;
import net.modificationstation.stationapi.api.template.item.TemplateSwordItem;

import static com.matthewperiut.aether.util.MoaColor.getColour;
import static io.github.kaosreven.aetherex.AetherEx.NAMESPACE;

public class AetherExItems {
    public static Item MineFist;
    public static Item JebHammer;
    public static Item FlameGem;
    public static Item PhoenixSword;
    public static Item PhoenixPick;
    public static Item PhoenixAxe;
    public static Item PhoenixShovel;
    public static Item StrongHealStaff;
    public static Item WeakHealStaff;
    public static Item HealMatrix;
    public static Item SpeedRing;
    public static Item SentryShield;
    public static Item AerShield;
    public static Item LuckyPendant;
    public static Item ValkyrieRing;
    public static Item JebShield;
    public static Item ChainGloves;
    public static Item AerCape;
    public static Item PinkCape;
    public static Item OrangeCape;
    public static Item PurpleCape;
    public static Item BrownCape;
    public static Item LimeCape;
    public static Item BlackCape;
    public static Item HalloweenBag;
    public static Item VileEssence;
    public static Item VileSword;
    public static Item UnholySword;
    public static Item UnholyBow;
    public static Item Candy;
    public static Item HalloweenCape;
    public static Item UnholyArrow;
    public static Item BlueMoaStaff;
    public static Item WhiteMoaStaff;
    public static Item BlackMoaStaff;
    public static Item OrangeMoaEgg;
    public static Item VoidTomato;
    public static Item GoldenBrew;
    public static Item GoldenElixir;
    public static Item IronMoaArmor;
    public static Item GoldMoaArmor;
    public static Item DiamondMoaArmor;
    public static Item ZaniteMoaArmor;
    public static Item GravititeMoaArmor;
    public static Item ResurrectionPendant;
    public static Item CloudsDisc;
    public static Item LabyrinthDisc;
    public static Item ApproachesDisc;
    public static Item CrepusculumDisc;
    public static Item BriseDisc;
    public static Item AscendingDisc;
    public static Item LightNightDisc;
    public static Item ZaniteShears;
    public static Item ObsidianSword;
    public static Item GoldenLeather;

    public static Item CandyCaneSword;
    public static Item SantaHelmet;
    public static Item SantaChestplate;
    public static Item SantaLeggings;
    public static Item SantaBoots;
    public static Item SantaGloves;
    public static Item ChristmasCape;
    public static Item PresentItem;


    public static final ToolMaterial MineFistTool = ToolMaterialFactory.create("MineFist", 3, 3000, 10.0F, 2);
    public static final ToolMaterial JebHammerTool = ToolMaterialFactory.create("JebHammer", 3, 2000, 12.0F, 2);
    public static final ToolMaterial PhoenixTools = ToolMaterialFactory.create("PhoenixTools", 3, 2000, 9.0F, 5).toolLevel(ToolLevel.getNumeric(3));
    public static final ToolMaterial VileSwordTool = ToolMaterialFactory.create("VileSword", 0, 200, 5.0F, 2);
    public static final ToolMaterial UnholySwordTool = ToolMaterialFactory.create("UnholySword", 0, 1750, 5.0F, 4);
    public static final ToolMaterial ObsidianTools = ToolMaterialFactory.create("ObsidianTools", 3, 5000, 9.0F, 5).toolLevel(ToolLevel.getNumeric(3));

    @EventListener
    public void registerItems(ItemRegistryEvent event) {
        VileEssence = (new TemplateItem(NAMESPACE.id("vile_essence")));
        VoidTomato = (new TemplateItem(NAMESPACE.id("void_tomato")));
        GoldenBrew = (new TemplateItem(NAMESPACE.id("golden_brew")));
        GoldenElixir = (new TemplateItem(NAMESPACE.id("golden_elixir")));
        UnholyArrow = (new TemplateItem(NAMESPACE.id("unholy_arrow")));

        Candy = (new ItemCandy(NAMESPACE.id("candy"), 3, false));
        HalloweenBag = (new ItemHalloweenBag(NAMESPACE.id("halloween_bag")));
        IronMoaArmor = (new TemplateItem(NAMESPACE.id("iron_moa_armor")).setMaxCount(1));
        GoldMoaArmor = (new TemplateItem(NAMESPACE.id("gold_moa_armor")).setMaxCount(1));
        DiamondMoaArmor = (new TemplateItem(NAMESPACE.id("diamond_moa_armor")).setMaxCount(1));
        ZaniteMoaArmor = (new TemplateItem(NAMESPACE.id("zanite_moa_armor")).setMaxCount(1));
        GravititeMoaArmor = (new TemplateItem(NAMESPACE.id("gravitite_moa_armor")).setMaxCount(1));
        OrangeMoaEgg = (new TemplateItem(NAMESPACE.id("orange_moa_egg")));

        AerCape = (new ItemAerCape(NAMESPACE.id("aer_cape"), 0, "aetherex:stationapi/textures/armor/cape/AerCape.png", 5));
        PurpleCape = (new ItemCape(NAMESPACE.id("purple_cape"), 0, "aetherex:stationapi/textures/armor/cape/PurpleCape.png", 5, 5445265, false));
        PinkCape = (new ItemCape(NAMESPACE.id("pink_cape"), 0, "aetherex:stationapi/textures/armor/cape/PinkCape.png", 5, 9705348, false));
        OrangeCape = (new ItemCape(NAMESPACE.id("orange_cape"), 0, "aetherex:stationapi/textures/armor/cape/OrangeCape.png", 5, 13395456, false));
        BrownCape = (new ItemCape(NAMESPACE.id("brown_cape"), 0, "aetherex:stationapi/textures/armor/cape/BrownCape.png", 5, 6237199, false));
        LimeCape = (new ItemCape(NAMESPACE.id("lime_cape"), 0, "aetherex:stationapi/textures/armor/cape/GreenCape.png", 5, '\ued18', false));
        BlackCape = (new ItemCape(NAMESPACE.id("black_cape"), 0, "aetherex:stationapi/textures/armor/cape/BlackCape.png", 5, 2562843, false));
        HalloweenCape = (new ItemCape(NAMESPACE.id("halloween_cape"), 0, "aetherex:stationapi/textures/armor/cape/HalloweenCape.png", 5));
        SpeedRing = (new ItemMoreArmor(NAMESPACE.id("speed_ring"), 0, 0, 8, 2359040));
        HealMatrix = (new ItemHealingMatrix(NAMESPACE.id("healing_matrix"), 0, 0, 7));
        FlameGem = (new ItemFlameGem(NAMESPACE.id("flame_gem"), 0, 0, 7));
        AerShield = (new ItemAerShield(NAMESPACE.id("aer_shield"),0, 0, 6, 3397631));
        JebShield = (new ItemJebShield(NAMESPACE.id("jeb_shield"), 0, 0, 6));
        ResurrectionPendant = (new ItemResurrectionPendant(NAMESPACE.id("resurrection_pendant"), 0, "aetherex:stationapi/textures/armor/ResurrectionPendant.png", 4));
        LuckyPendant = (new ItemLuckyPendant(NAMESPACE.id("lucky_pendant"), 0, "aetherex:stationapi/textures/armor/luckypendant.png", 4));
        ValkyrieRing = (new ItemValkyrieRing(NAMESPACE.id("valkyrie_ring"), 0, 0, 8));

        //tools
        JebHammer = (new ItemJebHammer(NAMESPACE.id("jeb_hammer"), JebHammerTool));
        VileSword = (new ItemVileBlade(NAMESPACE.id("vile_sword"), VileSwordTool));
        MineFist = (new ItemMineFist(NAMESPACE.id("mine_fist"), MineFistTool));
        BlueMoaStaff = (new ItemBaseMoaStaff(NAMESPACE.id("moa_staff_blue"), getColour(0)));
        WhiteMoaStaff = (new ItemBaseMoaStaff(NAMESPACE.id("moa_staff_white"), getColour(2)));
        BlackMoaStaff = (new ItemBaseMoaStaff(NAMESPACE.id("moa_staff_black"), getColour(1)));
        StrongHealStaff = (new ItemHealingStaff(NAMESPACE.id("healing_staff"), false));
        WeakHealStaff = (new ItemHealingStaff(NAMESPACE.id("lesser_healing_staff"), true));
        PhoenixPick = (new ItemPhoenixPickaxe(NAMESPACE.id("phoenix_pickaxe"), PhoenixTools));
        PhoenixAxe = (new ItemPhoenixAxe(NAMESPACE.id( "phoenix_axe"), PhoenixTools));
        PhoenixShovel = (new ItemPhoenixShovel(NAMESPACE.id("phoenix_shovel"), PhoenixTools));
        PhoenixSword = (new ItemPhoenixSword(NAMESPACE.id("phoenix_sword"), PhoenixTools));
        UnholySword = (new ItemUnholySword(NAMESPACE.id("unholy_sword"), UnholySwordTool));
        UnholyBow = (new ItemUnholyBow(NAMESPACE.id("unholy_bow")).setMaxDamage(1500).setMaxCount(1).setHandheld());
        ZaniteShears = (new TemplateShearsItem(NAMESPACE.id("zanite_shears"))).setMaxDamage(Item.SHEARS.getMaxDamage());

        ChainGloves = (new ItemGloves(NAMESPACE.id("chain_gloves"), 0, "aetherex:stationapi/textures/armor/chainglove.png", 10)).setMaxDamage(50);

        //Music Discs
        //CloudsDisc = new AetherExRecordItem(Identifier.of(MOD_ID, "clouds_disc"), "aetherex:clouds", "Emile Van Krieken - Clouds").setTranslationKey(MOD_ID, "clouds_disc");
        LabyrinthDisc = new ItemAetherRecord(NAMESPACE.id("labyrinth_disc"), "aetherex:labyrinthsvengeance", "Emile Van Krieken - Labyrinth's Vengeance");
        ApproachesDisc = new ItemAetherRecord(NAMESPACE.id("approaches_disc"), "aetherex:approaches", "Emile Van Krieken - Approaches");
        CrepusculumDisc = new ItemAetherRecord(NAMESPACE.id("crepusculum_disc"), "aetherex:crepusculum", "Emile Van Krieken - Crepusculum");
        BriseDisc = new ItemAetherRecord(NAMESPACE.id("brise_disc"), "aetherex:brise", "Emile Van Krieken - Brise");
        AscendingDisc = new ItemAetherRecord(NAMESPACE.id("ascending_disc"), "aetherex:ascendingdawn", "Emile Van Krieken - Ascending Dawn");
        LightNightDisc = new ItemAetherRecord(NAMESPACE.id("light_night_disc"), "aetherex:alightinthenight", "Emile Van Krieken - A Light in the Night");

        //unfinished
        SentryShield = (new ItemSentryShield(NAMESPACE.id("sentry_shield"), 0, 0, 6));

        SantaHelmet = new SantaArmorItem(NAMESPACE.id("santa_helmet"), 2, 0);
        SantaChestplate = new SantaArmorItem(NAMESPACE.id("santa_chestplate"), 2, 1);
        SantaLeggings = new SantaArmorItem(NAMESPACE.id("santa_leggings"), 2, 2);
        SantaBoots = new SantaArmorItem(NAMESPACE.id("santa_boots"), 2, 3);
        ChristmasCape = (new ItemCape(NAMESPACE.id("christmas_cape"), 0, "aetherex:stationapi/textures/armor/cape/ChristmasCape.png", 5));
        CandyCaneSword = (new TemplateSwordItem(NAMESPACE.id("candy_cane_sword"), UnholySwordTool)).setMaxDamage(2000);
        PresentItem = (new ItemPresent(NAMESPACE.id("present_item")));
        SantaGloves = (new ItemGloves(NAMESPACE.id("santa_gloves"), 0, "aetherex:stationapi/textures/armor/SantaGloves.png", 10)).setMaxDamage(30);
    }
}