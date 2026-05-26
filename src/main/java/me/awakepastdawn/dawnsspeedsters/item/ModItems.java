package me.awakepastdawn.dawnsspeedsters.item;

import me.awakepastdawn.dawnsspeedsters.DawnsSpeedsters;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(DawnsSpeedsters.MODID);

    public static final DeferredItem<Item> VELOCITY_X = ITEMS.registerSimpleItem("velocity_x");

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
