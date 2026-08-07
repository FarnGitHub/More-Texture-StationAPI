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
        if(side <= 1) {
            switch (view.getBlockMeta(x, y, z)) {
                case 1: return MoreTexture.spruceTexture;
                case 2: return MoreTexture.birchTexture;
            }
        }
        return -1;
    }

    @Override
    public boolean isEnabled() {
        return !gcapi || Config.instance.woodEnabled;
    }
}
