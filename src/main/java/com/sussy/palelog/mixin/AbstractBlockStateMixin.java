package com.sussy.palelog.mixin;

import com.sussy.palelog.PaleLogToggle;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.block.BlockRenderType;
import net.minecraft.block.ShapeContext;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.shape.VoxelShapes;
import net.minecraft.world.BlockView;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(AbstractBlock.AbstractBlockState.class)
public abstract class AbstractBlockStateMixin {

    @Shadow
    public abstract Block getBlock();

    // not rendered at all
    @Inject(method = "getRenderType()Lnet/minecraft/block/BlockRenderType;", at = @At("HEAD"), cancellable = true)
    private void palelog$renderType(CallbackInfoReturnable<BlockRenderType> cir) {
        if (PaleLogToggle.shouldHide(this.getBlock())) {
            cir.setReturnValue(BlockRenderType.INVISIBLE);
        }
    }

    // no collision, so you walk through it
    @Inject(method = "getCollisionShape(Lnet/minecraft/world/BlockView;Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/block/ShapeContext;)Lnet/minecraft/util/shape/VoxelShape;", at = @At("HEAD"), cancellable = true)
    private void palelog$collision(BlockView world, BlockPos pos, ShapeContext context, CallbackInfoReturnable<VoxelShape> cir) {
        if (PaleLogToggle.shouldHide(this.getBlock())) {
            cir.setReturnValue(VoxelShapes.empty());
        }
    }

    // no outline, so you can target and interact with what's behind it
    @Inject(method = "getOutlineShape(Lnet/minecraft/world/BlockView;Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/block/ShapeContext;)Lnet/minecraft/util/shape/VoxelShape;", at = @At("HEAD"), cancellable = true)
    private void palelog$outline(BlockView world, BlockPos pos, ShapeContext context, CallbackInfoReturnable<VoxelShape> cir) {
        if (PaleLogToggle.shouldHide(this.getBlock())) {
            cir.setReturnValue(VoxelShapes.empty());
        }
    }

    // raycasts (targeting, bullets-style checks) skip it too
    @Inject(method = "getRaycastShape(Lnet/minecraft/world/BlockView;Lnet/minecraft/util/math/BlockPos;)Lnet/minecraft/util/shape/VoxelShape;", at = @At("HEAD"), cancellable = true)
    private void palelog$raycast(BlockView world, BlockPos pos, CallbackInfoReturnable<VoxelShape> cir) {
        if (PaleLogToggle.shouldHide(this.getBlock())) {
            cir.setReturnValue(VoxelShapes.empty());
        }
    }

    // neighbouring blocks stop culling their faces against it
    @Inject(method = "getCullingShape()Lnet/minecraft/util/shape/VoxelShape;", at = @At("HEAD"), cancellable = true)
    private void palelog$culling(CallbackInfoReturnable<VoxelShape> cir) {
        if (PaleLogToggle.shouldHide(this.getBlock())) {
            cir.setReturnValue(VoxelShapes.empty());
        }
    }
}
