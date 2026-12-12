package com.github.stellarwind23.metallics.fabric.datagen.provider;

import com.github.stellarwind23.metallics.init.Metallics;
import com.github.stellarwind23.metallics.util.MBlock;
import com.github.stellarwind23.metallics.util.MItem;
import com.mojang.math.Quadrant;
import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.MultiVariant;
import net.minecraft.client.data.models.blockstates.MultiVariantGenerator;
import net.minecraft.client.data.models.blockstates.PropertyDispatch;
import net.minecraft.client.data.models.model.*;
import net.minecraft.client.renderer.block.model.VariantMutator;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import oshi.util.tuples.Pair;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import static net.minecraft.client.data.models.BlockModelGenerators.plainVariant;

public class MModelProvider extends FabricModelProvider {

    public static final VariantMutator NOP = variant -> variant;
    public static final VariantMutator X_ROT_90 = VariantMutator.X_ROT.withValue(Quadrant.R90);
    public static final VariantMutator X_ROT_180 = VariantMutator.X_ROT.withValue(Quadrant.R180);
    public static final VariantMutator X_ROT_270 = VariantMutator.X_ROT.withValue(Quadrant.R270);
    public static final VariantMutator Y_ROT_90 = VariantMutator.Y_ROT.withValue(Quadrant.R90);
    public static final VariantMutator Y_ROT_180 = VariantMutator.Y_ROT.withValue(Quadrant.R180);
    public static final VariantMutator Y_ROT_270 = VariantMutator.Y_ROT.withValue(Quadrant.R270);

    // facing=north is the model's default orientation
    private static final PropertyDispatch<VariantMutator> ROTATION_FACING = PropertyDispatch.modify(BlockStateProperties.HORIZONTAL_FACING)
            .select(Direction.NORTH, NOP)
            .select(Direction.EAST, Y_ROT_90)
            .select(Direction.SOUTH, Y_ROT_180)
            .select(Direction.WEST, Y_ROT_270);

    private static final PropertyDispatch<VariantMutator> ROTATION_TORCH = PropertyDispatch.modify(BlockStateProperties.HORIZONTAL_FACING)
            .select(Direction.EAST, NOP)
            .select(Direction.SOUTH, Y_ROT_90)
            .select(Direction.WEST, Y_ROT_180)
            .select(Direction.NORTH, Y_ROT_270);

    // Same as ModelTemplates.CUBE but suffixed, so it doesn't overwrite the slab's bottom model (both would be block/<slab>)
    private static final ModelTemplate SLAB_DOUBLE = new ModelTemplate(
            Optional.of(ResourceLocation.withDefaultNamespace("block/cube")),
            Optional.of("_double"),
            TextureSlot.PARTICLE, TextureSlot.DOWN, TextureSlot.UP,
            TextureSlot.NORTH, TextureSlot.SOUTH, TextureSlot.EAST, TextureSlot.WEST
    );

    private static final ModelTemplate LADDER = new ModelTemplate(
            Optional.of(ResourceLocation.fromNamespaceAndPath(Metallics.MOD_ID, "block/template_ladder")),
            Optional.empty(),
            TextureSlot.TEXTURE
    );

    private static final ModelTemplate THICK_CHAIN = new ModelTemplate(
            Optional.of(ResourceLocation.fromNamespaceAndPath(Metallics.MOD_ID, "block/thick_chain")),
            Optional.empty(),
            TextureSlot.TEXTURE
    );

