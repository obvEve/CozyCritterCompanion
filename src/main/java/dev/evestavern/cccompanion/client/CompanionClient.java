package dev.evestavern.cccompanion.client;

import com.mojang.logging.LogUtils;
import dev.evestavern.cccompanion.CompanionMod;
import dev.evestavern.cccompanion.client.gui.InitialStartScreenBase;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.ModList;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.event.level.LevelEvent;
import org.lwjgl.glfw.GLFW;
import org.slf4j.Logger;

import java.util.Arrays;

// You can use EventBusSubscriber to automatically register all static methods in the class annotated with @SubscribeEvent
@EventBusSubscriber(modid = CompanionMod.MODID, value = Dist.CLIENT)
public class CompanionClient {
    private static final Logger LOGGER = LogUtils.getLogger();
    private static final KeyMapping DEBUG_KEYMAP = new KeyMapping("DEBUG_KEY", GLFW.GLFW_KEY_R, KeyMapping.CATEGORY_CREATIVE);

    public static boolean InitialStartScreenShouldShow;

    public static void Init(ModContainer modContainer) {
        InitialStartScreenShouldShow = Arrays.stream(InitialStartScreens.values()).anyMatch(e -> ModList.get().isLoaded(e.getRequiredMod()));
        
        modContainer.registerConfig(ModConfig.Type.CLIENT, ClientConfig.SPEC);
    }

    @SubscribeEvent
    public static void onJoinedWorld(LevelEvent.Load event) {
        if (InitialStartScreenShouldShow && event.getLevel().isClientSide()) {
            Minecraft.getInstance().execute(() -> {
                Screen screen = InitialStartScreenBase.getNextScreen();
                if (screen != null)
                    Minecraft.getInstance().setScreen(screen); 
            });
        }
    }

    @SubscribeEvent
    public static void onTick(ClientTickEvent.Post event)
    {
        if (!InitialStartScreenShouldShow)
            return;

        if (DEBUG_KEYMAP.consumeClick()) {
            InitialStartScreenBase.CurrentSetupStage = -1;
            Minecraft.getInstance().setScreen(InitialStartScreenBase.getNextScreen());
        }
    }

    @SubscribeEvent
    public static void onClientSetup(FMLClientSetupEvent event) {
        // Some client setup code
        LOGGER.info("HELLO FROM CLIENT SETUP");
        LOGGER.info("MINECRAFT NAME >> {}", Minecraft.getInstance().getUser().getName());
    }
}
