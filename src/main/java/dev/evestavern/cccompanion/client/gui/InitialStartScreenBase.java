package dev.evestavern.cccompanion.client.gui;

import dev.evestavern.cccompanion.client.InitialStartScreens;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.neoforged.fml.ModList;

import javax.annotation.Nullable;

public abstract class InitialStartScreenBase extends Screen {
    public static int CurrentSetupStage = -1;
    protected InitialStartScreenBase(Component title) {
        super(title);
    }

    @Nullable
    public static InitialStartScreenBase getNextScreen() {
        for (InitialStartScreens screen : InitialStartScreens.values()) {
            if (screen.ordinal() <= CurrentSetupStage) // already setup
                continue;

            CurrentSetupStage++;

            if (!ModList.get().isLoaded(screen.getRequiredMod())) // mod isn't loaded, so ignore it
                continue;
            
            return screen.getConstructor().get();
        }
        
        return null;
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick)
    {
        renderPanorama(graphics, partialTick);
        super.render(graphics, mouseX, mouseY, partialTick);
    }
}
