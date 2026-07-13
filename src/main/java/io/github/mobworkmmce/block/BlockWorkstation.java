package io.github.mobworkmmce.block;

import hellfirepvp.modularmachinery.common.block.BlockMachineComponent;
import io.github.mobworkmmce.tile.TileWorkstation;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;

public final class BlockWorkstation extends BlockMachineComponent {
    public BlockWorkstation() {
        super(Material.IRON);
        setHardness(3.5F);
        setResistance(8.0F);
        setSoundType(SoundType.METAL);
        setCreativeTab(net.minecraft.creativetab.CreativeTabs.REDSTONE);
    }

    @Override public TileEntity createTileEntity(World world, IBlockState state) { return new TileWorkstation(); }
    @Override public TileEntity createNewTileEntity(World world, int meta) { return new TileWorkstation(); }
}
