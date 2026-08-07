package more_top_texture.atlas;

import it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap;
import net.modificationstation.stationapi.api.client.resource.ReloadableAssetsManager;
import net.modificationstation.stationapi.api.client.resource.metadata.AnimationFrameResourceMetadata;
import net.modificationstation.stationapi.api.client.resource.metadata.AnimationResourceMetadata;
import net.modificationstation.stationapi.api.client.texture.NativeImage;
import net.modificationstation.stationapi.api.client.texture.SpriteContents;
import net.modificationstation.stationapi.api.client.texture.SpriteDimensions;
import net.modificationstation.stationapi.api.resource.Resource;
import net.modificationstation.stationapi.api.util.Identifier;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class MCPatcherTextureHandler {
    public static Map<Identifier, String> map;

    public static SpriteContents getTex(Identifier id) {
        ensureMapIsNotNull();
        String path = map.get(id);
        if(path != null) {
            NativeImage image = null;
            try {
                Resource resource = ReloadableAssetsManager.INSTANCE.getResource(id(path)).get();
                image = NativeImage.read(resource.getInputStream());
            } catch (Exception ignored) {
            }

            if (image != null) {
                int width = image.getWidth();
                int height = image.getHeight();
                AnimationResourceMetadata data = new AnimationResourceMetadata(List.of(), -1, -1, 1, false);
                return new SpriteContents(id, data.getSize(width, height), image, data);
            }
        }
        return null;
    }

    private static Identifier id(String d) {
        return Identifier.of(d);
    }

    private static void ensureMapIsNotNull() {
        if(map != null) return;
        map = new Reference2ObjectOpenHashMap<>();
        map.put(id("block/lava_still"), "/custom_lava_still.png");
        map.put(id("block/lava_flow"),"/custom_lava_flowing.png");
        map.put(id("block/water_still"), "/custom_water_still.png");
        map.put(id("block/water_flow"),"/custom_water_flowing.png");
        map.put(id("block/fire_e_w"), "/custom_fire_e_w.png");
        map.put(id("block/fire_n_s"), "/custom_fire_n_s.png");
        map.put(id("block/nether_portal"), "/custom_portal.png");
    }
}
