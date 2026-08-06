package more_top_texture.mixin.block;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import more_top_texture.logic.ConnectedTextures;
import net.minecraft.block.SandstoneBlock;
import net.minecraft.world.BlockView;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(SandstoneBlock.class)
public class MixinSandStone extends MixinBlockStub{

    @Unique
    ConnectedTextures.SandStone ctmSanStone;

    @Inject(method="<init>", at = @At("TAIL"))
    public void initCtm(int par1, CallbackInfo ci) {
        ctmSanStone = new ConnectedTextures.SandStone(id);
    }

    public int getWrapTextureId(BlockView view, int x, int y, int z, int side, Operation<Integer> original) {
        if(ctmSanStone.isEnabled()) {
            int ctmTextureId = ctmSanStone.getTexture(view, x,y,z, side);
            return ctmTextureId <= -1 ? original.call(view, x,y,z, side) : ctmTextureId;
        }
        return original.call(view, x,y,z, side);
    }

}
