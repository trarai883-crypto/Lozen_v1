package net.lozen.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

public class LozenClient implements ClientModInitializer {
    public static final String CLIENT_NAME = "Lozen_V1";
    private static KeyBinding openMenu;

    @Override
    public void onInitializeClient() {
        
openMenu = KeyBindingHelper.registerKeyBinding(
    new KeyBinding(
        "key.lozen_v1.menu",
        InputUtil.Type.KEYSYM,
        GLFW.GLFW_KEY_M,
        KeyBinding.Category.MISC
    )
);

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openMenu.wasPressed()) {
                if (client.currentScreen == null) client.setScreen(new LozenMenuScreen());
            }
        });
        HudRenderCallback.EVENT.register((drawContext, tickCounter) -> renderHud(drawContext));
    }

    private void renderHud(DrawContext ctx) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player == null || client.options.hudHidden) return;
        int x = 8, y = 8;
        ctx.fill(x - 3, y - 3, x + 92, y + 31, 0xA0101420);
        ctx.drawText(client.textRenderer, Text.literal("§bLozen§f_V1"), x, y, 0xFFFFFF, true);
        ctx.drawText(client.textRenderer, Text.literal("FPS: " + client.getCurrentFps()), x, y + 12, 0x55FF55, true);
    }
}
