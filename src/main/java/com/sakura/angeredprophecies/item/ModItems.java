package com.sakura.angeredprophecies.item;

import com.sakura.angeredprophecies.AngeredProphecies;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {

    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(AngeredProphecies.MODID);

    public static final DeferredItem<Item> RAWKASSANITE = ITEMS.register("rawkassanite",

            () -> new Item(new Item.Properties()));

    public static void register(IEventBus eventBus){

        ITEMS.register(eventBus);

    }
}
