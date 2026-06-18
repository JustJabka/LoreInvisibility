package justjabka.LoreInvisibility;

import justjabka.LoreInvisibility.listeners.GlobalListener;import org.bukkit.plugin.PluginManager;
import org.bukkit.plugin.java.JavaPlugin;
import org.slf4j.Logger;

public final class LoreInvisibility extends JavaPlugin {
    public static Logger LOGGER;
    public static LoreInvisibility INSTANCE;
    public static final String NAMESPACE = "loreinvisibility";

    @Override
    public void onEnable() {
        PluginManager manager = getServer().getPluginManager();

        manager.registerEvents(new GlobalListener(), this);
    }

    @Override
    public void onLoad() {
        INSTANCE = this;
        LOGGER = getSLF4JLogger();
    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
    }
}
