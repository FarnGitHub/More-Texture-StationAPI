package more_top_texture.mixin.block;

import more_top_texture.MoreTexture;
import net.minecraft.block.LogBlock;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LogBlock.class)
public class MixinWoodenLogBlock {

    @Inject(method="getTexture", at = @At("HEAD"), cancellable = true)
    public void setNewTopTexture(int side, int meta, CallbackInfoReturnable<Integer> cir) {
        if(MoreTexture.woodenTexture()) {
            if((meta == 1 || meta == 2) && side <= 1) {
                cir.setReturnValue(meta == 1 ? MoreTexture.spruceTexture : MoreTexture.birchTexture);
            }
        }
    }
}
