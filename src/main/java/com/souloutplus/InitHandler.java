package com.souloutplus;

import com.souloutplus.camera.CameraState;
import com.souloutplus.config.Configs;
import com.souloutplus.config.InputHandler;
import com.souloutplus.interaction.ReachHelper;
import com.souloutplus.network.ServuxBlockEntityClient;
import com.souloutplus.render.ReachHudRenderer;
import fi.dy.masa.malilib.event.InputEventHandler;
import fi.dy.masa.malilib.event.RenderEventHandler;
import fi.dy.masa.malilib.event.TickHandler;
import fi.dy.masa.malilib.interfaces.IClientTickHandler;
import fi.dy.masa.malilib.interfaces.IInitializationHandler;
import net.minecraft.client.Minecraft;
public class InitHandler implements IInitializationHandler {
    private static final ReachHudRenderer RENDERER = new ReachHudRenderer();
    private static boolean ticked = false;

    @Override
    public void registerModHandlers() {
        Configs.init();
        RenderEventHandler.getInstance().registerInGameGuiRenderer(RENDERER);
        TickHandler.getInstance().registerClientTickHandler(new IClientTickHandler() {
            @Override
            public void onClientTick(Minecraft mc) {
                InputHandler.recoverReleasedHotkeys(mc.isWindowActive());
                if (!ticked) {
                    ticked = true;
                    InputEventHandler.getKeybindManager().updateUsedKeys();
                }
                ReachHelper.tick();
                ServuxBlockEntityClient.tick(mc);
                CameraState.safetyTick();
                if (mc.player == null || mc.level == null) {
                    CameraState.forceRemove();
                }
            }
        });
    }
}
