package more_top_texture.logic;

import net.minecraft.world.BlockView;

public abstract class ConnectedTextureBase {
    int id;

    public ConnectedTextureBase(int id) {
       this.id = id;
    }

    public abstract boolean isEnabled();

    protected abstract boolean isShouldBeConnected(BlockView iblockaccess, int x, int y, int z, int i);

    protected abstract int getTexture(BlockView view, int x, int y, int z, int side);
}
