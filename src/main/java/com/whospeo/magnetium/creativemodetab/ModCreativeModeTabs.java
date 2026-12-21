package com.whospeo.magnetium.creativemodetab;

import com.whospeo.magnetium.Magnetium;
import com.whospeo.magnetium.item.ModItems;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModCreativeModeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, Magnetium.MODID);

    public static final Supplier<CreativeModeTab> MAGNETIUM_ITEMS_TAB = CREATIVE_MODE_TABS.register("magnetium_items_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(ModItems.MAGNET_TIER_1.get()))
                    .title(Component.translatable("creativetab.magnetium.magnetium_items_tab"))
                    .displayItems((itemDisplayParameters, output) -> {
                        output.accept(ModItems.NORTH_POLE);
                        output.accept(ModItems.SOUTH_POLE);
                        output.accept(ModItems.IRON_STICK);
                        output.accept(ModItems.MAGNET_TIER_1);
                        output.accept(ModItems.MAGNET_TIER_2);
                        output.accept(ModItems.MAGNET_TIER_3);
                        output.accept(ModItems.MAGNETIC_HAMMER);
                    })
                    .build());

    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TABS.register(eventBus);
    }
}
