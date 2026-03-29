package de.nicebrother.gommemod.event;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.util.Identifier;
import org.lwjgl.glfw.GLFW;

public class KeyInputHandler {
    public static final KeyBinding.Category KEY_CATEGORY_GOMMEBINGO = new KeyBinding.Category( Identifier.tryParse("gommemod:key.category.gommebingo") );
    public static final String KEY_BACKPACK_GOMMEBINGO = "key.gommebingo.backpack";

    public static KeyBinding backpackKey;

    public static void registerKeyInputs() {
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (backpackKey.wasPressed()) {
                //Was passiert, wenn key gedrüpckt wird
                //client.player.sendMessage(
                        //Text.literal("/time set 0"),
                        //false // False = Only client | True = Server aswell
                String command_backpack = "backpack";
                client.player.networkHandler.sendChatCommand(command_backpack);
                //);
            }
        });
    }

    public static void register() {
        backpackKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                KEY_BACKPACK_GOMMEBINGO,
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_B,
                KEY_CATEGORY_GOMMEBINGO
        ));

        registerKeyInputs();
    }
}