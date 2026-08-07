package more_top_texture.logic.ctm;

import more_top_texture.atlas.CTMAtlas;
import more_top_texture.config.Config;
import more_top_texture.logic.BaseLogic;
import net.minecraft.block.Block;
import net.minecraft.world.BlockView;

public class ChestLogic extends BaseLogic {
    public ChestLogic(Block block) {
        super(block);
    }

    @Override
    public int getTexture(BlockView view, int x, int y, int z, int side) {
        if(side <= 1) {
            boolean[] shouldConnected = new boolean[]{canConnect(view, x - 1, y, z), canConnect(view, x + 1, y, z), canConnect(view, x, y, z + 1), canConnect(view, x, y, z - 1)};
            if(shouldConnected[0]) {
                return CTMAtlas.getTextureIndex(61);
            } else if(shouldConnected[1]) {
                return CTMAtlas.getTextureIndex(60);
            } else if(shouldConnected[2]) {
                return CTMAtlas.getTextureIndex(62);
            } else if(shouldConnected[3]) {
                return CTMAtlas.getTextureIndex(63);
            }
        }
        return -1;
    }

    @Override
    public boolean isEnabled() {
        return !gcapi || Config.instance.chestEnabled;
    }

    @Override
    public int getTexture(int side, int meta) {
        return -1;
    }
}
