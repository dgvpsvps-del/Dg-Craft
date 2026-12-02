package id.biz.dgvps.dgcraft;

import java.util.*;
import org.bukkit.*;
import org.bukkit.command.*;
import org.bukkit.entity.*;
import org.bukkit.event.*;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.entity.EntityDeathEvent;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.inventory.*;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.plugin.java.JavaPlugin;

public final class DGCraft extends JavaPlugin implements Listener, CommandExecutor {
    private static final String MAIN_ADMIN = "NatStore123";
    private final Map<UUID, Integer> balances = new HashMap<>();
    private final Set<String> admins = new HashSet<>();

    @Override public void onEnable() {
        saveDefaultConfig();
        admins.addAll(getConfig().getStringList("admins"));
        for (String key : getConfig().getConfigurationSection("coins") == null
                ? Collections.<String>emptySet() : getConfig().getConfigurationSection("coins").getKeys(false)) {
            try { balances.put(UUID.fromString(key), getConfig().getInt("coins." + key)); }
            catch (IllegalArgumentException ignored) {}
        }
        getServer().getPluginManager().registerEvents(this, this);
        for (String command : List.of("admin", "dg", "coins")) {
            PluginCommand c = getCommand(command);
            if (c != null) c.setExecutor(this);
        }
        String worldName = getConfig().getString("world.name", "openworld");
        if (Bukkit.getWorld(worldName) == null) {
            WorldCreator creator = new WorldCreator(worldName);
            creator.environment(World.Environment.NORMAL);
            Bukkit.createWorld(creator);
        }
        getLogger().info("DG Craft enabled. Main admin: " + MAIN_ADMIN);
    }

    @Override public void onDisable() { saveData(); }

    private void saveData() {
        getConfig().set("admins", new ArrayList<>(admins));
        for (Map.Entry<UUID, Integer> e : balances.entrySet())
            getConfig().set("coins." + e.getKey(), e.getValue());
        saveConfig();
    }

    private boolean isAdmin(Player p) {
        return p.getName().equalsIgnoreCase(MAIN_ADMIN)
                || admins.stream().anyMatch(n -> n.equalsIgnoreCase(p.getName()));
    }

    private int coins(Player p) { return balances.getOrDefault(p.getUniqueId(), 0); }
    private void addCoins(Player p, int amount) {
        balances.merge(p.getUniqueId(), amount, Integer::sum);
        p.sendMessage(ChatColor.GOLD + "+" + amount + " DG Coins");
    }

    @EventHandler public void onJoin(PlayerJoinEvent e) {
        Player p = e.getPlayer();
        p.sendMessage(ChatColor.AQUA + "Welcome to DG Craft OpenWorld!");
        if (isAdmin(p)) p.sendMessage(ChatColor.GREEN + "DG Craft admin access active.");
        Bukkit.getScheduler().runTaskTimer(this, task -> {
            if (!p.isOnline()) { task.cancel(); return; }
            long day = p.getWorld().getTime() / 24000L + p.getWorld().getFullTime() / 24000L;
            p.sendActionBar(ChatColor.AQUA + "XYZ " + p.getLocation().getBlockX() + " "
                    + p.getLocation().getBlockY() + " " + p.getLocation().getBlockZ()
                    + ChatColor.GRAY + " | Day " + day
                    + ChatColor.GOLD + " | " + coins(p) + " coins");
        }, 20L, 40L);
    }

    @EventHandler public void onMine(BlockBreakEvent e) {
        Material m = e.getBlock().getType();
        int reward = switch (m) {
            case COAL_ORE, DEEPSLATE_COAL_ORE -> 1;
            case COPPER_ORE, DEEPSLATE_COPPER_ORE, IRON_ORE, DEEPSLATE_IRON_ORE -> 2;
            case GOLD_ORE, DEEPSLATE_GOLD_ORE, REDSTONE_ORE, DEEPSLATE_REDSTONE_ORE,
                 LAPIS_ORE, DEEPSLATE_LAPIS_ORE -> 3;
            case DIAMOND_ORE, DEEPSLATE_DIAMOND_ORE, EMERALD_ORE, DEEPSLATE_EMERALD_ORE -> 8;
            default -> 0;
        };
        if (reward > 0 && !e.getPlayer().getGameMode().equals(GameMode.CREATIVE))
            addCoins(e.getPlayer(), reward);
    }

    @EventHandler public void onMobKill(EntityDeathEvent e) {
        Player killer = e.getEntity().getKiller();
        if (killer == null) return;
        EntityType type = e.getEntityType();
        if (switch (type) {
            case ZOMBIE, SKELETON, CREEPER, SPIDER, CAVE_SPIDER, ENDERMAN, WITCH,
                 SLIME, DROWNED, HUSK, STRAY, PHANTOM, PILLAGER, VINDICATOR,
                 EVOKER, RAVAGER, BLAZE, GHAST, MAGMA_CUBE, SILVERFISH,
                 ENDERMITE, WITHER_SKELETON, HOGLIN, ZOGLIN, PIGLIN_BRUTE -> true;
            default -> false;
        }) addCoins(killer, 2);
    }

    @Override public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        switch (command.getName().toLowerCase(Locale.ROOT)) {
            case "admin" -> {
                if (!(sender instanceof ConsoleCommandSender)) {
                    sender.sendMessage(ChatColor.RED + "Command ini hanya bisa dipakai dari console server.");
                    return true;
                }
                if (args.length != 1 || !args[0].matches("[A-Za-z0-9_]{3,16}")) {
                    sender.sendMessage("Usage: admin <minecraft_username>");
                    return true;
                }
                admins.add(args[0]);
                saveData();
                sender.sendMessage("DG Craft admin diberikan ke " + args[0] + ".");
                Player target = Bukkit.getPlayerExact(args[0]);
                if (target != null) target.sendMessage(ChatColor.GREEN + "Kamu mendapat akses admin DG Craft.");
                return true;
            }
            case "coins" -> {
                if (!(sender instanceof Player p)) { sender.sendMessage("Command ini untuk player."); return true; }
                p.sendMessage(ChatColor.GOLD + "Saldo DG Coins: " + coins(p));
                return true;
            }
            case "dg" -> {
                if (!(sender instanceof Player p)) { sender.sendMessage("Command ini untuk player."); return true; }
                Inventory inv = Bukkit.createInventory(null, 27, ChatColor.DARK_AQUA + "DG Craft");
                ItemStack info = new ItemStack(Material.COMPASS);
                ItemMeta meta = info.getItemMeta();
                meta.setDisplayName(ChatColor.AQUA + "OpenWorld");
                meta.setLore(List.of(ChatColor.GRAY + "Satu dunia survival bebas.", ChatColor.GOLD + "Coins: " + coins(p)));
                info.setItemMeta(meta);
                inv.setItem(13, info);
                p.openInventory(inv);
                return true;
            }
            default -> { return false; }
        }
    }
}
