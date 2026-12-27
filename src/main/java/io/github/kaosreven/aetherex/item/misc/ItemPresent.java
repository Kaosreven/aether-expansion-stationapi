package io.github.kaosreven.aetherex.item.misc;

import io.github.kaosreven.aetherex.events.common.AetherExBlocks;
import io.github.kaosreven.aetherex.events.common.AetherExItems;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import net.modificationstation.stationapi.api.template.item.TemplateItem;
import net.modificationstation.stationapi.api.util.Identifier;

import java.util.Random;

public class ItemPresent extends TemplateItem {
    public static int present1;
    public static int present2;
    public static int present3;
    public static int present4;

    public ItemPresent(Identifier i) {
        super(i);
        this.maxCount = 8;
        this.setHasSubtypes(true);
    }

    @Override
    public int getTextureId(int damage) {
        return switch (damage) {
            case 1 -> present2;
            case 2 -> present3;
            case 3 -> present4;
            default -> present1;
        };
    }

    @Override
    public ItemStack use(ItemStack itemstack, World world, PlayerEntity entityplayer) {
        --itemstack.count;
        ItemStack loot;
        byte min;
        byte max;
        int amount;
        if (!world.isRemote) {
            int chance = (new Random()).nextInt(11);
            switch (chance) {
                case 0:
                    loot = new ItemStack(AetherExItems.SantaHelmet, 1);
                    entityplayer.inventory.addStack(loot);
                    return itemstack;
                case 1:
                    loot = new ItemStack(AetherExItems.SantaChestplate, 1);
                    entityplayer.inventory.addStack(loot);
                    return itemstack;
                case 2:
                    loot = new ItemStack(AetherExItems.SantaLeggings, 1);
                    entityplayer.inventory.addStack(loot);
                    return itemstack;
                case 3:
                    loot = new ItemStack(AetherExItems.SantaBoots, 1);
                    entityplayer.inventory.addStack(loot);
                    return itemstack;
                case 4:
                    loot = new ItemStack(AetherExItems.SantaGloves, 1);
                    entityplayer.inventory.addStack(loot);
                    return itemstack;
                case 5:
                    loot = new ItemStack(AetherExItems.CandyCaneSword, 1);
                    entityplayer.inventory.addStack(loot);
                    return itemstack;
                case 6:
                    min = 25;
                    max = 64;
                    amount = (new Random()).nextInt(max - min + 1) + min;
                    loot = new ItemStack(AetherExBlocks.CandyCaneGreen.asItem(), amount);
                    entityplayer.inventory.addStack(loot);
                    return itemstack;
                case 7:
                    min = 25;
                    max = 64;
                    amount = (new Random()).nextInt(max - min + 1) + min;
                    loot = new ItemStack(AetherExBlocks.CandyCaneRed.asItem(), amount);
                    entityplayer.inventory.addStack(loot);
                    return itemstack;
                case 8:
                    min = 25;
                    max = 64;
                    amount = (new Random()).nextInt(max - min + 1) + min;
                    loot = new ItemStack(AetherExBlocks.Gingerbread.asItem(), amount);
                    entityplayer.inventory.addStack(loot);
                    return itemstack;
                case 9:
                    min = 6;
                    max = 10;
                    amount = (new Random()).nextInt(max - min + 1) + min;
                    byte metaMin = 0;
                    byte metaMax = 2;
                    int meta = (new Random()).nextInt(metaMax - metaMin + 1) + metaMin;
                    loot = new ItemStack(AetherExBlocks.Present.asItem(), amount, meta);
                    entityplayer.inventory.addStack(loot);
                    return itemstack;
                case 10:
                    min = 25;
                    max = 64;
                    amount = (new Random()).nextInt(max - min + 1) + min;
                    loot = new ItemStack(AetherExBlocks.ChristmasLeaves.asItem(), amount);
                    entityplayer.inventory.addStack(loot);
                    return itemstack;
            }
        }
        return itemstack;
    }
}