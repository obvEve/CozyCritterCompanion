package dev.evestavern.cccompanion.client.gui;

import com.wildfire.gui.screen.WardrobeBrowserScreen;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.StringWidget;
import net.minecraft.network.chat.Component;

public class GenderStartScreen extends InitialStartScreenBase{
    public GenderStartScreen() {
        super(Component.translatable("cozycritterscompanion.gui.initialstartscreen.gender.title"));
    }

    @Override
    protected void init() {
        // X, Y, WIDTH, HEIGHT, COMPONENT, FONT
        addRenderableWidget(new StringWidget(width / 2 - 75, height / 2 - 25, 150, 20, Component.literal("Adjust Female Gender?"), font));

        addRenderableWidget(Button.builder(Component.literal("Yes"), press -> {
            getMinecraft().setScreen(new WardrobeBrowserScreen(getMinecraft().player.getUUID()));
        }).bounds(width / 2 - 45, height / 2, 30, 20).build());

        addRenderableWidget(Button.builder(Component.literal("No"), press -> {

        }).bounds(width / 2 + 15, height / 2, 30, 20).build());
    }
}
