package io.github.kaosreven.aetherex.achievement;

import com.matthewperiut.aether.achievement.AetherACPage;
import com.matthewperiut.aether.block.AetherBlocks;
import net.minecraft.achievement.Achievement;
import net.modificationstation.stationapi.api.client.gui.screen.achievement.AchievementPage;
import net.modificationstation.stationapi.api.util.Identifier;

import java.util.Random;

import static io.github.kaosreven.aetherex.AetherEx.NAMESPACE;

public class AetherExAchievementPage extends AchievementPage {

    public AetherExAchievementPage(Identifier id) {
        super(id);
    }

    public static void register(net.minecraft.achievement.Achievement... achievements) {
        AetherExAchievementPage achievementPage = new AetherExAchievementPage(NAMESPACE.id("aetherex"));
        achievementPage.addAchievements(achievements);
    }

    @Override
    public int getBackgroundTexture(Random random, int column, int row, int randomizedRow, int currentTexture) {
        int texture = AetherBlocks.DungeonStone.getTexture(0, 1);
        int rand = random.nextInt(1 + row) + row / 2;
        if(rand == 8 || rand == 22) {
            texture = AetherBlocks.LightDungeonStone.getTexture(0, 1);
        }
        return texture;
    }
}
