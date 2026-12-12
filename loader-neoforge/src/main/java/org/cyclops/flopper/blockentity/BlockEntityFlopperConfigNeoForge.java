package org.cyclops.flopper.blockentity;

import com.google.common.collect.Sets;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;
import org.cyclops.cyclopscore.init.ModBaseNeoForge;
import org.cyclops.flopper.FlopperNeoForge;
import org.cyclops.flopper.RegistryEntries;
import org.cyclops.flopper.block.BlockFlopperConfig;
import org.cyclops.flopper.client.render.blockentity.RenderBlockEntityFlopperNeoForge;

/**
 * @author rubensworks
 */
public class BlockEntityFlopperConfigNeoForge extends BlockEntityFlopperConfig<BlockEntityFlopperNeoForge, ModBaseNeoForge<?>> {
    public BlockEntityFlopperConfigNeoForge() {
        super(
                FlopperNeoForge._instance,
                (eConfig) -> new BlockEntityType<>(BlockEntityFlopperNeoForge::new,
                        Sets.newHashSet(RegistryEntries.BLOCK_FLOPPER.value()))
        );
        FlopperNeoForge._instance.getModEventBus().addListener(this::registerCapabilities);
    }

    public void registerCapabilities(RegisterCapabilitiesEvent event) {
        event.registerBlockEntity(
                Capabilities.Fluid.BLOCK,
                getInstance(),
                (blockEntity, context) -> blockEntity.getTank()
        );
    }

    @Override
    public void onRegistryRegistered() {
        super.onRegistryRegistered();
        if (getMod().getModHelpers().getMinecraftHelpers().isClientSide() && BlockFlopperConfig.renderFluid) {
            getMod().getProxy().registerRenderer(getInstance(), RenderBlockEntityFlopperNeoForge::new);
        }
    }
}
