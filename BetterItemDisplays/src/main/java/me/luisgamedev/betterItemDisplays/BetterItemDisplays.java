package me.luisgamedev.betterItemDisplays;

import me.luisgamedev.betterItemDisplays.commands.DisplayCommand;
import me.luisgamedev.betterItemDisplays.language.LanguageManager;
import org.bukkit.NamespacedKey;
import org.bukkit.plugin.java.JavaPlugin;

public class BetterItemDisplays extends JavaPlugin {
    private static BetterItemDisplays instance;
    private NamespacedKey ownerKey;
    private LanguageManager languageManager;

    @Override
    public void onEnable() {
        instance = this;
        ownerKey = new NamespacedKey(this, "owner");
        languageManager = new LanguageManager(this);

        if (getCommand("display") != null) {
            DisplayCommand displayCommand = new DisplayCommand(getLang());
            getCommand("display").setExecutor(displayCommand);
            getCommand("display").setTabCompleter(displayCommand);
        }
    }

    public static BetterItemDisplays getInstance() {
        return instance;
    }

    public LanguageManager getLang() {
        if (languageManager == null) {
            languageManager = new LanguageManager(this);
        }
        return languageManager;
    }

    public NamespacedKey getOwnerKey() {
        return ownerKey;
    }
}
