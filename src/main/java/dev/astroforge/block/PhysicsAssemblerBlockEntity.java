package dev.astroforge.block;

import dev.astroforge.Astroforge;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public class PhysicsAssemblerBlockEntity extends BlockEntity {
    public PhysicsAssemblerBlockEntity(BlockPos pos, BlockState state) {
        super(Astroforge.PHYSICS_ASSEMBLER_BE.get(), pos, state);
    }
}
