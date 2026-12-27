package io.github.kaosreven.aetherex.block;

import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.modificationstation.stationapi.api.template.block.TemplateTranslucentBlock;
import net.modificationstation.stationapi.api.util.Identifier;

public class ChristmasLeaves extends TemplateTranslucentBlock {
    public static int spr;

    public ChristmasLeaves(Identifier identifier) {
        super(identifier, spr, Material.LEAVES, false);
        setHardness(0.3F);
        setSoundGroup(Block.DIRT_SOUND_GROUP);
    }

    @Override
    public int getTexture(int i) {
        return spr;
    }
}