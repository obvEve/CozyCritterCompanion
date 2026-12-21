/*
package dev.evestavern.cccompanion.client.gui;

import com.wildfire.gui.screen.WardrobeBrowserScreen;
import dev.evestavern.cccompanion.client.InitialStartScreens;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.StringWidget;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.neoforged.fml.ModList;

*
 * Screen handling for the initial start to config some things. Only shows up the first time a player joins any world.
 * TODO: Maybe straight up convert this to a base instead of the only one, to better handle it?
 

public class InitialStartScreen extends Screen {
    public static boolean HasFinishedSetup;
    public static int CurrentSetupStage = -1;

    public InitialStartScreen() {
        super(Component.translatable("cozycritterscompanion.gui.initialstartscreen.title"));
    }

    @Override
    public void init()
    {
        HasFinishedSetup = false;
        for (InitialStartScreens screen : InitialStartScreens.values()) {
            if (CurrentSetupStage >= screen.ordinal())
                continue;
            
            if (!ModList.get().isLoaded(screen.getRequiredMod()))
                continue;
            
            CurrentSetupStage = screen.ordinal();
            
            switch (screen) {
                case GENDER -> {
                    // X, Y, WIDTH, HEIGHT, COMPONENT, FONT
                    addRenderableWidget(new StringWidget(width / 2 - 75, height / 2 - 25, 150, 20, Component.literal("Adjust Female Gender?"), font));

                    addRenderableWidget(Button.builder(Component.literal("Yes"), press -> {
                        getMinecraft().setScreen(new WardrobeBrowserScreen(getMinecraft().player.getUUID()));
                    }).bounds(width / 2 - 45, height / 2, 30, 20).build());

                    addRenderableWidget(Button.builder(Component.literal("No"), press -> {

                    }).bounds(width / 2 + 15, height / 2, 30, 20).build());
                }
                case IRIS_SHADERS -> {
                }
            }
        }

        addRenderableWidget(Button.builder(Component.translatable("cozycritterscompanion.gui.initialstartscreen.skip"), b -> {
            getMinecraft().setScreen(null);
        }).bounds(width / 2 - 25, height / 2 + 25, 50, 20).build());
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick)
    {
        renderPanorama(graphics, partialTick);
        super.render(graphics, mouseX, mouseY, partialTick);
        // graphics.drawCenteredString(font, title, width / 2, height / 2 - 25, 16777215);
    }
}
*/
