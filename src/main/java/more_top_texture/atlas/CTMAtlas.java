package more_top_texture.atlas;

import more_top_texture.MoreTexture;
import net.modificationstation.stationapi.api.client.texture.atlas.Atlases;
import net.modificationstation.stationapi.api.client.texture.atlas.ExpandableAtlas;
import net.modificationstation.stationapi.api.client.texture.atlas.UnstitchAtlasSource;
import net.modificationstation.stationapi.api.util.Identifier;

import java.util.ArrayList;
import java.util.List;

public final class CTMAtlas extends UnstitchAtlasSource {
	public static final CTMAtlas INSTANCE = new CTMAtlas();

	private final int[] textureIndex = new int[68];

	public int getTexture(int slot) {
		return textureIndex[slot];
	}

	public void registerTextures() {
		ExpandableAtlas terrain  = Atlases.getTerrain();
		for(int index = 0; index < textureIndex.length; index++) {
			textureIndex[index] = terrain.addTexture(generateId(index)).index;
		}
	}

	private CTMAtlas() {
		super(Identifier.of("/ctm.png"), generateRegions(), 16, 16);
	}

	private static List<Region> generateRegions() {
		List<Region> regions = new ArrayList<>();
		for (int y = 0; y < 16; y++) for (int x = 0; x < 16; x++) {
			int index = y * 16 + x;
			if(index >= CTMAtlas.INSTANCE.textureIndex.length) break;
			regions.add(new Region(generateId(index), x, y, 1, 1));
		}
		return regions;
	}

	private static Identifier generateId(int index) {
		return MoreTexture.NAMESPACE.id("block/ctm_" + index);
	}
}
