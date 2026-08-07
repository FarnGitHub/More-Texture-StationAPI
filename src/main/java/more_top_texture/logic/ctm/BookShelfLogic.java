package more_top_texture.logic.ctm;

import more_top_texture.atlas.CTMAtlas;
import more_top_texture.config.Config;
import more_top_texture.logic.BaseLogic;
import net.minecraft.block.Block;
import net.minecraft.world.BlockView;

public class BookShelfLogic extends BaseLogic {
    public BookShelfLogic(Block block) {
        super(block);
    }

    @Override
    public int getTexture(BlockView view, int x, int y, int z, int side) {
        byte texture = 0;
        boolean[] b = new boolean[]{canConnect(view, x - 1, y, z), canConnect(view, x + 1, y, z), canConnect(view, x, y, z + 1), canConnect(view, x, y, z - 1)};
        switch(side) {
            case 2:
                if(!b[0] && !b[1]) {
                    texture = 15;
                } else if(b[0] && !b[1]) {
                    texture = 12;
                } else if(!b[0] && b[1]) {
                    texture = 14;
                } else if(b[0] && b[1]) {
                    texture = 13;
                }
                break;
            case 3:
                if(!b[0] && !b[1]) {
                    texture = 15;
                } else if(b[0] && !b[1]) {
                    texture = 14;
                } else if(!b[0] && b[1]) {
                    texture = 12;
                } else if(b[0] && b[1]) {
                    texture = 13;
                }
                break;
            case 4:
                if(!b[2] && !b[3]) {
                    texture = 15;
                } else if(b[2] && !b[3]) {
                    texture = 12;
                } else if(!b[2] && b[3]) {
                    texture = 14;
                } else if(b[2] && b[3]) {
                    texture = 13;
                }
                break;
            case 5:
                if(!b[2] && !b[3]) {
                    texture = 15;
                } else if(b[2] && !b[3]) {
                    texture = 14;
                } else if(!b[2] && b[3]) {
                    texture = 12;
                } else if(b[2] && b[3]) {
                    texture = 13;
                }
                break;
            default:
                return -1;
        }

        return CTMAtlas.getTextureIndex(texture);
    }

    @Override
    public boolean isEnabled() {
        return !gcapi || Config.instance.bookshelfEnabled;
    }

    @Override
    public int getTexture(int side, int meta) {
        return -1;
    }
}
