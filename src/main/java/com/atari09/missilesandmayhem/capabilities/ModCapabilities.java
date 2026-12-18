package com.atari09.missilesandmayhem.capabilities;

import com.atari09.missilesandmayhem.block.entity.LaunchPadBlockEntity;
import com.atari09.missilesandmayhem.block.entity.ModBlockEntityTypes;
import com.atari09.missilesandmayhem.block.entity.OreDuplicatorBlockEntity;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;

public class ModCapabilities {
    public static void register(RegisterCapabilitiesEvent event){
        event.registerBlockEntity(
                Capabilities.ItemHandler.BLOCK,
                ModBlockEntityTypes.ORE_DUPLICATOR.get(),
                OreDuplicatorBlockEntity::getItemHandler);

        event.registerBlockEntity(
                Capabilities.ItemHandler.BLOCK,
                ModBlockEntityTypes.LAUNCHPAD_BE.get(),
                LaunchPadBlockEntity::getItemHandler);
    }
}
