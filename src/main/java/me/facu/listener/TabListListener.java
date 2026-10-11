package me.facu.listener;

import me.facu.WhoAreYouChattingWith;
import me.facu.util.SkinsHook;
import me.facu.util.SkinsManager;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.minimessage.MiniMessage;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;

public class TabListListener implements Listener {

    private final SkinsManager skinsManager;
    private final MiniMessage mm = MiniMessage.miniMessage();
    public TabListListener(SkinsManager skinsManager) {
        this.skinsManager = skinsManager;
        if (Bukkit.getPluginManager().isPluginEnabled("SkinsRestorer")) {
            SkinsHook skinsHook = new SkinsHook();
            skinsHook.registerSkinsEvent(this);
        }
    }

    @EventHandler
    public void onJoin(PlayerJoinEvent event) {
        Player player = event.getPlayer();

        Bukkit.getScheduler().runTaskLater(WhoAreYouChattingWith.returnSelf(), () -> {
            if (player.isOnline()) {
                updateTabList(player);
            }
        }, 15L);
    }

    public void updateTabList(Player player) {
        boolean b = Bukkit.getServer().getOnlineMode() || !WhoAreYouChattingWith.returnSelf().getConfig().getBoolean("tablist-heads", true);
        if (b) {
            return;
        }

        String headTarget = skinsManager.getHeadTarget(player);
        Component tabEntry = mm.deserialize("<head:" + headTarget + ":true> <white>" + player.getName() + "</white>");
        player.playerListName(tabEntry);
    }
}