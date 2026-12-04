package com.bleedthrough.meatscape.core.registry;

import com.bleedthrough.meatscape.Meatscape;
import java.util.List;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

/** Creative tabs grouped by content role instead of one flat registration-order list.
 * Burning Wound, End Wormhole and Ancient Anchor are world-gen only (no BlockItem) and stay out of tabs. */
public final class MeatscapeCreativeTabs {
    private static final DeferredRegister<CreativeModeTab> TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, Meatscape.MOD_ID);

    private static final List<String> TISSUE_BLOCKS = List.of(
            "changed_stone", "ossified_stone", "dermal_soil", "dermal_film", "dermal_panel",
            "vascular_mat", "artery", "nutrient_mound", "charred_scar", "regenerative_membrane");

    private static final List<String> MACHINES = List.of(
            "heart_pump", "hematic_actuator", "enzyme_vat", "gestation_pod",
            "neural_sensor", "neural_fiber", "neural_actuator", "base_anchor");

    private static final List<String> ANOMALIES = List.of("rift_core", "maw_gateway");

    private static final List<RegistryObject<Item>> MATERIAL_ITEMS = List.of(
            MeatscapeItems.RAW_TISSUE, MeatscapeItems.COLLAGEN, MeatscapeItems.PREPARED_TISSUE,
            MeatscapeItems.NUTRIENT_PASTE, MeatscapeItems.LIVING_POULTICE,
            MeatscapeItems.MAW_GRAZER_SPAWN_EGG, MeatscapeItems.IMMUNE_ORGANISM_SPAWN_EGG);

    private static CreativeModeTab.Builder blockTab(String name, String iconBlock, List<String> blocks) {
        return CreativeModeTab.builder()
                .title(Component.translatable("itemGroup.meatscape." + name))
                .icon(() -> new ItemStack(MeatscapeBlocks.itemOf(iconBlock).get()))
                .displayItems((params, output) -> blocks.forEach(id -> output.accept(MeatscapeBlocks.itemOf(id).get())));
    }

    public static final RegistryObject<CreativeModeTab> TISSUE =
            TABS.register("tissue", () -> blockTab("tissue", "vascular_mat", TISSUE_BLOCKS).build());
    public static final RegistryObject<CreativeModeTab> BIOINDUSTRY =
            TABS.register("bioindustry", () -> blockTab("bioindustry", "heart_pump", MACHINES).build());
    public static final RegistryObject<CreativeModeTab> ANOMALY =
            TABS.register("anomaly", () -> blockTab("anomaly", "rift_core", ANOMALIES).build());
    public static final RegistryObject<CreativeModeTab> MATERIALS_TAB =
            TABS.register("materials", () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.meatscape.materials"))
                    .icon(() -> new ItemStack(MeatscapeItems.RAW_TISSUE.get()))
                    .displayItems((params, output) -> MATERIAL_ITEMS.forEach(entry -> output.accept(entry.get())))
                    .build());

    private MeatscapeCreativeTabs() { }

    public static void register(IEventBus bus) {
        TABS.register(bus);
    }
}
