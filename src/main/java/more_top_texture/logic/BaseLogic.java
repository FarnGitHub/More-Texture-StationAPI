package more_top_texture.logic;

import net.minecraft.block.Block;
import net.minecraft.world.BlockView;

public abstract class BaseLogic {
    protected Block block;

    public BaseLogic(Block block) {
        this.block = block;
    }

    public abstract boolean isEnabled();

    public boolean canConnect(BlockView view, int x, int y, int z) {
        return view.getBlockId(x, y, z) == block.id;
    }

    public int getTexture(BlockView view, int x, int y, int z, int side) {
        return getTexture(side, view.getBlockMeta(x, y, z));
    }

    public int getTexture(int side, int meta) {
        return -1;
    }
}
