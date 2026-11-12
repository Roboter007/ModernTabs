package de.Roboter007.moderntabs.neoforge;

import de.Roboter007.moderntabs.ModernTabs;
import de.Roboter007.moderntabs.tab.example.ExampleTab;
import de.Roboter007.moderntabs.neoforge.platform.NeoForgePlatform;
import de.Roboter007.moderntabs.platform.ModernTabsPlatform;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.CreativeModeTab;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLLoadCompleteEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Mod(ModernTabs.MOD_ID)
public final class ModernTabsNeoForge {

    public static final Logger LOGGER = LoggerFactory.getLogger(ModernTabs.MOD_ID);

    public ModernTabsNeoForge(final IEventBus modEventBus, final ModContainer modContainer) {
        ModernTabsPlatform.init(new NeoForgePlatform());
        modEventBus.addListener(EventPriority.LOWEST, (FMLLoadCompleteEvent event) -> {
            ModernTabs.applyTabDesigns();
        });
        if(ModernTabs.isExampleTabEnabled()) {
            DeferredRegister<CreativeModeTab> EXAMPLE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, ModernTabs.MOD_ID);

            EXAMPLE_TABS.register(ExampleTab.TAB_ID.getPath(), () -> ExampleTab.TAB);
            EXAMPLE_TABS.register(modEventBus);

            ExampleTab.init();
        }
    }

}
