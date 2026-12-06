package com.atari09.myfirstcreatemodaddon.capabilities;

import com.atari09.myfirstcreatemodaddon.block.entity.ModBlockEntityTypes;
import com.atari09.myfirstcreatemodaddon.block.entity.OreDuplicatorBlockEntity;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;

public class ModCapabilities {
    public static void register(RegisterCapabilitiesEvent event){
        event.registerBlockEntity(
                Capabilities.ItemHandler.BLOCK,
                ModBlockEntityTypes.ORE_DUPLICATOR.get(),
                OreDuplicatorBlockEntity::getItemHandler);
    }
}
