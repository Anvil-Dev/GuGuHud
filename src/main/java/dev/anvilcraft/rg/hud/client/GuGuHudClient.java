package dev.anvilcraft.rg.hud.client;

import com.mojang.blaze3d.platform.InputConstants;
import dev.anvilcraft.rg.api.RGRule;
import dev.anvilcraft.rg.api.client.gui.RGConfigScreen;
import dev.anvilcraft.rg.api.client.hud.RGClientNotifier;
import dev.anvilcraft.rg.api.client.keybind.ChordKeybind;
import dev.anvilcraft.rg.api.client.keybind.KeyContext;
import dev.anvilcraft.rg.api.client.keybind.RGKeybindManager;
import dev.anvilcraft.rg.api.client.keybind.TriggerMode;
import dev.anvilcraft.rg.client.RollingGateClient;
import dev.anvilcraft.rg.hud.GuGuHud;
import dev.anvilcraft.rg.hud.GuGuHudRgRules;
import dev.anvilcraft.rg.hud.row.HudRowManager;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;

/**
 * Client-side initializer for GuGuHud: registers HUD rows, RollingGate config screen,
 * chord hotkeys, and client tracking state.
 */
public final class GuGuHudClient {
    private GuGuHudClient() {
    }

    public static void init(IEventBus modEventBus, ModContainer modContainer) {
        HudRowManager.register(modEventBus);
        RGConfigScreen.registerForMod(modContainer, GuGuHud.MODID);
        GuGuHudTracker.loadProfile();
        registerKeybinds();
    }

    @SuppressWarnings("unchecked")
    private static void registerKeybinds() {
        RGKeybindManager manager = RGKeybindManager.getInstance();

        // H — Toggle HUD visibility
        manager.register(
            ChordKeybind.builder(GuGuHud.MODID + ":toggle_hud")
                .namespace(GuGuHud.MODID)
                .category("hotkeys")
                .displayName(Component.translatable("gugu_hud.keybind.toggle_hud"))
                .defaultKeys(InputConstants.KEY_H)
                .context(KeyContext.INGAME)
                .triggerMode(TriggerMode.PRESS)
                .onTrigger(() -> {
                    RGRule<?> rule = RollingGateClient.CLIENT_RULE_MANAGER.getRule("showHud");
                    boolean next = !GuGuHudRgRules.showHud;
                    if (rule != null && rule.type() == Boolean.class) {
                        RollingGateClient.CLIENT_RULE_MANAGER.setRuleValue((RGRule<Boolean>) rule, next);
                        RGClientNotifier.notifyRule(rule, next);
                    } else {
                        GuGuHudRgRules.showHud = next;
                        RGClientNotifier.notifyToggle(Component.translatable("rolling_gate.configuration.showHud"), next);
                    }
                })
                .build()
        );

        // H + C — Open GuGuHud config screen
        manager.register(
            ChordKeybind.builder(GuGuHud.MODID + ":open_config")
                .namespace(GuGuHud.MODID)
                .category("hotkeys")
                .displayName(Component.translatable("gugu_hud.keybind.open_config"))
                .defaultKeys(InputConstants.KEY_H, InputConstants.KEY_C)
                .context(KeyContext.INGAME)
                .triggerMode(TriggerMode.PRESS)
                .cancelFurther(true)
                .onTrigger(() -> {
                    Minecraft mc = Minecraft.getInstance();
                    mc.gui.setScreen(RGConfigScreen.openNamespace(null, GuGuHud.MODID));
                })
                .build()
        );

        // H + R — Set distance reference point to current camera/player position
        manager.register(
            ChordKeybind.builder(GuGuHud.MODID + ":set_reference_point")
                .namespace(GuGuHud.MODID)
                .category("hotkeys")
                .displayName(Component.translatable("gugu_hud.keybind.set_reference_point"))
                .defaultKeys(InputConstants.KEY_H, InputConstants.KEY_R)
                .context(KeyContext.INGAME)
                .triggerMode(TriggerMode.PRESS)
                .cancelFurther(true)
                .onTrigger(GuGuHudTracker::setReferencePointHere)
                .build()
        );
    }
}
