package more_top_texture.mixin;

import more_top_texture.atlas.MCPatcherAnimHandler;
import net.modificationstation.stationapi.api.client.texture.SpriteContents;
import net.modificationstation.stationapi.api.client.texture.atlas.UnstitchAtlasSource;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(targets = "net.modificationstation.stationapi.api.client.texture.atlas.UnstitchAtlasSource$SpriteRegion")
public class SpriteRegionMixin {

    @Shadow
    @Final
    private UnstitchAtlasSource.Region region;

    @Inject(method="get()Lnet/modificationstation/stationapi/api/client/texture/SpriteContents;", at = @At("HEAD"), cancellable = true)
    private void get(CallbackInfoReturnable<SpriteContents> cir) {
        SpriteContents mcpatcherTex = MCPatcherAnimHandler.getSpriteContent(region.sprite());
        if(mcpatcherTex != null) {
            cir.setReturnValue(mcpatcherTex);
        }
    }
}
