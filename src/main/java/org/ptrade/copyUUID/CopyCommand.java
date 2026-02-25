package org.ptrade.copyUUID;

import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.entity.Player;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import net.md_5.bungee.api.chat.*;
import net.md_5.bungee.api.ChatColor;


public class CopyCommand implements CommandExecutor, TabCompleter {
    public void sendCopyable(Player player, String text) {

        TextComponent msg = new TextComponent(ChatColor.GREEN + "Click to copy UUID to clipboard");

        msg.setClickEvent(new ClickEvent(ClickEvent.Action.COPY_TO_CLIPBOARD,text));

        player.spigot().sendMessage(msg);

        msg.setClickEvent(new ClickEvent(ClickEvent.Action.SUGGEST_COMMAND, text));

        msg.setHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_TEXT,
                new ComponentBuilder("Click to copy").create())
        );
    }

    public List<String> GetPlayerNames(String[] args) {
        if (args.length == 1) {
            String prefix = args[0].toLowerCase();
            List<String> names = new ArrayList<>();
            for (Player p : Bukkit.getOnlinePlayers()) {
                String name = p.getName();
                if (name.toLowerCase().startsWith(prefix)) {
                    names.add(name);
                }
            }
            Collections.sort(names);
            return names;
        }

        return Collections.emptyList();
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if(args.length != 1){
            return  false;
        }
        String playerName = args[0];
        Player p = Bukkit.getPlayer(playerName);
        if(p == null){
            if(sender instanceof Player s){
                sender.sendMessage("Player with username: " + playerName + " does not exist");
            }
            else{
                Bukkit.getLogger().info("Player with username: " + playerName + " does not exist");
            }

            return true;
        }
        if(sender instanceof Player s){
            sendCopyable(s, p.getUniqueId().toString());
        }
        else{
            Bukkit.getLogger().info(p.getUniqueId().toString());
        }
        return  true;
    }

    public List<String> onTabComplete(CommandSender sender, Command command, String alias, String[] args) {
        if(command.getName().equals("copyUUID")){
            return GetPlayerNames(args);
        }
        return Collections.emptyList();
    }

}
