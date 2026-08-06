package more_top_texture.atlas;

import com.google.common.collect.ImmutableList;
import it.unimi.dsi.fastutil.ints.*;
import it.unimi.dsi.fastutil.objects.ReferenceArrayList;
import it.unimi.dsi.fastutil.objects.ReferenceList;
import more_top_texture.MoreTexture;
import net.modificationstation.stationapi.api.client.texture.SpritesheetHelper;
import net.modificationstation.stationapi.api.client.texture.atlas.Atlas;
import net.modificationstation.stationapi.api.client.texture.atlas.Atlases;
import net.modificationstation.stationapi.api.client.texture.atlas.ExpandableAtlas;
import net.modificationstation.stationapi.api.client.texture.atlas.UnstitchAtlasSource;
import net.modificationstation.stationapi.api.util.Identifier;

import java.util.List;

public class CTMAtlas {
	private static final Int2ReferenceMap<Identifier> sprites = new Int2ReferenceOpenHashMap<>();
	private static final ReferenceList<UnstitchAtlasSource.Region> regions = new ReferenceArrayList<>();
	private static final Int2IntMap BLOCK_INDEXES = new Int2IntOpenHashMap();

	private CTMAtlas() {
	}

	public static void generateRegions() {
		for (int y = 0; y < 16; y++) for (int x = 0; x < 16; x++) {
			int textureIndex = y * 16 + x;

			Identifier identifier = MoreTexture.NAMESPACE.id("block/ctm_" + textureIndex);

			sprites.put(textureIndex, identifier);

			regions.add(new UnstitchAtlasSource.Region(identifier, x, y, 1, 1));
		}
	}

	public static List<UnstitchAtlasSource.Region> getRegions() {
		return regions;
	}

	public static void registerTextures() {
		BLOCK_INDEXES.clear();

		ExpandableAtlas blockAtlas = Atlases.getTerrain();

		ImmutableList<Atlas.Sprite> blockSprites = blockAtlas.addSpritesheet(16, Helper.INSTANCE);

		for (int i = 0; i < blockSprites.size(); i++) {
			BLOCK_INDEXES.put(i, blockSprites.get(i).index);
		}
	}

	public static int getTextureIndex(int index) {
		return BLOCK_INDEXES.getOrDefault(index, 0);
	}

	static class Helper implements SpritesheetHelper {
		public static final Helper INSTANCE = new Helper();

		private Helper() {
		}

		@Override
		public Identifier generateIdentifier(int textureIndex) {
			return sprites.get(textureIndex);
		}

		@Override
		public IntIntPair getResolutionMultiplier(int textureIndex) {
			return SpritesheetHelper.DEFAULT_RESOLUTION_MULTIPLIER;
		}
	}
}
