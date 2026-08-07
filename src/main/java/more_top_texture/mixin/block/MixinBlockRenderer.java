package more_top_texture.mixin.block;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.block.Block;
import net.minecraft.client.render.block.BlockRenderManager;
import net.minecraft.world.BlockView;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(BlockRenderManager.class)
public class MixinBlockRenderer {

    @WrapOperation(method={
            "renderSmooth",
            "renderFlat"
    }, at = @At(value = "INVOKE", target = "Lnet/minecraft/block/Block;getTextureId(Lnet/minecraft/world/BlockView;IIII)I"))
    public int moreTexture_changeTexture(Block block, BlockView view, int x, int y, int z, int side, Operation<Integer> original) {
        if(block.ctm_isEnabled()) {
            int ctmTexture = block.ctm_getLogic().getTexture(view, x, y, z, side);
            if(ctmTexture != -1) return ctmTexture;
        }
        return original.call(block, view, x, y, z, side);
    }
}
