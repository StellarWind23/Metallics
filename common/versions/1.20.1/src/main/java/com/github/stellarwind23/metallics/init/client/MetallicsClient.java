package com.github.stellarwind23.metallics.init.client;

import com.github.stellarwind23.metallics.content.block.MetallicsBlocks;
import com.github.stellarwind23.metallics.init.Metallics;
import dev.architectury.registry.client.rendering.RenderTypeRegistry;
import com.github.stellarwind23.metallics.content.particle.MetallicsParticleTypes;
import com.github.stellarwind23.metallics.content.blockentity.client.MCampfireRenderer;
import com.github.stellarwind23.metallics.content.blockentity.MetallicsBlockEntityTypes;
import dev.architectury.registry.client.rendering.BlockEntityRendererRegistry;
import net.minecraft.client.particle.FlameParticle;
import net.minecraft.client.particle.LavaParticle;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.SpriteSet;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.client.renderer.RenderType;

import java.util.function.BiConsumer;
import java.util.function.Function;

public class MetallicsClient {

    public static void init() {

        Metallics.LOGGER.info("Initializing particle code...");

        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.VERIDIAN_TORCH.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.FERROUS_TORCH.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.AZURE_TORCH.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.PALE_TORCH.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.INFERNAL_TORCH.get());

        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.VERIDIAN_WALL_TORCH.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.FERROUS_WALL_TORCH.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.AZURE_WALL_TORCH.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.PALE_WALL_TORCH.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.INFERNAL_WALL_TORCH.get());

        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.COPPER_LADDER.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.EXPOSED_COPPER_LADDER.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.WEATHERED_COPPER_LADDER.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.OXIDIZED_COPPER_LADDER.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.WAXED_COPPER_LADDER.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.WAXED_EXPOSED_COPPER_LADDER.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.WAXED_WEATHERED_COPPER_LADDER.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.WAXED_OXIDIZED_COPPER_LADDER.get());

        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.VERIDIAN_LANTERN.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.EXPOSED_VERIDIAN_LANTERN.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.WEATHERED_VERIDIAN_LANTERN.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.OXIDIZED_VERIDIAN_LANTERN.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.WAXED_VERIDIAN_LANTERN.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.WAXED_EXPOSED_VERIDIAN_LANTERN.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.WAXED_WEATHERED_VERIDIAN_LANTERN.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.WAXED_OXIDIZED_VERIDIAN_LANTERN.get());

        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.COPPER_CHAIN.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.EXPOSED_COPPER_CHAIN.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.WEATHERED_COPPER_CHAIN.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.OXIDIZED_COPPER_CHAIN.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.WAXED_COPPER_CHAIN.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.WAXED_EXPOSED_COPPER_CHAIN.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.WAXED_WEATHERED_COPPER_CHAIN.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.WAXED_OXIDIZED_COPPER_CHAIN.get());

        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.COPPER_BARS.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.EXPOSED_COPPER_BARS.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.WEATHERED_COPPER_BARS.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.OXIDIZED_COPPER_BARS.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.WAXED_COPPER_BARS.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.WAXED_EXPOSED_COPPER_BARS.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.WAXED_WEATHERED_COPPER_BARS.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.WAXED_OXIDIZED_COPPER_BARS.get());

        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.COPPER_DOOR.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.EXPOSED_COPPER_DOOR.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.WEATHERED_COPPER_DOOR.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.OXIDIZED_COPPER_DOOR.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.WAXED_COPPER_DOOR.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.WAXED_EXPOSED_COPPER_DOOR.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.WAXED_WEATHERED_COPPER_DOOR.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.WAXED_OXIDIZED_COPPER_DOOR.get());

        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.COPPER_TRAPDOOR.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.EXPOSED_COPPER_TRAPDOOR.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.WEATHERED_COPPER_TRAPDOOR.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.OXIDIZED_COPPER_TRAPDOOR.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.WAXED_COPPER_TRAPDOOR.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.WAXED_EXPOSED_COPPER_TRAPDOOR.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.WAXED_WEATHERED_COPPER_TRAPDOOR.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.WAXED_OXIDIZED_COPPER_TRAPDOOR.get());

        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.COPPER_GRATE.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.EXPOSED_COPPER_GRATE.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.WEATHERED_COPPER_GRATE.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.OXIDIZED_COPPER_GRATE.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.WAXED_COPPER_GRATE.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.WAXED_EXPOSED_COPPER_GRATE.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.WAXED_WEATHERED_COPPER_GRATE.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.WAXED_OXIDIZED_COPPER_GRATE.get());

        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.COPPER_LANTERN.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.EXPOSED_COPPER_LANTERN.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.WEATHERED_COPPER_LANTERN.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.OXIDIZED_COPPER_LANTERN.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.WAXED_COPPER_LANTERN.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.WAXED_EXPOSED_COPPER_LANTERN.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.WAXED_WEATHERED_COPPER_LANTERN.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.WAXED_OXIDIZED_COPPER_LANTERN.get());

        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.COPPER_SOUL_LANTERN.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.EXPOSED_COPPER_SOUL_LANTERN.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.WEATHERED_COPPER_SOUL_LANTERN.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.OXIDIZED_COPPER_SOUL_LANTERN.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.WAXED_COPPER_SOUL_LANTERN.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.WAXED_EXPOSED_COPPER_SOUL_LANTERN.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.WAXED_WEATHERED_COPPER_SOUL_LANTERN.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.WAXED_OXIDIZED_COPPER_SOUL_LANTERN.get());

        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.COPPER_MESH.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.EXPOSED_COPPER_MESH.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.WEATHERED_COPPER_MESH.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.OXIDIZED_COPPER_MESH.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.WAXED_COPPER_MESH.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.WAXED_EXPOSED_COPPER_MESH.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.WAXED_WEATHERED_COPPER_MESH.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.WAXED_OXIDIZED_COPPER_MESH.get());

        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.COPPER_GRATE_SLAB.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.EXPOSED_COPPER_GRATE_SLAB.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.WEATHERED_COPPER_GRATE_SLAB.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.OXIDIZED_COPPER_GRATE_SLAB.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.WAXED_COPPER_GRATE_SLAB.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.WAXED_EXPOSED_COPPER_GRATE_SLAB.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.WAXED_WEATHERED_COPPER_GRATE_SLAB.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.WAXED_OXIDIZED_COPPER_GRATE_SLAB.get());

        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.COPPER_MESH_FENCE.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.EXPOSED_COPPER_MESH_FENCE.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.WEATHERED_COPPER_MESH_FENCE.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.OXIDIZED_COPPER_MESH_FENCE.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.WAXED_COPPER_MESH_FENCE.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.WAXED_EXPOSED_COPPER_MESH_FENCE.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.WAXED_WEATHERED_COPPER_MESH_FENCE.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.WAXED_OXIDIZED_COPPER_MESH_FENCE.get());

        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.COPPER_MESH_GATE.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.EXPOSED_COPPER_MESH_GATE.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.WEATHERED_COPPER_MESH_GATE.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.OXIDIZED_COPPER_MESH_GATE.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.WAXED_COPPER_MESH_GATE.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.WAXED_EXPOSED_COPPER_MESH_GATE.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.WAXED_WEATHERED_COPPER_MESH_GATE.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.WAXED_OXIDIZED_COPPER_MESH_GATE.get());

        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.COPPER_MESH_DOOR.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.EXPOSED_COPPER_MESH_DOOR.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.WEATHERED_COPPER_MESH_DOOR.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.OXIDIZED_COPPER_MESH_DOOR.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.WAXED_COPPER_MESH_DOOR.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.WAXED_EXPOSED_COPPER_MESH_DOOR.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.WAXED_WEATHERED_COPPER_MESH_DOOR.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.WAXED_OXIDIZED_COPPER_MESH_DOOR.get());

        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.COPPER_MESH_TRAPDOOR.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.EXPOSED_COPPER_MESH_TRAPDOOR.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.WEATHERED_COPPER_MESH_TRAPDOOR.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.OXIDIZED_COPPER_MESH_TRAPDOOR.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.WAXED_COPPER_MESH_TRAPDOOR.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.WAXED_EXPOSED_COPPER_MESH_TRAPDOOR.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.WAXED_WEATHERED_COPPER_MESH_TRAPDOOR.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.WAXED_OXIDIZED_COPPER_MESH_TRAPDOOR.get());

        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.COPPER_GLASS.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.EXPOSED_COPPER_GLASS.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.WEATHERED_COPPER_GLASS.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.OXIDIZED_COPPER_GLASS.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.WAXED_COPPER_GLASS.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.WAXED_EXPOSED_COPPER_GLASS.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.WAXED_WEATHERED_COPPER_GLASS.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.WAXED_OXIDIZED_COPPER_GLASS.get());

        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.COPPER_GLASS_SLAB.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.EXPOSED_COPPER_GLASS_SLAB.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.WEATHERED_COPPER_GLASS_SLAB.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.OXIDIZED_COPPER_GLASS_SLAB.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.WAXED_COPPER_GLASS_SLAB.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.WAXED_EXPOSED_COPPER_GLASS_SLAB.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.WAXED_WEATHERED_COPPER_GLASS_SLAB.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.WAXED_OXIDIZED_COPPER_GLASS_SLAB.get());

        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.COPPER_GLASS_PANE.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.EXPOSED_COPPER_GLASS_PANE.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.WEATHERED_COPPER_GLASS_PANE.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.OXIDIZED_COPPER_GLASS_PANE.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.WAXED_COPPER_GLASS_PANE.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.WAXED_EXPOSED_COPPER_GLASS_PANE.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.WAXED_WEATHERED_COPPER_GLASS_PANE.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.WAXED_OXIDIZED_COPPER_GLASS_PANE.get());

        RenderTypeRegistry.register(RenderType.translucent(), MetallicsBlocks.COPPER_TINTED_GLASS.get());
        RenderTypeRegistry.register(RenderType.translucent(), MetallicsBlocks.EXPOSED_COPPER_TINTED_GLASS.get());
        RenderTypeRegistry.register(RenderType.translucent(), MetallicsBlocks.WEATHERED_COPPER_TINTED_GLASS.get());
        RenderTypeRegistry.register(RenderType.translucent(), MetallicsBlocks.OXIDIZED_COPPER_TINTED_GLASS.get());
        RenderTypeRegistry.register(RenderType.translucent(), MetallicsBlocks.WAXED_COPPER_TINTED_GLASS.get());
        RenderTypeRegistry.register(RenderType.translucent(), MetallicsBlocks.WAXED_EXPOSED_COPPER_TINTED_GLASS.get());
        RenderTypeRegistry.register(RenderType.translucent(), MetallicsBlocks.WAXED_WEATHERED_COPPER_TINTED_GLASS.get());
        RenderTypeRegistry.register(RenderType.translucent(), MetallicsBlocks.WAXED_OXIDIZED_COPPER_TINTED_GLASS.get());

        RenderTypeRegistry.register(RenderType.translucent(), MetallicsBlocks.COPPER_TINTED_GLASS_SLAB.get());
        RenderTypeRegistry.register(RenderType.translucent(), MetallicsBlocks.EXPOSED_COPPER_TINTED_GLASS_SLAB.get());
        RenderTypeRegistry.register(RenderType.translucent(), MetallicsBlocks.WEATHERED_COPPER_TINTED_GLASS_SLAB.get());
        RenderTypeRegistry.register(RenderType.translucent(), MetallicsBlocks.OXIDIZED_COPPER_TINTED_GLASS_SLAB.get());
        RenderTypeRegistry.register(RenderType.translucent(), MetallicsBlocks.WAXED_COPPER_TINTED_GLASS_SLAB.get());
        RenderTypeRegistry.register(RenderType.translucent(), MetallicsBlocks.WAXED_EXPOSED_COPPER_TINTED_GLASS_SLAB.get());
        RenderTypeRegistry.register(RenderType.translucent(), MetallicsBlocks.WAXED_WEATHERED_COPPER_TINTED_GLASS_SLAB.get());
        RenderTypeRegistry.register(RenderType.translucent(), MetallicsBlocks.WAXED_OXIDIZED_COPPER_TINTED_GLASS_SLAB.get());

        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.VERIDIAN_CAMPFIRE.get());

        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.IRON_LADDER.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.IRON_MESH.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.IRON_MESH_FENCE.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.IRON_GRATE.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.IRON_MESH_GATE.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.IRON_MESH_DOOR.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.IRON_MESH_TRAPDOOR.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.IRON_GLASS.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.IRON_GLASS_PANE.get());
        RenderTypeRegistry.register(RenderType.translucent(), MetallicsBlocks.IRON_TINTED_GLASS.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.FERROUS_LANTERN.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.FERROUS_CAMPFIRE.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.IRON_GLASS_SLAB.get());
        RenderTypeRegistry.register(RenderType.translucent(), MetallicsBlocks.IRON_TINTED_GLASS_SLAB.get());

        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.BLUE_IRON_LADDER.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.BLUE_IRON_CHAIN.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.BLUE_IRON_BARS.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.BLUE_IRON_LANTERN.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.BLUE_IRON_SOUL_LANTERN.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.BLUE_IRON_DOOR.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.BLUE_IRON_TRAPDOOR.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.BLUE_IRON_MESH.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.BLUE_IRON_MESH_FENCE.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.BLUE_IRON_MESH_DOOR.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.BLUE_IRON_MESH_TRAPDOOR.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.BLUE_IRON_GRATE.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.BLUE_IRON_MESH_GATE.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.BLUE_IRON_GLASS.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.BLUE_IRON_GLASS_PANE.get());
        RenderTypeRegistry.register(RenderType.translucent(), MetallicsBlocks.BLUE_IRON_TINTED_GLASS.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.BLUE_IRON_GLASS_SLAB.get());
        RenderTypeRegistry.register(RenderType.translucent(), MetallicsBlocks.BLUE_IRON_TINTED_GLASS_SLAB.get());

        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.PALE_CAMPFIRE.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.PALE_LANTERN.get());

        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.GOLD_LADDER.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.GOLD_CHAIN.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.GOLD_BARS.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.GOLD_LANTERN.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.GOLD_SOUL_LANTERN.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.GOLD_DOOR.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.GOLD_MESH.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.GOLD_MESH_FENCE.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.GOLD_MESH_DOOR.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.GOLD_MESH_TRAPDOOR.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.GOLD_GRATE.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.AZURE_LANTERN.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.AZURE_CAMPFIRE.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.GOLD_MESH_GATE.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.GOLD_GLASS.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.GOLD_GLASS_PANE.get());
        RenderTypeRegistry.register(RenderType.translucent(), MetallicsBlocks.GOLD_TINTED_GLASS.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.GOLD_GLASS_SLAB.get());
        RenderTypeRegistry.register(RenderType.translucent(), MetallicsBlocks.GOLD_TINTED_GLASS_SLAB.get());

        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.NETHERITE_LADDER.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.NETHERITE_CHAIN.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.NETHERITE_BARS.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.NETHERITE_LANTERN.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.NETHERITE_SOUL_LANTERN.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.INFERNAL_LANTERN.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.INFERNAL_CAMPFIRE.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.NETHERITE_DOOR.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.NETHERITE_MESH.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.NETHERITE_MESH_FENCE.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.NETHERITE_MESH_DOOR.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.NETHERITE_MESH_TRAPDOOR.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.NETHERITE_GRATE.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.NETHERITE_MESH_GATE.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.NETHERITE_GLASS.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.NETHERITE_GLASS_PANE.get());
        RenderTypeRegistry.register(RenderType.translucent(), MetallicsBlocks.NETHERITE_TINTED_GLASS.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.NETHERITE_GLASS_SLAB.get());
        RenderTypeRegistry.register(RenderType.translucent(), MetallicsBlocks.NETHERITE_TINTED_GLASS_SLAB.get());

        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.IRON_GRATE_SLAB.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.BLUE_IRON_GRATE_SLAB.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.GOLD_GRATE_SLAB.get());
        RenderTypeRegistry.register(RenderType.cutout(), MetallicsBlocks.NETHERITE_GRATE_SLAB.get());

        // Block entity renderer
        BlockEntityRendererRegistry.register(MetallicsBlockEntityTypes.CAMPFIRE.get(), MCampfireRenderer::new);

        Metallics.LOGGER.info("Metallics blockRenderTypes/renderers registered!");
    }

    /**
     * Separate from {@link #init} because each loader registers particle providers at a different time:
     * Fabric during particle init, Forge during RegisterParticleProvidersEvent.
     */
    public static void registerParticles(BiConsumer<SimpleParticleType, Function<SpriteSet, ParticleProvider<SimpleParticleType>>> registrar) {
        registrar.accept(MetallicsParticleTypes.VERIDIAN_FLAME.get(), FlameParticle.Provider::new);
        registrar.accept(MetallicsParticleTypes.VERIDIAN_EMBER.get(), LavaParticle.Provider::new);
        registrar.accept(MetallicsParticleTypes.FERROUS_FLAME.get(), FlameParticle.Provider::new);
        registrar.accept(MetallicsParticleTypes.FERROUS_EMBER.get(), LavaParticle.Provider::new);
        registrar.accept(MetallicsParticleTypes.AZURE_FLAME.get(), FlameParticle.Provider::new);
        registrar.accept(MetallicsParticleTypes.AZURE_EMBER.get(), LavaParticle.Provider::new);
        registrar.accept(MetallicsParticleTypes.INFERNAL_FLAME.get(), FlameParticle.Provider::new);
        registrar.accept(MetallicsParticleTypes.INFERNAL_EMBER.get(), LavaParticle.Provider::new);
        registrar.accept(MetallicsParticleTypes.PALE_FLAME.get(), FlameParticle.Provider::new);
        registrar.accept(MetallicsParticleTypes.PALE_EMBER.get(), LavaParticle.Provider::new);
    }
}
