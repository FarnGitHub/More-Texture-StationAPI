package more_top_texture.atlas;

import it.unimi.dsi.fastutil.objects.ReferenceArrayList;
import more_top_texture.MoreTexture;
import net.modificationstation.stationapi.api.client.texture.atlas.Atlases;
import net.modificationstation.stationapi.api.client.texture.atlas.ExpandableAtlas;
import net.modificationstation.stationapi.api.client.texture.atlas.UnstitchAtlasSource;
import net.modificationstation.stationapi.api.util.Identifier;

import java.util.List;

public class CTMAtlas extends UnstitchAtlasSource {
	private static final int[] textureIndex = new int[68];

	public static int getTexture(int index) {
		return CTMAtlas.textureIndex[index];
	}

	public CTMAtlas() {
		super(Identifier.of("/ctm.png"), generateRegions(), 16, 16);
	}

	private static List<Region> generateRegions() {
		List<Region> regions = new ReferenceArrayList<>();
		for (int y = 0; y < 16; y++) for (int x = 0; x < 16; x++) {
			int textureIndex = y * 16 + x;
			if(textureIndex >= CTMAtlas.textureIndex.length) break;

			Identifier identifier = MoreTexture.NAMESPACE.id("block/ctm_" + textureIndex);

			regions.add(new UnstitchAtlasSource.Region(identifier, x, y, 1, 1));
		}
		return regions;
	}

	public static void registerTextures() {
		ExpandableAtlas terrain  = Atlases.getTerrain();
		for(int index = 0; index < CTMAtlas.textureIndex.length; index++) {
			CTMAtlas.textureIndex[index] = terrain.addTexture(
					MoreTexture.NAMESPACE.id("block/ctm_" + index)
			).index;
		}
	}
}
