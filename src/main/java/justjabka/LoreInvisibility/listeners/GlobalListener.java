package justjabka.LoreInvisibility.listeners;

import justjabka.LoreInvisibility.LoreInvisibility;
import justjabka.LoreInvisibility.managers.InvisibilityManager;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityTargetEvent;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;

public class GlobalListener implements Listener {
    @EventHandler
    public void onPlayerJoin(PlayerJoinEvent event) {
        Player player = event.getPlayer();
        LoreInvisibility plugin = LoreInvisibility.INSTANCE;

        boolean isInvisible = InvisibilityManager.getInvisibilityStatus(player);

        if (isInvisible) {
            InvisibilityManager.syncInvisibility(player, true);
        }

        for (Player onlinePlayer : Bukkit.getOnlinePlayers()) {
            if (player.equals(onlinePlayer)) continue;

            if (!InvisibilityManager.isInvisible(onlinePlayer)) continue;
            player.hidePlayer(plugin, onlinePlayer);
        }
    }

    @EventHandler
    public void onPlayerQuit(PlayerQuitEvent event) {
        Player player = event.getPlayer();

        InvisibilityManager.syncInvisibility(player, false);
    }

    @EventHandler
    public void onEntityTarget(EntityTargetEvent event) {
        if (!(event.getTarget() instanceof Player player)) return;

        if (!InvisibilityManager.isInvisible(player)) return;
        event.setCancelled(true);
    }
}
