package more_top_texture.mixin.block;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import more_top_texture.logic.ConnectedTextures;
import net.minecraft.block.GlassBlock;
import net.minecraft.block.material.Material;
import net.minecraft.world.BlockView;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GlassBlock.class)
public abstract class MixinGlassBlock extends MixinBlockStub {

    @Unique
    ConnectedTextures.Glass ctmGlass;

    @Inject(method="<init>", at = @At("TAIL"))
    public void initCtm(int j, int material, Material bl, boolean par4, CallbackInfo ci) {
        ctmGlass = new ConnectedTextures.Glass(id);
    }

    public int getWrapTextureId(BlockView view, int x, int y, int z, int side, Operation<Integer> original) {
        if(ctmGlass.isEnabled()) {
            int ctmTextureId = ctmGlass.getTexture(view, x,y,z, side);
            return ctmTextureId <= -1 ? original.call(view, x,y,z, side) : ctmTextureId;
        }
        return original.call(view, x,y,z, side);
    }


}
