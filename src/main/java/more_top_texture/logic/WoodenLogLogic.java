package more_top_texture.logic;

import more_top_texture.MoreTexture;
import more_top_texture.config.Config;
import net.minecraft.block.Block;

public class WoodenLogLogic extends BaseLogic{
    public WoodenLogLogic() {
        super(Block.LOG);
    }

    @Override
    public boolean isEnabled() {
        return Config.WOODEN_LOG.enabled;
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
