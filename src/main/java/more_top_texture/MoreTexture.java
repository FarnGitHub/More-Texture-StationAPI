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
import net.modificationstation.stationapi.api.util.Namespace;
import net.modificationstation.stationapi.api.util.Null;

@SuppressWarnings("unused")
public class MoreTexture {

    @Entrypoint.Namespace
    public static Namespace NAMESPACE = Null.get();

    public static int spruceTexture;

    public static int birchTexture;

    @EventListener()
    public void registerTextures(TextureRegisterEvent event) {
        ExpandableAtlas atlas = Atlases.getTerrain();
        spruceTexture = textureIndexOf(atlas, "block/log_spruce_top");
        birchTexture = textureIndexOf(atlas, "block/log_birch_top");
        CTMAtlas.INSTANCE.registerTextures();
    }

    @EventListener
    public void registerCTM(InitFinishedEvent event) {
        Block.GLASS.ctm_setLogic(new GlassLogic());
        Block.CHEST.ctm_setLogic(new ChestLogic());
        Block.BOOKSHELF.ctm_setLogic(new BookShelfLogic());
        Block.SANDSTONE.ctm_setLogic(new SandStoneLogic());
        Block.LOG.ctm_setLogic(new WoodenLogLogic());
    }

    public static int textureIndexOf(ExpandableAtlas atlas, String id) {
        return atlas.addTexture(NAMESPACE.id(id)).index;
    }
}
