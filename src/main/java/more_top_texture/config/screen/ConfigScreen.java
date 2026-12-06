package more_top_texture.config.screen;

import more_top_texture.config.Config;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.EntryListWidget;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.resource.language.TranslationStorage;

import java.util.ArrayList;
import java.util.List;

public class ConfigScreen extends Screen {
    private final Screen parent;
    protected String title = "More Texture Config";
    private ConfigEntry entryList;

    public ConfigScreen(Screen parent) {
        super();
        this.parent = parent;
    }

    @SuppressWarnings("unchecked")
    @Override
    public void init() {
        TranslationStorage var1 = TranslationStorage.getInstance();
        this.entryList = new ConfigEntry();
        this.buttons.add(new ButtonWidget(200, this.width / 2 - 100, this.height - 27, var1.get("gui.done")));
    }

    @Override
    protected void buttonClicked(ButtonWidget button) {
        if (button.active) {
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
        this.entryList.render(mouseX, mouseY, delta);
        this.drawCenteredTextWithShadow(this.textRenderer, this.title, this.width / 2, 16, 16777215);
        super.render(mouseX, mouseY, delta);
    }

    private class ConfigEntry extends EntryListWidget {
        private final List<ButtonWidget> buttons = new ArrayList<>();
        private int mouseX;
        private int mouseY;

        public ConfigEntry() {
            super(ConfigScreen.this.minecraft, ConfigScreen.this.width, ConfigScreen.this.height, 32, ConfigScreen.this.height - 35 + 4, 36);
            for(Config config : Config.values()) {
                buttons.add(new ButtonWidget(config.ordinal(), ConfigScreen.this.width / 2 - 113, 0,225, 20, getEnabledText(config)));
            }
        }

        @Override
        protected int getEntryCount() {
            return Config.values().length;
        }

        @Override
        protected void entryClicked(int index, boolean doubleClick) {
            ButtonWidget button = buttons.get(index);
            if(button.isMouseOver(ConfigScreen.this.minecraft, this.mouseX, this.mouseY)) {
                Config config = Config.values()[index];
                config.enabled = !config.enabled;
                button.text = getEnabledText(config);
            }
        }

        @Override
        protected boolean isSelectedEntry(int index) {
            return false;
        }

        @Override
        protected void renderBackground() {
            ConfigScreen.this.renderBackground();
        }

        @Override
        protected void renderEntry(int index, int x, int y, int i, Tessellator tessellator) {
            Config config = Config.values()[index];
            String displayText = config.displayName;
            ConfigScreen.this.textRenderer.draw(displayText, x, y, 14737632);
            ButtonWidget button = buttons.get(index);
            button.y = y + 10;
            button.render(ConfigScreen.this.minecraft, this.mouseX, this.mouseY);
        }

        public void render(int mouseX, int mouseY, float f) {
            this.mouseX = mouseX;
            this.mouseY = mouseY;
            super.render(mouseX, mouseY, f);
        }

        private String getEnabledText(Config config) {
            return config.enabled ? "ON" : "OFF";
        }

    }
}
