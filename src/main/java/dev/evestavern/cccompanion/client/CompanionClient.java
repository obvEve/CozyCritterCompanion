package dev.evestavern.cccompanion.client;

import com.mojang.logging.LogUtils;
import dev.evestavern.cccompanion.CompanionMod;
import dev.evestavern.cccompanion.client.gui.InitialStartScreen;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModList;
import net.neoforged.fml.common.EventBusSubscriber;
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

    public static void Init() {
        InitialStartScreenShouldShow = Arrays.stream(InitialStartScreens.values()).anyMatch(e -> ModList.get().isLoaded(e.getRequiredMod()));
    }

    @SubscribeEvent
    public static void onJoinedWorld(LevelEvent.Load event) {
        if (InitialStartScreenShouldShow && event.getLevel().isClientSide()) {
            Minecraft.getInstance().execute(() -> {
                Minecraft.getInstance().setScreen(new InitialStartScreen()); 
            });
        }
    }
    
    @SubscribeEvent
    public static void onTick(ClientTickEvent.Post event)
    {
        if (!InitialStartScreenShouldShow)
            return;

        if (DEBUG_KEYMAP.consumeClick())
            Minecraft.getInstance().setScreen(new InitialStartScreen());
    }

    @SubscribeEvent
    public static void onClientSetup(FMLClientSetupEvent event) {
        // Some client setup code
        LOGGER.info("HELLO FROM CLIENT SETUP");
        LOGGER.info("MINECRAFT NAME >> {}", Minecraft.getInstance().getUser().getName());
    }
}
