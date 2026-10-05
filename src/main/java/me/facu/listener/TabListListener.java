package me.facu.listener;

import me.facu.WhoAreYouChattingWith;
import me.facu.util.SkinsManager;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.minimessage.MiniMessage;
import net.skinsrestorer.api.SkinsRestorer;
import net.skinsrestorer.api.SkinsRestorerProvider;
import net.skinsrestorer.api.event.SkinApplyEvent;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;

public class TabListListener implements Listener {

    private final SkinsManager skinsManager;
    private final MiniMessage mm = MiniMessage.miniMessage();
    boolean tablistHeadsEnabled = WhoAreYouChattingWith.returnSelf().getConfig().getBoolean("tablist-heads");

    public TabListListener(SkinsManager skinsManager) {
        this.skinsManager = skinsManager;
        registerSkinsEvent();
    }

    @EventHandler
    public void onJoin(PlayerJoinEvent event) {
        Player player = event.getPlayer();

        Bukkit.getScheduler().runTaskLater(WhoAreYouChattingWith.returnSelf(), () -> {
            if (player.isOnline()) {
                updateTabList(player);
            }
        }, 3L);
    }

    public void updateTabList(Player player) {
        if (Bukkit.getServer().getOnlineMode() && !tablistHeadsEnabled) {
            return;
        }

        String headTarget = skinsManager.getHeadTarget(player);
        Component tabEntry = mm.deserialize("<head:" + headTarget + ":true> <white>" + player.getName() + "</white>");
        player.playerListName(tabEntry);
    }

    private void registerSkinsEvent() {
        if (!Bukkit.getPluginManager().isPluginEnabled("SkinsRestorer")) {
            return;
        }

        try {
            SkinsRestorer skinsRestorerAPI = SkinsRestorerProvider.get();

            skinsRestorerAPI.getEventBus().subscribe(WhoAreYouChattingWith.returnSelf(), SkinApplyEvent.class, event -> {
                Player player = Bukkit.getPlayer(event.getPlayer(Player.class).getUniqueId());

                if (player != null && player.isOnline()) {
                    Bukkit.getScheduler().runTask(WhoAreYouChattingWith.returnSelf(), () -> updateTabList(player));
                }
            });
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}