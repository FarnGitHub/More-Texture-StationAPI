package more_top_texture.logic;

import more_top_texture.MoreTexture;
import more_top_texture.config.Config;
import net.minecraft.block.Block;
import net.minecraft.world.BlockView;

public class LogTopLogic extends BaseLogic{
    public LogTopLogic(Block block) {
        super(block);
    }

    @Override
    public int getTexture(BlockView view, int x, int y, int z, int side) {
        return getTexture(side, view.getBlockMeta(x, y, z));
    }

    @Override
    public boolean isEnabled() {
        return !gcapi || Config.instance.woodEnabled;
    }

    @Override
    public int getTexture(int side, int meta) {
        if(side <= 1) {
            switch (meta) {
                case 1: return MoreTexture.spruceTexture;
                case 2: return MoreTexture.birchTexture;
            }
        }
        return -1;
    }
}
