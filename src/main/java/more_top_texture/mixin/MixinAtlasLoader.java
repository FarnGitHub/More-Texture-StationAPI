package more_top_texture.mixin;

import more_top_texture.MoreTexture;
import more_top_texture.atlas.CTMAtlas;
import more_top_texture.atlas.MCPatcherAtlas;
import net.modificationstation.stationapi.api.client.texture.atlas.AtlasLoader;
import net.modificationstation.stationapi.api.client.texture.atlas.AtlasSource;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.List;

@Mixin(AtlasLoader.class)
public class MixinAtlasLoader {

    @Shadow
    @Final
    private List<AtlasSource> sources;

    @Inject(method="<init>", at = @At("RETURN"))
    private void loadSources(CallbackInfo ci) {
        this.sources.add(CTMAtlas.INSTANCE);
        this.sources.add(MCPatcherAtlas.INSTANCE);
    }
}
