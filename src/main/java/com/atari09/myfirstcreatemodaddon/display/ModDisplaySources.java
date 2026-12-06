package com.atari09.myfirstcreatemodaddon.display;

import com.atari09.myfirstcreatemodaddon.MyFirstCreateAddonMod;
import com.simibubi.create.api.behaviour.display.DisplaySource;
import com.tterrag.registrate.util.entry.RegistryEntry;

/**
 * Display source registration. Attach an entry to a block in AllBlocks with
 * transform(DisplaySource.displaySource(entry)).
 */
public class ModDisplaySources {

    public static final RegistryEntry<DisplaySource, ExampleDisplaySource> EXAMPLE_SOURCE = MyFirstCreateAddonMod.REGISTRATE
            .displaySource("example_source", ExampleDisplaySource::new)
            .register();

    public static void register() {
        // Force class loading to trigger Registrate calls
    }
}
