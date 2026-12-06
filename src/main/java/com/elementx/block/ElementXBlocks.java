package com.elementx.block;

import com.elementx.ElementXMod;
import java.util.function.Function;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class ElementXBlocks {
    public static final DeferredRegister<Block> BLOCKS =
            DeferredRegister.create(ForgeRegistries.BLOCKS, ElementXMod.MOD_ID);

    public static final RegistryObject<Block> SUPER_TORCH =
            register("super_torch", MapColor.COLOR_RED, 15, SuperTorchBlock::new);
    public static final RegistryObject<Block> NEGATIVE_TORCH =
            register("negative_torch", MapColor.COLOR_BLUE, 7, NegativeTorchBlock::new);

    private static RegistryObject<Block> register(String name, MapColor color, int light,
                                                  Function<BlockBehaviour.Properties, Block> factory) {
        return BLOCKS.register(name, () -> factory.apply(
                BlockBehaviour.Properties.of()
                        .mapColor(color)
                        .strength(0.5F)
                        .sound(SoundType.WOOD)
                        .noOcclusion()
                        .lightLevel(state -> light)
                        .setId(BLOCKS.key(name))));
    }

    private ElementXBlocks() {}
}
