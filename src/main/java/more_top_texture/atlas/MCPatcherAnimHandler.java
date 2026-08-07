package more_top_texture.atlas;

import it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap;
import net.modificationstation.stationapi.api.client.resource.ReloadableAssetsManager;
import net.modificationstation.stationapi.api.client.resource.metadata.AnimationResourceMetadata;
import net.modificationstation.stationapi.api.client.texture.NativeImage;
import net.modificationstation.stationapi.api.client.texture.SpriteContents;
import net.modificationstation.stationapi.api.resource.Resource;
import net.modificationstation.stationapi.api.util.Identifier;

import java.util.List;
import java.util.Map;

public class MCPatcherAnimHandler {
    public static final Map<Identifier, String> map = new Reference2ObjectOpenHashMap<>();

    static {
        map.put(id("block/lava_still"), "/custom_lava_still.png");
        map.put(id("block/lava_flow"),"/custom_lava_flowing.png");
        map.put(id("block/water_still"), "/custom_water_still.png");
        map.put(id("block/water_flow"),"/custom_water_flowing.png");
        map.put(id("block/fire_e_w"), "/custom_fire_e_w.png");
        map.put(id("block/fire_n_s"), "/custom_fire_n_s.png");
        map.put(id("block/nether_portal"), "/custom_portal.png");
    }

    public static SpriteContents getSpriteContent(Identifier id) {
        String path = map.get(id);
        if(path == null) return null;

        Resource resource = getResource(path);
        if(resource == null) return null;

        try {
            NativeImage image = NativeImage.read(resource.getInputStream());
            int width = image.getWidth();
            int height = image.getHeight();
            AnimationResourceMetadata data = getGenericData();
            return new SpriteContents(id, data.getSize(width, height), image, data);
        } catch (Exception e) {
            return null;
        }
    }

    private static Resource getResource(String path) {
        return ReloadableAssetsManager.INSTANCE.getResource(id(path)).orElse(null);
    }

    private static AnimationResourceMetadata getGenericData() {
        return new AnimationResourceMetadata(List.of(), -1, -1, 1, false);
    }

    private static Identifier id(String d) {
        return Identifier.of(d);
    }
}
