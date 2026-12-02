package com.bleedthrough.meatscape.core.registry;

import com.bleedthrough.meatscape.Meatscape;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

/** Single creative tab listing every registered Meatscape item in registration order. */
public final class MeatscapeCreativeTabs {
    private static final DeferredRegister<CreativeModeTab> TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, Meatscape.MOD_ID);

    public static final RegistryObject<CreativeModeTab> MAIN = TABS.register("main", () -> CreativeModeTab.builder()
            .title(Component.translatable("itemGroup.meatscape.main"))
            .icon(() -> new ItemStack(MeatscapeBlocks.HEART_PUMP.get()))
            .displayItems((params, output) -> {
                for (RegistryObject<Item> entry : MeatscapeItems.getEntries()) {
                    output.accept(entry.get());
                }
                for (RegistryObject<Item> entry : MeatscapeBlocks.ITEM_ENTRIES) {
                    output.accept(entry.get());
                }
            })
            .build());

    private MeatscapeCreativeTabs() { }

    public static void register(IEventBus bus) {
        TABS.register(bus);
    }
}
