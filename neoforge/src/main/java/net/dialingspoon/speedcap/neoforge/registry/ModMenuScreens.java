package net.dialingspoon.speedcap.neoforge.registry;

import net.dialingspoon.speedcap.SpeedCap;
import net.dialingspoon.speedcap.gui.SpeedCapScreen;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.client.registries.DependentDeferredRegister;

public class ModMenuScreens {
    public static final DependentDeferredRegister.MenuScreen MENU_SCREENS =
            DependentDeferredRegister.createMenuScreens(SpeedCap.MOD_ID);

    public static void register(IEventBus eventBus) {
        MENU_SCREENS.registerScreen(ModMenuTypes.SPEEDCAP, SpeedCapScreen::new);
        MENU_SCREENS.register(eventBus);
    }
}
