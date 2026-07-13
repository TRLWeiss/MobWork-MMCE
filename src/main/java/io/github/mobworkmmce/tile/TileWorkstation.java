package io.github.mobworkmmce.tile;

import hellfirepvp.modularmachinery.common.crafting.ComponentType;
import hellfirepvp.modularmachinery.common.machine.IOType;
import hellfirepvp.modularmachinery.common.machine.MachineComponent;
import hellfirepvp.modularmachinery.common.tiles.base.MachineComponentTile;
import hellfirepvp.modularmachinery.common.tiles.base.TileColorableMachineComponent;
import io.github.mobworkmmce.registry.ModContent;

public final class TileWorkstation extends TileColorableMachineComponent implements MachineComponentTile {
    private final WorkstationProvider provider = new WorkstationProvider();

    @Override public MachineComponent<?> provideComponent() { return provider; }

    public final class WorkstationProvider extends MachineComponent<TileWorkstation> {
        private WorkstationProvider() { super(IOType.INPUT); }
        @Override public ComponentType getComponentType() { return ModContent.WORKSTATION_COMPONENT; }
        @Override public TileWorkstation getContainerProvider() { return TileWorkstation.this; }
        @Override public boolean isAsyncSupported() { return false; }
    }
}
