package io.github.kaosreven.aetherex.achievement;

import com.matthewperiut.aether.achievement.AetherACPage;
import io.github.kaosreven.aetherex.events.common.AetherExBlocks;
import io.github.kaosreven.aetherex.events.common.AetherExItems;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.loader.api.FabricLoader;
import net.mine_diver.unsafeevents.listener.EventListener;
import net.minecraft.achievement.Achievement;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.modificationstation.stationapi.api.event.achievement.AchievementRegisterEvent;
import net.modificationstation.stationapi.api.event.container.slot.ItemUsedInCraftingEvent;
import net.modificationstation.stationapi.api.template.achievement.AchievementTemplate;
import net.modificationstation.stationapi.api.util.SideUtil;

import java.util.ArrayList;
import java.util.List;

import static io.github.kaosreven.aetherex.AetherEx.NAMESPACE;

public class AetherExAchievements {

    public static int acOff = 900;

    // Achievement Page
    public static AetherExAchievementPage achievementPage;
    public static List<Achievement> ACHIEVEMENTS;

    // Achievements
    public static Achievement pimpMoa;
    public static Achievement evolution;
    public static Achievement secondChance;
    public static Achievement knowledge;

    public static void giveAchievement(Achievement achievement, PlayerEntity player) {
        SideUtil.run(() -> giveAchievementClient(achievement, player), () -> giveAchievementServer());
    }

    @Environment(EnvType.CLIENT)
    public static void giveAchievementClient(Achievement achievement, PlayerEntity player) {
        if (FabricLoader.getInstance().getGameInstance() instanceof Minecraft mc) {
            if (!mc.stats.hasAchievement(achievement)) {
                if (player == null) player = mc.player;
                mc.soundManager.playSound("aether:other.achievement.achievementgen", 1.0F, 1.0F);
                player.incrementStat(achievement);
            }
        }
    }

    @Environment(EnvType.SERVER)
    public static void giveAchievementServer() {
    }

    @EventListener
    public void registerAchievements(AchievementRegisterEvent event) {
        ACHIEVEMENTS = event.achievements;
        evolution = create("evolution", AetherExItems.OrangeMoaEgg,0,0, null);
        pimpMoa = create("pimpMoa", AetherExItems.GoldenElixir, 2, 0, evolution);
        secondChance = create("secondChance", AetherExItems.ResurrectionPendant, 0, 2, null);
        knowledge = create("knowledge", AetherExBlocks.BookshelfOfLore.asItem(), 0, -2, null);
        if (FabricLoader.getInstance().getEnvironmentType() == EnvType.CLIENT) {
            AetherExAchievementPage.register(evolution, pimpMoa, secondChance, knowledge);
        }
    }

    @EventListener
    public static void itemCrafted(ItemUsedInCraftingEvent event) {
        Item crafted = event.itemCrafted.getItem();
        if (crafted == AetherExBlocks.BookshelfOfLore.asItem()) {
            giveAchievement(knowledge, event.player);
        }
    }

    public Achievement create(String name, Item icon, int x, int y, Achievement parent){
        Achievement achievement = new Achievement(acOff++, "aetherex." + name, x, y, new ItemStack(icon), parent);
        AchievementTemplate.onConstructor(achievement, NAMESPACE.id(name));
        ACHIEVEMENTS.add(achievement);
        return achievement;
    }
}
