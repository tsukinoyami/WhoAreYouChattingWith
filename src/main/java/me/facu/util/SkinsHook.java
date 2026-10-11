package me.facu.util;

import me.facu.WhoAreYouChattingWith;
import me.facu.listener.TabListListener;
import net.skinsrestorer.api.SkinsRestorer;
import net.skinsrestorer.api.SkinsRestorerProvider;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

public class SkinsHook {

    public void registerSkinsEvent(TabListListener tbl) {
        try {
            SkinsRestorer skinsRestorerAPI = SkinsRestorerProvider.get();
            skinsRestorerAPI.getEventBus().subscribe(WhoAreYouChattingWith.returnSelf(), net.skinsrestorer.api.event.SkinApplyEvent.class, event -> {
                Player player = Bukkit.getPlayer(event.getPlayer(Player.class).getUniqueId());
                if (player != null && player.isOnline()) {
                    Bukkit.getScheduler().runTask(WhoAreYouChattingWith.returnSelf(), () -> tbl.updateTabList(player));
                }
            });
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}
