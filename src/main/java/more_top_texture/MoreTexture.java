package more_top_texture;

import more_top_texture.logic.ConnectedTextures;
import net.mine_diver.unsafeevents.listener.EventListener;
import net.modificationstation.stationapi.api.client.event.texture.TextureRegisterEvent;
import net.modificationstation.stationapi.api.client.texture.TextureHelper;
import net.modificationstation.stationapi.api.client.texture.atlas.Atlases;
import net.modificationstation.stationapi.api.client.texture.atlas.ExpandableAtlas;
import net.modificationstation.stationapi.api.mod.entrypoint.Entrypoint;
import net.modificationstation.stationapi.api.util.Namespace;
import net.modificationstation.stationapi.api.util.Null;

public class MoreTexture {

    @Entrypoint.Namespace
    public static Namespace NAMESPACE = Null.get();

    public static int spruceTexture;

    public static int birchTexture;

    public static int[] doubleChestTopTexture = new int[4];
    public static int[] ctmTextures = new int[256];

    @SuppressWarnings("all")
    @EventListener
    public void registerTextures(TextureRegisterEvent event) {
        ExpandableAtlas terrainAtlas = Atlases.getTerrain();
        spruceTexture = terrainAtlas.addTexture(NAMESPACE.id("block/log_spruce_top")).index;
        birchTexture = terrainAtlas.addTexture(NAMESPACE.id("block/log_birch_top")).index;
        for(int index = 0; index < doubleChestTopTexture.length; ++index) {
            doubleChestTopTexture[index] = terrainAtlas.addTexture(NAMESPACE.id("block/doublechest_top" + (index + 1))).index;
        }
        for(int index = 0; index < ctmTextures.length; ++index) {
            if(TextureHelper.getTextureStream("/assets/more_texture/stationapi/textures/block/ctm/" + index + ".png") != null) {
                ctmTextures[index] = terrainAtlas.addTexture(NAMESPACE.id("block/ctm/" + index)).index;
            } else {
                ctmTextures[index] = 0;
            }
        }
    }

    public static boolean woodenTexture() {
        if(ConnectedTextures.gcapi) {
            return Config.instance.woodEnabled;
        }
        return true;
    }
}
