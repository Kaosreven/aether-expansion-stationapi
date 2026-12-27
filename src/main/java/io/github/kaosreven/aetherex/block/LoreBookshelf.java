package io.github.kaosreven.aetherex.block;

import com.matthewperiut.aether.blockentity.container.ContainerLore;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.world.World;
import net.modificationstation.stationapi.api.gui.screen.container.GuiHelper;
import net.modificationstation.stationapi.api.template.block.TemplateBlock;
import net.modificationstation.stationapi.api.util.Identifier;

import static io.github.kaosreven.aetherex.AetherEx.NAMESPACE;

public class LoreBookshelf extends TemplateBlock {
    public static int topTexture;
    public static int sideTexture;

    public LoreBookshelf(Identifier blockID) {
        super(blockID, Material.WOOD);
        setHardness(2.0F);
        setSoundGroup(Block.WOOD_SOUND_GROUP);
    }

    @Override
    public int getTexture(int i) {
        if (i == 1) {
            return topTexture;
        } else {
            return i == 0 ? topTexture : sideTexture;
        }
    }

    @Override
    public boolean onUse(World world, int i, int j, int k, PlayerEntity player) {
        GuiHelper.openGUI(player, NAMESPACE.id("openLoreBookshelf"), player.inventory, new ContainerLore(player.inventory));
        return true;
    }
}
