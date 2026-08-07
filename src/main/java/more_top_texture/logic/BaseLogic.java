package more_top_texture.logic;

import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.block.Block;
import net.minecraft.world.BlockView;

public abstract class BaseLogic {
    Block block;

    public BaseLogic(Block block) {
        this.block = block;
    }

    public boolean canConnect(BlockView view, int x, int y, int z) {
        return view.getBlockId(x, y, z) == block.id;
    }

    public abstract int getTexture(BlockView view, int x, int y, int z, int side);

    public abstract boolean isEnabled();

    public int getTexture(int side, int meta) {
        return -1;
    }

    public static final boolean gcapi;

    static {
        gcapi = FabricLoader.getInstance().isModLoaded("gcapi3");
    }
}
