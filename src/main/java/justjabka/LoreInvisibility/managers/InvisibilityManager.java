package justjabka.LoreInvisibility.managers;

import justjabka.LoreInvisibility.LoreInvisibility;
import org.bukkit.Bukkit;
import org.bukkit.NamespacedKey;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Mob;
import org.bukkit.entity.Player;
import org.bukkit.persistence.PersistentDataContainer;
import org.bukkit.persistence.PersistentDataType;

import java.util.*;

public class InvisibilityManager {
    private static final NamespacedKey INVISIBILITY_STATUS_KEY = new NamespacedKey(LoreInvisibility.NAMESPACE, "is_invisible");
    private static final Set<UUID> INVISIBLE_PLAYERS = new HashSet<>();
    private static final double DETARGET_RADIUS = 40;

    public static void changeInvisibilityStatus(Player player, boolean newStatus) {
        PersistentDataContainer pdc = player.getPersistentDataContainer();
        pdc.set(INVISIBILITY_STATUS_KEY, PersistentDataType.BOOLEAN, newStatus);

        syncInvisibility(player, newStatus);
    }

    public static boolean getInvisibilityStatus(Player player) {
        PersistentDataContainer pdc = player.getPersistentDataContainer();
        return pdc.getOrDefault(INVISIBILITY_STATUS_KEY, PersistentDataType.BOOLEAN, false);
    }

    public static void syncInvisibility(Player player, boolean status) {
        updateInvisibilityStatus(player, status);
        applyInvisibility(player, status);
    }

    private static void updateInvisibilityStatus(Player player, boolean status) {
        UUID pid = player.getUniqueId();

        if (status) {
            INVISIBLE_PLAYERS.add(pid);
        } else {
            INVISIBLE_PLAYERS.remove(pid);
        }
    }

    private static void applyInvisibility(Player invPlayer, boolean status) {
        if (status) {
            removeTargetingEntities(invPlayer);
        }

        for (Player player : Bukkit.getOnlinePlayers()) {
            if (player.equals(invPlayer)) continue;

            if (status) {
                invPlayer.hidePlayer(LoreInvisibility.INSTANCE, player);
                player.hidePlayer(LoreInvisibility.INSTANCE, invPlayer);
                continue;
            }

            if (isInvisible(player)) {
                player.hidePlayer(LoreInvisibility.INSTANCE, invPlayer);
            } else {
                player.showPlayer(LoreInvisibility.INSTANCE, invPlayer);
            }

            if (isInvisible(player)) {
                invPlayer.hidePlayer(LoreInvisibility.INSTANCE, player);
            } else {
                invPlayer.showPlayer(LoreInvisibility.INSTANCE, player);
            }
        }
    }

    private static void removeTargetingEntities(Player player) {
        List<Entity> potentiallyTargetingEntities = player.getNearbyEntities(DETARGET_RADIUS, DETARGET_RADIUS, DETARGET_RADIUS);
        potentiallyTargetingEntities.forEach( entity -> {
            if (!(entity instanceof Mob mob)) return;
            if (!player.equals(mob.getTarget())) return;

            mob.setTarget(null);
        });
    }

    public static boolean isInvisible(Player player) {
        UUID pid = player.getUniqueId();

        return INVISIBLE_PLAYERS.contains(pid);
    }
}
