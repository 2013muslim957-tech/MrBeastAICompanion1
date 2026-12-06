package com.elementx.item;

import com.elementx.ElementXMod;
import com.elementx.block.ElementXBlocks;
import java.util.function.Function;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class ElementXItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, ElementXMod.MOD_ID);

    public static final RegistryObject<Item> SUPER_TORCH = ITEMS.register("super_torch",
            () -> new BlockItem(ElementXBlocks.SUPER_TORCH.get(),
                    new Item.Properties().setId(ITEMS.key("super_torch")).useBlockDescriptionPrefix()));
    public static final RegistryObject<Item> NEGATIVE_TORCH = ITEMS.register("negative_torch",
            () -> new BlockItem(ElementXBlocks.NEGATIVE_TORCH.get(),
                    new Item.Properties().setId(ITEMS.key("negative_torch")).useBlockDescriptionPrefix()));

    // сила, огонь
    public static final RegistryObject<Item> TNT_X2 =
            explosive("tnt_x2", 16.0F, false);
    public static final RegistryObject<Item> TNT_X4 =
            explosive("tnt_x4", 32.0F, true);
    public static final RegistryObject<Item> TNT_X8 =
            explosive("tnt_x8", 64.0F, true);
    public static final RegistryObject<Item> TNT_X16 =
            explosive("tnt_x16", 100.0F, true);
    public static final RegistryObject<Item> TNT_X32 =
            explosive("tnt_x32", 150.0F, true);
    public static final RegistryObject<Item> TNT_X64 =
            explosive("tnt_x64", 200.0F, true);
    public static final RegistryObject<Item> TNT_X128 =
            explosive("tnt_x128", 400.0F, true);
    public static final RegistryObject<Item> TNT_X256 =
            explosive("tnt_x256", 800.0F, true);
    public static final RegistryObject<Item> TNT_X512 =
            explosive("tnt_x512", 1600.0F, true);
    public static final RegistryObject<Item> TNT_X1024 =
            explosive("tnt_x1024", 3200.0F, true);

    // С 1.21.2 у каждого предмета в Item.Properties обязан быть задан id.
    private static RegistryObject<Item> explosive(String name, float power, boolean fire) {
        Function<Item.Properties, Item> f = p -> new ElementXExplosiveItem(p.stacksTo(64), power, fire);
        return ITEMS.register(name, () -> f.apply(
                new Item.Properties().setId(ITEMS.key(name)).useItemDescriptionPrefix()));
    }

    private ElementXItems() {}
}
