package more_top_texture.config;

import net.glasslauncher.mods.gcapi3.api.ConfigEntry;
import net.glasslauncher.mods.gcapi3.api.ConfigRoot;

public class Config {

    @ConfigRoot(value = "more_texture", visibleName = "More Texture Config")
    public static final InstanceConfig instance = new InstanceConfig();

    public static class InstanceConfig {

        @ConfigEntry(name = "Double Chest Top/Bottom Texture")
        public Boolean chestEnabled = true;

        @ConfigEntry(name = "Connected Glasses")
        public Boolean glassEnabled = true;

        @ConfigEntry(name = "Connected Bookshelf")
        public Boolean bookshelfEnabled = true;

        @ConfigEntry(name = "Connected SandStone")
        public Boolean sandStoneEnabled = true;

        @ConfigEntry(name = "Spruce And Birch Top/Bottom Texture")
        public Boolean woodEnabled = true;

    }
}
