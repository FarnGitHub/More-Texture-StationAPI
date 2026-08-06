package more_top_texture;

import more_top_texture.atlas.CTMAtlas;
import more_top_texture.config.Config;
import more_top_texture.logic.ConnectedTextures;
import net.mine_diver.unsafeevents.listener.EventListener;
import net.modificationstation.stationapi.api.client.event.texture.TextureRegisterEvent;
import net.modificationstation.stationapi.api.client.texture.atlas.AtlasSource;
import net.modificationstation.stationapi.api.client.texture.atlas.Atlases;
import net.modificationstation.stationapi.api.client.texture.atlas.ExpandableAtlas;
import net.modificationstation.stationapi.api.client.texture.atlas.UnstitchAtlasSource;
import net.modificationstation.stationapi.api.mod.entrypoint.Entrypoint;
import net.modificationstation.stationapi.api.util.Identifier;
import net.modificationstation.stationapi.api.util.Namespace;
import net.modificationstation.stationapi.api.util.Null;

public class MoreTexture {

    @Entrypoint.Namespace
    public static Namespace NAMESPACE = Null.get();

    public static int spruceTexture;

    public static int birchTexture;

    public static int[] doubleChestTopTexture = new int[4];
    public static int[] ctmTextures = new int[256];

    public static AtlasSource source;

    @SuppressWarnings("all")
    @EventListener(numPriority = 10)
    public void registerTextures(TextureRegisterEvent event) {
        ExpandableAtlas terrainAtlas = Atlases.getTerrain();
        spruceTexture = terrainAtlas.addTexture(NAMESPACE.id("block/log_spruce_top")).index;
        birchTexture = terrainAtlas.addTexture(NAMESPACE.id("block/log_birch_top")).index;
        for(int index = 0; index < doubleChestTopTexture.length; ++index) {
            doubleChestTopTexture[index] = terrainAtlas.addTexture(NAMESPACE.id("block/doublechest_top" + (index + 1))).index;
        }
        CTMAtlas.registerTextures();
        for(int index = 0; index < ctmTextures.length; ++index) {
            ctmTextures[index] = CTMAtlas.getTextureIndex(index);
        }
    }

    public static boolean woodenTexture() {
        if(ConnectedTextures.gcapi) {
            return Config.instance.woodEnabled;
        }
        return true;
    }

    public static AtlasSource getSource() {
        if(source == null) {
            CTMAtlas.generateRegions();
            source = new UnstitchAtlasSource(Identifier.of("/ctm.png"), CTMAtlas.getRegions(), 16, 16);
        }
        return source;
    }
}
