package de.Roboter007.moderntabs.neoforge.tab.events;

import de.Roboter007.moderntabs.ModernTabs;
import de.Roboter007.moderntabs.util.SectionUtil;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterClientReloadListenersEvent;

@EventBusSubscriber(modid = ModernTabs.MOD_ID, value = Dist.CLIENT)
public final class ModernTabsClientEvents {

    @SubscribeEvent
    public static void onRegisterReloadListeners(RegisterClientReloadListenersEvent event) {
        event.registerReloadListener(ModernTabs.TAB_DESIGN_RELOAD_LISTENER);
        event.registerReloadListener(SectionUtil.RELOAD_LISTENER);
    }
}
