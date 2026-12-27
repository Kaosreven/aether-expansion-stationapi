package io.github.kaosreven.aetherex.block;

import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.modificationstation.stationapi.api.block.MetaNamedBlockItemProvider;
import net.modificationstation.stationapi.api.template.block.TemplateBlock;
import net.modificationstation.stationapi.api.util.Identifier;

public class Present extends TemplateBlock implements MetaNamedBlockItemProvider {
    public static int sprTop1;
    public static int sprTop2;
    public static int sprTop3;
    public static int sprSide1;
    public static int sprSide2;
    public static int sprSide3;

    public Present(Identifier identifier) {
        super(identifier, Material.WOOD);
        setHardness(1.5F);
        setSoundGroup(Block.WOOD_SOUND_GROUP);
    }

    @Override
    public int getTexture(int side, int meta) {
        if (side == 1) {
            return switch (meta) {
                case 1 -> sprTop2;
                case 2 -> sprTop3;
                default -> sprTop1;
            };
        } else if (side == 0) {
            return switch (meta) {
                case 1 -> sprTop2;
                case 2 -> sprTop3;
                default -> sprTop1;
            };
        } else {
            return switch (meta) {
                case 1 -> sprSide2;
                case 2 -> sprSide3;
                default -> sprSide1;
            };
        }
    }

    @Override
    protected int getDroppedItemMeta(int blockMeta) {
        return blockMeta;
    }

    @Override
    public int[] getValidMetas() {
        return new int[]{0, 1, 2};
    }
}