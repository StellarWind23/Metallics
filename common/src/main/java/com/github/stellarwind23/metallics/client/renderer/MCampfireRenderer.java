package com.github.stellarwind23.metallics.client.renderer;

import com.github.stellarwind23.metallics.object.blockentity.MCampfireBlockEntity;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.entity.ItemRenderer;
import net.minecraft.core.Direction;
import net.minecraft.core.NonNullList;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.CampfireBlock;
import org.jetbrains.annotations.NotNull;

/**
 * Based on {@link net.minecraft.client.renderer.blockentity.CampfireRenderer}
 */
public class MCampfireRenderer implements BlockEntityRenderer<MCampfireBlockEntity> {
    private static final float SIZE = 0.375F;
    private final ItemRenderer itemRenderer;

    public MCampfireRenderer(BlockEntityRendererProvider.Context context) {
        this.itemRenderer = context.getItemRenderer();
    }

    public @NotNull MCampfireRenderState createRenderState() {
        return new MCampfireRenderState();
    }

//    @Override
//    public void extractRenderState(MCampfireBlockEntity campfireBlockEntity, MCampfireRenderState campfireRenderState, float f, Vec3 vec3, @Nullable ModelFeatureRenderer.CrumblingOverlay crumblingOverlay) {
//        BlockEntityRenderer.super.extractRenderState(campfireBlockEntity, campfireRenderState, f, vec3, crumblingOverlay);
//        campfireRenderState.facing = campfireBlockEntity.getBlockState().getValue(MCampfireBlock.FACING);
//        int i = (int)campfireBlockEntity.getBlockPos().asLong();
//        campfireRenderState.items = new ArrayList<>(4);
//
//        for(int j = 0; j < campfireBlockEntity.getItems().size(); ++j) {
//            ItemStackRenderState itemStackRenderState = new ItemStackRenderState();
//            this.itemModelResolver.updateForTopItem(itemStackRenderState, campfireBlockEntity.getItems().get(j), ItemDisplayContext.FIXED, campfireBlockEntity.getLevel(), null, i + j);
//            campfireRenderState.items.add(itemStackRenderState);
//        }
//
//    }

//    @Override
//    public void render(MCampfireBlockEntity blockEntity, float f, PoseStack poseStack, MultiBufferSource multiBufferSource, int i, int j);
//        Direction direction = campfireRenderState.facing;
//        List<ItemStackRenderState> list = campfireRenderState.items;
//
//        for(int i = 0; i < list.size(); ++i) {
//            ItemStackRenderState itemStackRenderState = list.get(i);
//            if (!itemStackRenderState.isEmpty()) {
//                poseStack.pushPose();
//                poseStack.translate(0.5F, 0.44921875F, 0.5F);
//                Direction direction2 = Direction.from2DDataValue((i + direction.get2DDataValue()) % 4);
//                float f = -direction2.toYRot();
//                poseStack.mulPose(Axis.YP.rotationDegrees(f));
//                poseStack.mulPose(Axis.XP.rotationDegrees(90.0F));
//                poseStack.translate(-0.3125F, -0.3125F, 0.0F);
//                poseStack.scale(0.375F, 0.375F, 0.375F);
//                itemStackRenderState.submit(poseStack, submitNodeCollector, campfireRenderState.lightCoords, OverlayTexture.NO_OVERLAY, 0);
//                poseStack.popPose();
//            }
//        }
//    }

    public void render(MCampfireBlockEntity campfireBlockEntity, float f, PoseStack poseStack, MultiBufferSource multiBufferSource, int i, int j) {
        Direction direction = campfireBlockEntity.getBlockState().getValue(CampfireBlock.FACING);
        NonNullList<ItemStack> nonNullList = campfireBlockEntity.getItems();
        int k = (int) campfireBlockEntity.getBlockPos().asLong();

        for (int l = 0; l < nonNullList.size(); ++l) {
            ItemStack itemStack = nonNullList.get(l);
            if (itemStack != ItemStack.EMPTY) {
                poseStack.pushPose();
                poseStack.translate(0.5F, 0.44921875F, 0.5F);
                Direction direction2 = Direction.from2DDataValue((l + direction.get2DDataValue()) % 4);
                float g = -direction2.toYRot();
                poseStack.mulPose(Axis.YP.rotationDegrees(g));
                poseStack.mulPose(Axis.XP.rotationDegrees(90.0F));
                poseStack.translate(-0.3125F, -0.3125F, 0.0F);
                poseStack.scale(0.375F, 0.375F, 0.375F);
                this.itemRenderer.renderStatic(itemStack, ItemDisplayContext.FIXED, i, j, poseStack, multiBufferSource, campfireBlockEntity.getLevel(), k + l);
                poseStack.popPose();
            }
        }
    }
}
