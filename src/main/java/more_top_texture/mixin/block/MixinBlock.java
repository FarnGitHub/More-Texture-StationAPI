package more_top_texture.mixin.block;

import more_top_texture.impl.CTMBlockImpl;
import more_top_texture.logic.BaseLogic;
import net.minecraft.block.Block;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(Block.class)
public abstract class MixinBlock implements CTMBlockImpl {

    @Unique
    BaseLogic ctm_logic = null;

    public void ctm_setLogic(BaseLogic logic) {
        ctm_logic = logic;
    }

    public BaseLogic ctm_getLogic() {
        return ctm_logic;
    }
}
