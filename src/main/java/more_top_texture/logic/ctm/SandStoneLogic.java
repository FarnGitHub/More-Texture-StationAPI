package more_top_texture.logic.ctm;

import more_top_texture.atlas.CTMAtlas;
import more_top_texture.config.Config;
import more_top_texture.logic.BaseLogic;
import net.minecraft.block.Block;
import net.minecraft.world.BlockView;

public class SandStoneLogic extends BaseLogic {
    public SandStoneLogic(Block block) {
        super(block);
    }

    @Override
    public int getTexture(BlockView view, int x, int y, int z, int side) {
        if(side <= 1 || !canConnect(view, x, y + 1, z))
            return -1;
        return CTMAtlas.getTextureIndex(66);
    }

    @Override
    public boolean isEnabled() {
        return !gcapi || Config.instance.sandStoneEnabled;
    }

    @Override
    public int getTexture(int side, int meta) {
        return -1;
    }
}