    public MModelProvider(FabricDataOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockModelGenerators blockStateModelGenerator) {
        // registry path -> block, so waxed variants can find the un-waxed block whose models they reuse
        Map<String, Block> blocksByPath = new HashMap<>();
        for(Pair<ResourceLocation, Block> registered : MBlock.REGISTERED_MOD_BLOCKS.values()) {
            blocksByPath.put(registered.getA().getPath(), registered.getB());
        }

        for(MBlock<?> mBlock : MBlock.MOD_BLOCKS) {
            if(MBlock.REGISTERED_MOD_BLOCKS.get(mBlock) == null) continue;
            switch (mBlock.modelType()) {
                case "slab" -> {
                    Pair<ResourceLocation, Block> slabBlock = MBlock.REGISTERED_MOD_BLOCKS.get(mBlock);

                    MTextures.Slab slabTextures = MTextures.slab(slabBlock.getA().getPath());
                    TextureMapping textures = new TextureMapping()
                            .put(TextureSlot.BOTTOM,        slabTextures.topBottom())
                            .put(TextureSlot.TOP,           slabTextures.topBottom())
                            .put(TextureSlot.SIDE,          slabTextures.side())
                            .put(TextureSlot.UP,            slabTextures.topBottom())
                            .put(TextureSlot.DOWN,          slabTextures.topBottom())
                            .put(TextureSlot.PARTICLE,      slabTextures.side());

                    MultiVariant slabBottom =   plainVariant(ModelTemplates.SLAB_BOTTOM.create(slabBlock.getB(), textures, blockStateModelGenerator.modelOutput));
                    MultiVariant slabTop =      plainVariant(ModelTemplates.SLAB_TOP.create(slabBlock.getB(), textures, blockStateModelGenerator.modelOutput));
                    MultiVariant slabDouble =   plainVariant(SLAB_DOUBLE.create(slabBlock.getB(), textures, blockStateModelGenerator.modelOutput));

                    blockStateModelGenerator.blockStateOutput.accept(
                            BlockModelGenerators.createSlab(slabBlock.getB(), slabBottom, slabTop, slabDouble)
                    );
                }
                case "stairs" -> {
                    Pair<ResourceLocation, Block> stairsBlock = MBlock.REGISTERED_MOD_BLOCKS.get(mBlock);

                    ResourceLocation stairsTexture = MTextures.stairs(stairsBlock.getA().getPath());
                    TextureMapping textures = new TextureMapping()
                            .put(TextureSlot.BOTTOM,    stairsTexture)
                            .put(TextureSlot.TOP,       stairsTexture)
                            .put(TextureSlot.SIDE,      stairsTexture);

                    ResourceLocation straightModel = ModelTemplates.STAIRS_STRAIGHT.create(stairsBlock.getB(), textures, blockStateModelGenerator.modelOutput);
                    MultiVariant stairs      = plainVariant(straightModel);
                    MultiVariant innerStairs = plainVariant(ModelTemplates.STAIRS_INNER.create(stairsBlock.getB(), textures, blockStateModelGenerator.modelOutput));
                    MultiVariant outerStairs = plainVariant(ModelTemplates.STAIRS_OUTER.create(stairsBlock.getB(), textures, blockStateModelGenerator.modelOutput));

                    blockStateModelGenerator.blockStateOutput.accept(
                            BlockModelGenerators.createStairs(stairsBlock.getB(), innerStairs, stairs, outerStairs)
                    );
                    blockStateModelGenerator.registerSimpleItemModel(stairsBlock.getB(), straightModel);
                }
                case "ladder" -> {
                    Pair<ResourceLocation, Block> ladderBlock = MBlock.REGISTERED_MOD_BLOCKS.get(mBlock);

                    ResourceLocation ladderTexture = MTextures.ladder(ladderBlock.getA().getPath());
                    TextureMapping textures = new TextureMapping().put(TextureSlot.TEXTURE, ladderTexture);

                    // block model (block/<ladder>), the blockstate below points at it
                    LADDER.create(ladderBlock.getB(), textures, blockStateModelGenerator.modelOutput);
                    blockStateModelGenerator.createNonTemplateHorizontalBlock(ladderBlock.getB());

                    // flat inventory icon (item/<ladder>) using the block texture
                    ResourceLocation itemModel = ladderBlock.getA().withPrefix("item/");
                    ModelTemplates.FLAT_ITEM.create(itemModel, TextureMapping.layer0(ladderTexture), blockStateModelGenerator.modelOutput);
                    blockStateModelGenerator.registerSimpleItemModel(ladderBlock.getB(), itemModel);
                }
                case "trapdoor" -> {
                    blockStateModelGenerator.createTrapdoor(MBlock.REGISTERED_MOD_BLOCKS.get(mBlock).getB());
                }
                case "door" -> {
                    blockStateModelGenerator.createDoor(MBlock.REGISTERED_MOD_BLOCKS.get(mBlock).getB());
                }
                case "button"-> {
                    Pair<ResourceLocation, Block> buttonBlock = MBlock.REGISTERED_MOD_BLOCKS.get(mBlock);

                    TextureMapping textures = new TextureMapping()
                            .put(TextureSlot.TEXTURE,   MTextures.button(buttonBlock.getA().getPath()));

                    MultiVariant button         = plainVariant(ModelTemplates.BUTTON.create(buttonBlock.getB(), textures, blockStateModelGenerator.modelOutput));
                    MultiVariant buttonPressed  = plainVariant(ModelTemplates.BUTTON_PRESSED.create(buttonBlock.getB(), textures, blockStateModelGenerator.modelOutput));

                    blockStateModelGenerator.blockStateOutput.accept(
                            BlockModelGenerators.createButton(buttonBlock.getB(), button, buttonPressed)
                    );
                    blockStateModelGenerator.registerSimpleItemModel(buttonBlock.getB(), ModelTemplates.BUTTON_INVENTORY.create(buttonBlock.getB(), textures, blockStateModelGenerator.modelOutput));
                }
                case "campfire" -> {
                    blockStateModelGenerator.createCampfires(MBlock.REGISTERED_MOD_BLOCKS.get(mBlock).getB());
                }
                case "bars" -> {
                    blockStateModelGenerator.createBarsAndItem(MBlock.REGISTERED_MOD_BLOCKS.get(mBlock).getB());
                }
                case "vanilla_chain" -> {
                    Pair<ResourceLocation, Block> chainBlock = MBlock.REGISTERED_MOD_BLOCKS.get(mBlock);

                    TextureMapping textures = new TextureMapping().put(TextureSlot.TEXTURE,   chainBlock.getA().withPrefix("block/"));

                    MultiVariant chain = plainVariant(ModelTemplates.CHAIN.create(chainBlock.getB(), textures, blockStateModelGenerator.modelOutput));

                    blockStateModelGenerator.createAxisAlignedPillarBlockCustomModel(chainBlock.getB(), chain);
                }
                case "thick_chain" -> {
                    //blockStateModelGenerator.createAxisAlignedPillarBlockCustomModel();
                }
                case "pane" -> {
                    //blockStateModelGenerator.createGlassBlocks();
                }
                case "torch" -> {
                    Pair<ResourceLocation, Block> torchBlock = MBlock.REGISTERED_MOD_BLOCKS.get(mBlock);

                    TextureMapping textures = TextureMapping.torch(torchBlock.getB());

                    blockStateModelGenerator.blockStateOutput.accept(
                            MultiVariantGenerator.dispatch(
                                    torchBlock.getB(),
                                    plainVariant(ModelTemplates.TORCH.create(
                                            torchBlock.getB(),
                                            textures, blockStateModelGenerator.modelOutput
                                    ))
                            )
                    );
                }
                case "wall_torch" -> {
                    Pair<ResourceLocation, Block> torchBlock = MBlock.REGISTERED_MOD_BLOCKS.get(mBlock);

                    TextureMapping textures = TextureMapping.torch(torchBlock.getB());
                    blockStateModelGenerator.blockStateOutput.accept(
                            MultiVariantGenerator.dispatch(
                                    torchBlock.getB(),
                                    plainVariant(ModelTemplates.WALL_TORCH.create(
                                            torchBlock.getB(),
                                            textures, blockStateModelGenerator.modelOutput)
                                    )
                            ).with(ROTATION_TORCH)
                    );
                }
                case "pressure_plate" -> {
                    Pair<ResourceLocation, Block> pressurePlateBlock = MBlock.REGISTERED_MOD_BLOCKS.get(mBlock);

                    TextureMapping textures = new TextureMapping().put(TextureSlot.TEXTURE, MTextures.pressurePlate(pressurePlateBlock.getA().getPath()));

                    MultiVariant pressurePlate           = BlockModelGenerators.plainVariant(ModelTemplates.PRESSURE_PLATE_UP.create(pressurePlateBlock.getB(), textures, blockStateModelGenerator.modelOutput));
                    MultiVariant pressurePlatePressed    = BlockModelGenerators.plainVariant(ModelTemplates.PRESSURE_PLATE_DOWN.create(pressurePlateBlock.getB(), textures, blockStateModelGenerator.modelOutput));

                    blockStateModelGenerator.blockStateOutput.accept(
                            BlockModelGenerators.createPressurePlate(pressurePlateBlock.getB(), pressurePlate, pressurePlatePressed)
                    );
                }
                case "jack_o_lantern" -> {
                    Pair<ResourceLocation, Block> jackBlock = MBlock.REGISTERED_MOD_BLOCKS.get(mBlock);

                    TextureMapping textures = new TextureMapping()
                            .put(TextureSlot.FRONT, jackBlock.getA().withPrefix("block/"))
                            .put(TextureSlot.SIDE,  ResourceLocation.withDefaultNamespace("block/pumpkin_side"))
                            .put(TextureSlot.TOP,   ResourceLocation.withDefaultNamespace("block/pumpkin_top"));

                    ResourceLocation model = ModelTemplates.CUBE_ORIENTABLE.create(jackBlock.getB(), textures, blockStateModelGenerator.modelOutput);

                    blockStateModelGenerator.blockStateOutput.accept(
                            MultiVariantGenerator.dispatch(jackBlock.getB(), plainVariant(model)).with(ROTATION_FACING)
                    );
                    blockStateModelGenerator.registerSimpleItemModel(jackBlock.getB(), model);
                }
                case "mesh_fence" -> {
                    Pair<ResourceLocation, Block> fenceBlock = MBlock.REGISTERED_MOD_BLOCKS.get(mBlock);
                    MeshFenceModels.generate(blockStateModelGenerator, fenceBlock.getA(), fenceBlock.getB(), blocksByPath);
                }
                case "cube" -> blockStateModelGenerator.createTrivialBlock(MBlock.REGISTERED_MOD_BLOCKS.get(mBlock).getB(), TexturedModel.CUBE);
            }
        }
    }

    @Override
    public void generateItemModels(ItemModelGenerators itemModelGenerator) {
        for(MItem<?> mItem : MItem.MOD_ITEMS) {
            if(MItem.REGISTERED_MOD_ITEMS.get(mItem) == null) continue;
            switch (mItem.modelType()) {
                case "flat_handheld" -> itemModelGenerator.generateFlatItem(MItem.REGISTERED_MOD_ITEMS.get(mItem), ModelTemplates.FLAT_HANDHELD_ITEM);
                case "flat" -> itemModelGenerator.generateFlatItem(MItem.REGISTERED_MOD_ITEMS.get(mItem), ModelTemplates.FLAT_ITEM);
            }
        }
    }
}