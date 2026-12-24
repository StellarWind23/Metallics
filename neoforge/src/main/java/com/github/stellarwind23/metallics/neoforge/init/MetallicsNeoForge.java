package com.github.stellarwind23.metallics.neoforge.init;

import com.github.stellarwind23.metallics.content.particle.MetallicsParticleTypes;
import com.github.stellarwind23.metallics.init.client.MetallicsClient;
import com.github.stellarwind23.metallics.content.blockentity.client.MCampfireRenderer;
import com.github.stellarwind23.metallics.content.blockentity.MetallicsBlockEntityTypes;
import com.github.stellarwind23.metallics.content.block.MetallicsBlocks;
import com.github.stellarwind23.metallics.init.Metallics;
import com.github.stellarwind23.metallics.neoforge.event.WeatheringCopperHandler;
import com.github.stellarwind23.metallics.content.block.transparent.MWeatheringTintedBlock;
import com.github.stellarwind23.metallics.content.blockentity.MBrushingBlockEntity;
import com.github.stellarwind23.metallics.content.blockentity.MCampfireBlockEntity;
import net.minecraft.client.particle.FlameParticle;
import net.minecraft.client.particle.LavaParticle;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderers;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.client.event.RegisterParticleProvidersEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.HashSet;
import java.util.function.Supplier;

@Mod(Metallics.MOD_ID)
public final class MetallicsNeoForge {

    public static DeferredRegister<BlockEntityType<?>> BLOCK_ENTITY_TYPES;

    public MetallicsNeoForge(IEventBus modEventBus) {
        BLOCK_ENTITY_TYPES = DeferredRegister.create(
                Registries.BLOCK_ENTITY_TYPE,
                Metallics.MOD_ID
        );

        // Everything that registers has to happen here, while the mod is being constructed: DeferredRegisters hook onto the mod bus
        // now, and the registry events fire long before FMLCommonSetupEvent.
        MetallicsBlocks.InitSetTypes();
        BlockSetType.register(MetallicsBlocks.GOLD_SET.get());
        BlockSetType.register(MetallicsBlocks.NETHERITE_SET.get());

        MetallicsParticleTypes.init();
        Metallics.init();

        MetallicsBlockEntityTypes.CAMPFIRE = registerBlockEntity("campfire",
                MCampfireBlockEntity::new,
                MetallicsBlocks.VERIDIAN_CAMPFIRE,
                MetallicsBlocks.FERROUS_CAMPFIRE,
                MetallicsBlocks.AZURE_CAMPFIRE,
                MetallicsBlocks.INFERNAL_CAMPFIRE,
                MetallicsBlocks.PALE_CAMPFIRE
        );

        MetallicsBlockEntityTypes.BRUSHABLE_BLOCK = registerBlockEntity(
                "brushable_block",
                MBrushingBlockEntity::new,
                MetallicsBlocks.BRUSHING_COPPER_BLOCK,
                MetallicsBlocks.BRUSHING_IRON_BLOCK,
                MetallicsBlocks.BRUSHING_BLUE_IRON_BLOCK,
                MetallicsBlocks.BRUSHING_GOLD_BLOCK,
                MetallicsBlocks.BRUSHING_NETHERITE_BLOCK,
                MetallicsBlocks.BRUSHING_COPPER_SLAB,
                MetallicsBlocks.BRUSHING_IRON_SLAB,
                MetallicsBlocks.BRUSHING_BLUE_IRON_SLAB,
                MetallicsBlocks.BRUSHING_GOLD_SLAB,
                MetallicsBlocks.BRUSHING_NETHERITE_SLAB
        );

        BLOCK_ENTITY_TYPES.register(modEventBus);

        modEventBus.addListener(this::commonSetup);
        modEventBus.addListener(this::clientSetup);
        modEventBus.addListener(this::registerParticleProviders);
    }

    // Accept Suppliers instead of Block instances so .get() is deferred
    @SafeVarargs
    public static <E extends BlockEntity> Supplier<BlockEntityType<E>> registerBlockEntity(String name, BlockEntityType.BlockEntitySupplier<E> supplier, Supplier<? extends Block>... blocks) {
        return BLOCK_ENTITY_TYPES.register(name, () -> {
            // .get() is called here, inside the supplier, which runs after registration
            HashSet<Block> blocksIn = new HashSet<>();
            for (Supplier<? extends Block> b : blocks) blocksIn.add(b.get());
            return new BlockEntityType<>(supplier, blocksIn, null);
        });
    }

    private void commonSetup(FMLCommonSetupEvent event) {
        event.enqueueWork(() -> {
            MetallicsBlocks.postInit();
            MetallicsBlocks.oxidizationInit();
            WeatheringCopperHandler.init();

            //TODO: REMOVE DEBUG LINES!!!!!!!!!!!!!!!!!!!!!!
            var block = (MWeatheringTintedBlock) MetallicsBlocks.COPPER_TINTED_GLASS_BLOCKS.unaffected();
            var state = block.defaultBlockState();
            Metallics.LOGGER.info("cached={} live={}", state.isRandomlyTicking(), block.isRandomlyTicking(state));
        });
        NeoForge.EVENT_BUS.register(WeatheringCopperHandler.class);
    }


    private void clientSetup(FMLClientSetupEvent event) {
        MetallicsClient.init();
        BlockEntityRenderers.register(MetallicsBlockEntityTypes.CAMPFIRE.get(), MCampfireRenderer::new);
    }

    private void registerParticleProviders(RegisterParticleProvidersEvent event) {
        event.registerSpriteSet(MetallicsParticleTypes.VERIDIAN_FLAME.get(), FlameParticle.Provider::new);
        event.registerSpriteSet(MetallicsParticleTypes.VERIDIAN_EMBER.get(), LavaParticle.Provider::new);
        event.registerSpriteSet(MetallicsParticleTypes.FERROUS_FLAME.get(), FlameParticle.Provider::new);
        event.registerSpriteSet(MetallicsParticleTypes.FERROUS_EMBER.get(), LavaParticle.Provider::new);
        event.registerSpriteSet(MetallicsParticleTypes.PALE_FLAME.get(), FlameParticle.Provider::new);
        event.registerSpriteSet(MetallicsParticleTypes.PALE_EMBER.get(), LavaParticle.Provider::new);
        event.registerSpriteSet(MetallicsParticleTypes.AZURE_FLAME.get(), FlameParticle.Provider::new);
        event.registerSpriteSet(MetallicsParticleTypes.AZURE_EMBER.get(), LavaParticle.Provider::new);
        event.registerSpriteSet(MetallicsParticleTypes.INFERNAL_FLAME.get(), FlameParticle.Provider::new);
        event.registerSpriteSet(MetallicsParticleTypes.INFERNAL_EMBER.get(), LavaParticle.Provider::new);
    }
}