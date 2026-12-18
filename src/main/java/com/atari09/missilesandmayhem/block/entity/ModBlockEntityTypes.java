package com.atari09.missilesandmayhem.block.entity;

import com.atari09.missilesandmayhem.MissilesAndMayhem;
import com.atari09.missilesandmayhem.block.ModBlocks;
import com.atari09.missilesandmayhem.block.entity.renderer.ExampleShaftRenderer;
import com.simibubi.create.content.kinetics.base.ShaftVisual;
import com.tterrag.registrate.util.entry.BlockEntityEntry;
import dev.engine_room.flywheel.api.visual.BlockEntityVisual;
import dev.engine_room.flywheel.api.visual.Visual;

/**
 * Block entity type registration.
 */
public class ModBlockEntityTypes {

    /**
     * Block entity for EXAMPLE_KINETIC_BLOCK, rendered with ExampleShaftRenderer so a
     * shaft visibly spins through the casing.
     */
    public static final BlockEntityEntry<ExampleKineticBlockEntity> EXAMPLE_KINETIC = MissilesAndMayhem.REGISTRATE
            .blockEntity("example_kinetic", ExampleKineticBlockEntity::new)
            // visual for flywheel renderer
            .visual(() -> ShaftVisual::new)
            .validBlock(ModBlocks.EXAMPLE_KINETIC_BLOCK)
            // fallback renderer if flywheel is not available
            .renderer(() -> ExampleShaftRenderer::new)
            .register();

    /**
     * Block entity for EXAMPLE_GENERATOR_BLOCK, also rendered with ExampleShaftRenderer.
     */
    public static final BlockEntityEntry<ExampleGeneratorBlockEntity> EXAMPLE_GENERATOR = MissilesAndMayhem.REGISTRATE
            .blockEntity("example_generator", ExampleGeneratorBlockEntity::new)
            .visual(() -> ShaftVisual::new)
            .validBlock(ModBlocks.EXAMPLE_GENERATOR_BLOCK)
            .renderer(() -> ExampleShaftRenderer::new)
            .register();

    public static final BlockEntityEntry<LaunchPadBlockEntity> LAUNCHPAD_BE = MissilesAndMayhem.REGISTRATE
            .blockEntity("launchpad_be", LaunchPadBlockEntity::new)
            .visual(() -> ShaftVisual::new)
            .validBlock(ModBlocks.LAUNCHPAD)
            .renderer(() -> ExampleShaftRenderer::new)
            .register();

    public static final BlockEntityEntry<OreDuplicatorBlockEntity> ORE_DUPLICATOR = MissilesAndMayhem.REGISTRATE
            .blockEntity("ore_duplicator", OreDuplicatorBlockEntity::new)
            .visual(() -> ShaftVisual::new)
            .validBlock(ModBlocks.ORE_DUPLICATOR)
            .renderer(() -> ExampleShaftRenderer::new)
            .register();

    public static void register() {
        // Force class loading to trigger Registrate calls
    }
}
