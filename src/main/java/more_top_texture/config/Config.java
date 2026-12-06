package more_top_texture.config;


import net.fabricmc.loader.api.FabricLoader;

import java.io.File;
import java.io.FileReader;
import java.io.PrintWriter;
import java.util.Properties;

@SuppressWarnings("CallToPrintStackTrace")
public enum Config {
    CHEST("Connected Double Chest bottom/top"),
    GLASS("Connected Glass"),
    BOOKSHELF("Connected Bookshelf"),
    SANDSTONE("Connected Sandstone"),
    WOODEN_LOG("Birch and Spruce bottom/top");

    public static final File configFile = FabricLoader.getInstance().getConfigDir().resolve("more_texture.cfg").toFile();

    public final String displayName;
    public boolean enabled = true;

    Config(String displayName) {
        this.displayName = displayName;
    }

    public static void save() {
        try(PrintWriter writer = new PrintWriter(configFile)) {
           for(Config c : values())
               writer.println(c.name() + "=" + c.enabled);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    static {
        if(!configFile.exists()) save();

        Properties prop = new Properties();
        try(FileReader reader = new FileReader(configFile)) {
            prop.load(reader);
            for(Config c : values())
                c.enabled = prop.getProperty(c.name(), "true").equalsIgnoreCase("true");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
