package fr.chillbot.discordbridge;

import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;
import github.scarsz.discordsrv.DiscordSRV;
import github.scarsz.discordsrv.api.Subscribe;
import github.scarsz.discordsrv.api.events.DiscordGuildMessageReceivedEvent;

public class DiscordCommandBridge extends JavaPlugin {

    @Override
    public void onEnable() {
        getLogger().info("✅ DiscordCommandBridge activé !");
        DiscordSRV.api.subscribe(this);
    }

    @Override
    public void onDisable() {
        DiscordSRV.api.unsubscribe(this);
    }

    @Subscribe
    public void onDiscordMessage(DiscordGuildMessageReceivedEvent event) {
        // ID du salon Discord où ton bot envoie les commandes
        String targetChannelId = "ID_DU_SALON_DISCORD"; // <--- à remplacer !

        // Vérifie que le message vient du bon salon
        if (!event.getChannel().getId().equals(targetChannelId)) return;

        String content = event.getMessage().getContentRaw();

        // Vérifie si le message commence par [CMD]
        if (content.startsWith("[CMD]")) {
            String command = content.substring(5).trim();

            // Exécute la commande côté serveur
            Bukkit.getScheduler().runTask(this, () -> {
                Bukkit.dispatchCommand(Bukkit.getConsoleSender(), command);
            });

            getLogger().info("💬 Commande Discord exécutée : " + command);
        }
    }
}
