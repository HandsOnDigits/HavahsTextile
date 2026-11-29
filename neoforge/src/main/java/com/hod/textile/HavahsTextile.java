package com.hod.textile;

import com.hod.textile.block.TextileBlockEntities;
import com.hod.textile.block.TextileBlocks;
import com.hod.textile.component.TextileDataComponents;
import com.hod.textile.item.TextileCreativeTabs;
import com.hod.textile.item.TextileItems;
import com.hod.textile.menu.TextileMenus;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;

@Mod(HavahsTextile.MOD_ID)
public final class HavahsTextile {

    public static final String MOD_ID = "havahstextile";

    public HavahsTextile(IEventBus modEventBus) {
        TextileDataComponents.REGISTRY.register(modEventBus);
        TextileItems.ITEMS.register(modEventBus);
        TextileCreativeTabs.CREATIVE_TABS.register(modEventBus);
        TextileBlocks.BLOCKS.register(modEventBus);
        TextileBlocks.ITEMS.register(modEventBus);
        TextileBlockEntities.BLOCK_ENTITY_TYPES.register(modEventBus);
        TextileMenus.MENUS.register(modEventBus);
    }
}
