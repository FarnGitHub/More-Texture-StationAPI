package more_top_texture.logic.ctm;

import more_top_texture.atlas.CTMAtlas;
import more_top_texture.config.Config;
import more_top_texture.logic.BaseLogic;
import net.minecraft.block.Block;
import net.minecraft.world.BlockView;

public class ChestLogic extends BaseLogic {
    public ChestLogic() {
        super(Block.CHEST);
    }

    @Override
    public int getTexture(BlockView view, int x, int y, int z, int side) {
        if(side <= 1) {
            if(canConnect(view, x - 1, y, z))
                return CTMAtlas.INSTANCE.getTexture(61);
            else if(canConnect(view, x + 1, y, z))
                return CTMAtlas.INSTANCE.getTexture(60);
            else if(canConnect(view, x, y, z + 1))
                return CTMAtlas.INSTANCE.getTexture(62);
            else if(canConnect(view, x, y, z - 1))
                return CTMAtlas.INSTANCE.getTexture(63);
        }
        return -1;
    }

    @Override
    public boolean isEnabled() {
        return Config.CHEST.enabled;
    }
}
