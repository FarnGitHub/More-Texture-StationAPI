package more_top_texture;

import more_top_texture.atlas.CTMAtlas;
import more_top_texture.logic.*;
import more_top_texture.logic.ctm.BookShelfLogic;
import more_top_texture.logic.ctm.ChestLogic;
import more_top_texture.logic.ctm.GlassLogic;
import more_top_texture.logic.ctm.SandStoneLogic;
import net.mine_diver.unsafeevents.listener.EventListener;
import net.minecraft.block.Block;
import net.modificationstation.stationapi.api.client.event.texture.TextureRegisterEvent;
import net.modificationstation.stationapi.api.client.texture.atlas.*;
import net.modificationstation.stationapi.api.event.init.InitFinishedEvent;
import net.modificationstation.stationapi.api.mod.entrypoint.Entrypoint;
import net.modificationstation.stationapi.api.util.Identifier;
import net.modificationstation.stationapi.api.util.Namespace;
import net.modificationstation.stationapi.api.util.Null;

@SuppressWarnings("unused")
public class MoreTexture {

    @Entrypoint.Namespace
    public static Namespace NAMESPACE = Null.get();

    public static int spruceTexture;

    public static int birchTexture;

    public static AtlasSource source;

    @EventListener()
    public void registerTextures(TextureRegisterEvent event) {
        ExpandableAtlas atlas = Atlases.getTerrain();
        spruceTexture = textureIndexOf(atlas, "block/log_spruce_top");
        birchTexture = textureIndexOf(atlas, "block/log_birch_top");
        CTMAtlas.registerTextures();
    }

    @EventListener
    public void registerCTM(InitFinishedEvent event) {
        Block.GLASS.ctm_setLogic(new GlassLogic(Block.GLASS));
        Block.CHEST.ctm_setLogic(new ChestLogic(Block.CHEST));
        Block.BOOKSHELF.ctm_setLogic(new BookShelfLogic(Block.BOOKSHELF));
        Block.SANDSTONE.ctm_setLogic(new SandStoneLogic(Block.SANDSTONE));
        Block.LOG.ctm_setLogic(new LogTopLogic(Block.LOG));
    }

    public static AtlasSource getSource() {
        if(source == null) {
            CTMAtlas.generateRegions();
            source = new UnstitchAtlasSource(Identifier.of("/ctm.png"), CTMAtlas.getRegions(), 16, 16);
        }
        return source;
    }

    private static int textureIndexOf(ExpandableAtlas atlas, String id) {
        return atlas.addTexture(NAMESPACE.id(id)).index;
    }
}
