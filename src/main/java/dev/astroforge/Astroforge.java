package dev.astroforge;

import com.mojang.logging.LogUtils;
import dev.astroforge.block.PhysicsAssemblerBlock;
import dev.astroforge.block.PhysicsAssemblerBlockEntity;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.slf4j.Logger;

/**
 * Physics assembler mod powered by Sable (1.21.1 / NeoForge).
 * Does not depend on or reference Create / Create Aeronautics.
 */
@Mod(Astroforge.MODID)
public class Astroforge {
    public static final String MODID = "astroforge";
    public static final Logger LOGGER = LogUtils.getLogger();

    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(MODID);
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(MODID);
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES =
            DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, MODID);
    public static final DeferredRegister<CreativeModeTab> CREATIVE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MODID);

    public static final DeferredBlock<PhysicsAssemblerBlock> PHYSICS_ASSEMBLER =
            BLOCKS.register("physics_assembler", () -> new PhysicsAssemblerBlock(BlockBehaviour.Properties.of()));
    public static final DeferredItem<BlockItem> PHYSICS_ASSEMBLER_ITEM =
            ITEMS.registerSimpleBlockItem("physics_assembler", PHYSICS_ASSEMBLER);
    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PhysicsAssemblerBlockEntity>> PHYSICS_ASSEMBLER_BE =
            BLOCK_ENTITIES.register("physics_assembler", () ->
                    BlockEntityType.Builder.of(PhysicsAssemblerBlockEntity::new, PHYSICS_ASSEMBLER.get()).build(null));

    public Astroforge(IEventBus modEventBus) {
        BLOCKS.register(modEventBus);
        ITEMS.register(modEventBus);
        BLOCK_ENTITIES.register(modEventBus);
        CREATIVE_TABS.register(modEventBus);

        // Dedicated creative tab, placed after the vanilla tabs.
        CREATIVE_TABS.register("main", () -> CreativeModeTab.builder()
                .title(Component.translatable("itemGroup.astroforge"))
                .icon(() -> PHYSICS_ASSEMBLER_ITEM.get().getDefaultInstance())
                .displayItems((parameters, output) -> output.accept(PHYSICS_ASSEMBLER_ITEM.get()))
                .build());
    }
}
