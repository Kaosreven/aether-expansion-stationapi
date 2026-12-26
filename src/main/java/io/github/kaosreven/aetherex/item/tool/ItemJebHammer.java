package io.github.kaosreven.aetherex.item.tool;

import com.matthewperiut.aether.block.AetherBlocks;
import io.github.kaosreven.aetherex.events.common.AetherExItems;
import io.github.kaosreven.aetherex.util.AccessoryUtils;
import net.fabricmc.api.EnvType;
import net.fabricmc.loader.FabricLoader;
import net.minecraft.block.Block;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ToolMaterial;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.World;
import net.modificationstation.stationapi.api.registry.BlockRegistry;
import net.modificationstation.stationapi.api.util.Identifier;

import java.util.Random;

import static io.github.kaosreven.aetherex.item.accessory.ItemLuckyPendant.luckyRandomReady;
import static io.github.kaosreven.aetherex.item.accessory.ItemLuckyPendant.luckyRandomTick;

public class ItemJebHammer extends ItemGenericAetherPaxel {
    public static boolean areaMode = false;
    public ItemJebHammer(Identifier identifier, ToolMaterial material) {
        super(identifier, material);
    }

    @Override
    public float getMiningSpeedMultiplier(ItemStack itemstack, Block block) {
        return !areaMode ? 12.0F : 6.0F;
    }

    @SuppressWarnings("deprecation")
    @Override
    public ItemStack use(ItemStack stack, World world, PlayerEntity user) {
        if(FabricLoader.INSTANCE.getEnvironmentType() == EnvType.CLIENT && world.isRemote) return stack;
        NbtCompound nbtCompound = stack.getStationNbt();
        if (nbtCompound.getBoolean("areaMode")) user.sendMessage("Area mode disabled");
        else user.sendMessage("Area mode enabled");
        nbtCompound.putBoolean("areaMode", !nbtCompound.getBoolean("areaMode"));
        return stack;
    }

    @Override
    public boolean postMine(ItemStack stack, int blockId, int x, int y, int z, LivingEntity miner) {
        areaMode = stack.getStationNbt().getBoolean("areaMode");
        if (!areaMode && luckyRandomReady) {
            if (blockId == AetherBlocks.AmbrosiumOre.id || blockId == AetherBlocks.ZaniteOre.id || blockId == AetherBlocks.GravititeOre.id) {
                int next = (new Random()).nextInt(20);
                if(next == 1 || next == 2 || next == 3) {
                    int Dropped = BlockRegistry.INSTANCE.get(blockId).getDroppedItemId(0, null);
                    ItemEntity result = new ItemEntity(miner.world, x, y, z, new ItemStack(Dropped, 1, 0));
                    miner.world.spawnEntity(result);
                    luckyRandomTick = 0;
                    luckyRandomReady = false;
                    AccessoryUtils.UseAccessory((PlayerEntity) miner, AetherExItems.LuckyPendant);
                }
            }
        }
        areaModeHandling(stack, x, y, z , miner);
        return true;
    }

    private void areaModeHandling(ItemStack stack, int x, int y, int z, LivingEntity miner) {
        World world = miner.world;
        if(!world.isRemote) {
            if(!areaMode) {
                stack.damage(1, miner);
            } else {
                int pitch = MathHelper.floor((double)miner.pitch);
                int rot = MathHelper.floor((double)(miner.yaw * 4.0F / 360.0F) + 0.5D) & 3;
                if (!miner.isSneaking()) {
                    stack.damage(5, miner);
                    if (pitch < 60 && pitch > -60) {
                        if (rot == 0 || rot == 2) {
                            this.breakBlockAt(x, y + 1, z, world);
                            this.breakBlockAt(x - 1, y + 1, z, world);
                            this.breakBlockAt(x + 1, y + 1, z, world);
                            this.breakBlockAt(x - 1, y, z, world);
                            this.breakBlockAt(x + 1, y, z, world);
                            this.breakBlockAt(x + 1, y - 1, z, world);
                            this.breakBlockAt(x - 1, y - 1, z, world);
                            this.breakBlockAt(x, y - 1, z, world);
                        }

                        if (rot == 1 || rot == 3) {
                            this.breakBlockAt(x, y, z - 1, world);
                            this.breakBlockAt(x, y, z + 1, world);
                            this.breakBlockAt(x, y + 1, z - 1, world);
                            this.breakBlockAt(x, y + 1, z, world);
                            this.breakBlockAt(x, y + 1, z + 1, world);
                            this.breakBlockAt(x, y - 1, z + 1, world);
                            this.breakBlockAt(x, y - 1, z, world);
                            this.breakBlockAt(x, y - 1, z - 1, world);
                        }

                    } else {
                        this.breakBlockAt(x + 1, y, z, world);
                        this.breakBlockAt(x - 1, y, z, world);
                        this.breakBlockAt(x + 1, y, z + 1, world);
                        this.breakBlockAt(x - 1, y, z + 1, world);
                        this.breakBlockAt(x, y, z + 1, world);
                        this.breakBlockAt(x, y, z - 1, world);
                        this.breakBlockAt(x + 1, y, z - 1, world);
                        this.breakBlockAt(x - 1, y, z - 1, world);
                    }
                }
                else {
                    stack.damage(1, miner);
                }
            }
        }
    }

    private void breakBlockAt(int x, int y, int z, World world) {
        Block toBreak = world.getBlockState(x, y, z).getBlock();
        if(areaMode && toBreak != null && toBreak.getHardness() > 0.0F && !world.isRemote) {
            toBreak.dropStacks(world, x, y, z, world.getBlockMeta(x, y, z));
            world.setBlock(x, y, z, 0);
        }
    }
}
