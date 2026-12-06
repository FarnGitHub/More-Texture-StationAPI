package more_top_texture.config.screen;

import more_top_texture.config.Config;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.OptionButtonWidget;
import net.minecraft.client.resource.language.TranslationStorage;

public class ConfigScreen extends Screen {
    private final Screen parent;
    protected String title = "More Texture Config";

    public ConfigScreen(Screen parent) {
        super();
        this.parent = parent;
    }

    @SuppressWarnings("unchecked")
    @Override
    public void init() {
        TranslationStorage var1 = TranslationStorage.getInstance();
        int id = 0;

        for(Config config : Config.values()) {
            this.buttons.add(new OptionButtonWidget(config.ordinal(), this.width / 2 - 155 + id % 2 * 160, this.height / 6 + 24 * (id >> 1), getDisplayName(config)));
            ++id;
        }

        this.buttons.add(new ButtonWidget(200, this.width / 2 - 100, this.height / 6 + 168, var1.get("gui.done")));
    }

    @Override
    protected void buttonClicked(ButtonWidget button) {
        if (button.active) {
            if (button.id < 100 && button instanceof OptionButtonWidget) {
                Config config = Config.values()[button.id];
                config.enabled = !config.enabled;
                button.text = getDisplayName(config);
                if(minecraft.world != null) {
                    minecraft.worldRenderer.reload();
                }
            }

            if (button.id == 200) {
                this.minecraft.setScreen(this.parent);
            }

        }
    }

    @Override
    public void removed() {
        Config.save();
    }

    @Override
    public void render(int mouseX, int mouseY, float delta) {
        this.renderBackground();
        this.drawCenteredTextWithShadow(this.textRenderer, this.title, this.width / 2, 20, 16777215);
        super.render(mouseX, mouseY, delta);
    }

    private static String getDisplayName(Config config) {
        return config.displayName + ": " + (config.enabled ? "ON" : "OFF");
    }
}
