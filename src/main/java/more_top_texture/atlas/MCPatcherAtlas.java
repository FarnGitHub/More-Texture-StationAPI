package more_top_texture.atlas;

import com.mojang.serialization.MapCodec;
import it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap;
import net.modificationstation.stationapi.api.client.resource.metadata.AnimationResourceMetadata;
import net.modificationstation.stationapi.api.client.texture.NativeImage;
import net.modificationstation.stationapi.api.client.texture.SpriteContents;
import net.modificationstation.stationapi.api.client.texture.SpriteDimensions;
import net.modificationstation.stationapi.api.client.texture.atlas.AtlasSource;
import net.modificationstation.stationapi.api.client.texture.atlas.AtlasSourceType;
import net.modificationstation.stationapi.api.resource.Resource;
import net.modificationstation.stationapi.api.resource.ResourceManager;
import net.modificationstation.stationapi.api.util.Identifier;

import java.io.InputStream;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class MCPatcherAtlas implements AtlasSource {
    public static final MCPatcherAtlas INSTANCE = new MCPatcherAtlas();

    private final AtlasSourceType TYPE = new AtlasSourceType(MapCodec.unit(MCPatcherAtlas::new));
    private final Map<Identifier, String> ID_TO_PATH = new Reference2ObjectOpenHashMap<>();
    private final AnimationResourceMetadata DATA = new AnimationResourceMetadata(List.of(), -1, -1, 1, false);

    private MCPatcherAtlas() {
        ID_TO_PATH.put(Identifier.of("block/lava_still"), "/custom_lava_still.png");
        ID_TO_PATH.put(Identifier.of("block/lava_flow"),"/custom_lava_flowing.png");
        ID_TO_PATH.put(Identifier.of("block/water_still"), "/custom_water_still.png");
        ID_TO_PATH.put(Identifier.of("block/water_flow"),"/custom_water_flowing.png");
        ID_TO_PATH.put(Identifier.of("block/fire_e_w"), "/custom_fire_e_w.png");
        ID_TO_PATH.put(Identifier.of("block/fire_n_s"), "/custom_fire_n_s.png");
        ID_TO_PATH.put(Identifier.of("block/nether_portal"), "/custom_portal.png");
    }

    @Override
    public void load(ResourceManager resourceManager, SpriteRegions regions) {
        ID_TO_PATH.forEach((id, path) -> {
            Optional<Resource> resource = resourceManager.getResource(Identifier.of(path));
            resource.ifPresent(value -> regions.add(id, new MCPatcherSpriteRegion(id, value)));
        });
    }

    @Override
    public AtlasSourceType getType() {
        return TYPE;
    }

    class MCPatcherSpriteRegion implements SpriteRegion {
        private final Identifier id;
        private final Resource resource;

        public MCPatcherSpriteRegion(Identifier id, Resource resource) {
            this.id = id;
            this.resource = resource;
        }

        @Override
        public SpriteContents get() {
            try(InputStream stream = resource.getInputStream()) {
                NativeImage image = NativeImage.read(stream);
                SpriteDimensions dim = DATA.getSize(image.getWidth(),image.getHeight());
                return new SpriteContents(this.id,dim,image,DATA);
            } catch (Exception e) {
                return null;
            }
        }
    }
}
