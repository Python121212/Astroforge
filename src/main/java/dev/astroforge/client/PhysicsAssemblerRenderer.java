package dev.astroforge.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import dev.astroforge.Astroforge;
import dev.astroforge.block.PhysicsAssemblerBlock;
import dev.astroforge.block.PhysicsAssemblerBlockEntity;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

public class PhysicsAssemblerRenderer implements BlockEntityRenderer<PhysicsAssemblerBlockEntity> {
    public static final ResourceLocation LEVER_MODEL_ID =
            ResourceLocation.fromNamespaceAndPath(Astroforge.MODID, "block/physics_assembler_lever");
    public static final ModelResourceLocation LEVER_MODEL = ModelResourceLocation.standalone(LEVER_MODEL_ID);

    private float leverAngle = 0.0F;

    public PhysicsAssemblerRenderer(BlockEntityRendererProvider.Context context) {
    }

    @Override
    public void render(PhysicsAssemblerBlockEntity blockEntity, float partialTick, PoseStack pose,
                       MultiBufferSource buffer, int packedLight, int packedOverlay) {
        boolean powered = blockEntity.getBlockState().getValue(PhysicsAssemblerBlock.POWERED);
        float target = powered ? 1.0F : 0.0F;
        leverAngle += (target - leverAngle) * 0.25F;
        if (Mth.abs(target - leverAngle) < 0.001F) {
            leverAngle = target;
        }

        BakedModel model = Minecraft.getInstance().getModelManager().getModel(LEVER_MODEL);
        pose.pushPose();
        pose.rotateAround(Axis.XP.rotationDegrees(leverAngle * 55.0F), 0.5F, 0.375F, 0.5F);
        Minecraft.getInstance().getBlockRenderer().getModelRenderer().renderModel(
                pose.last(), buffer.getBuffer(RenderType.solid()),
                blockEntity.getBlockState(), model, 1.0F, 1.0F, 1.0F, packedLight, packedOverlay);
        pose.popPose();
    }
}
