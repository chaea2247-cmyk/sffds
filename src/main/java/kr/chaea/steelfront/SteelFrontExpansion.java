package kr.chaea.steelfront;

import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.Sound;
import org.bukkit.entity.Arrow;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.util.Vector;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public final class SteelFrontExpansion extends JavaPlugin implements Listener {
    private NamespacedKey weaponKey;
    private final Map<UUID, Long> cooldowns = new HashMap<>();

    @Override public void onEnable() {
        weaponKey = new NamespacedKey(this, "weapon_id");
        getServer().getPluginManager().registerEvents(this, this);
        getLogger().info("SteelFrontExpansion enabled - Paper 1.21.4");
    }

    @Override public void onDisable() { cooldowns.clear(); }

    @EventHandler public void onWeaponUse(PlayerInteractEvent event) {
        Action action = event.getAction();
        if (action != Action.RIGHT_CLICK_AIR && action != Action.RIGHT_CLICK_BLOCK) return;
        ItemStack item = event.getItem();
        if (item == null || !item.hasItemMeta()) return;
        String id = item.getItemMeta().getPersistentDataContainer().get(weaponKey, PersistentDataType.STRING);
        if (id == null) return;
        event.setCancelled(true);
        Player player = event.getPlayer();
        long now = System.currentTimeMillis();
        long last = cooldowns.getOrDefault(player.getUniqueId(), 0L);
        long delay = id.equals("smg") ? 140L : id.equals("pistol") ? 380L : 260L;
        if (now - last < delay) return;
        cooldowns.put(player.getUniqueId(), now);
        Arrow shot = player.launchProjectile(Arrow.class);
        shot.setVelocity(player.getEyeLocation().getDirection().multiply(id.equals("rifle") ? 4.2 : 3.2));
        shot.setDamage(id.equals("rifle") ? 8.0 : id.equals("pistol") ? 5.0 : 4.0);
        shot.setCritical(false);
        shot.setPickupStatus(Arrow.PickupStatus.DISALLOWED);
        player.getWorld().playSound(player.getLocation(), Sound.ENTITY_FIREWORK_ROCKET_BLAST, 0.45f, id.equals("smg") ? 1.6f : 0.85f);
        player.getWorld().playSound(player.getLocation(), Sound.ITEM_CROSSBOW_SHOOT, 0.7f, 0.7f);
    }

    public ItemStack createWeapon(String id) {
        Material material = id.equals("pistol") ? Material.IRON_HOE : id.equals("smg") ? Material.STONE_HOE : Material.CROSSBOW;
        String title = id.equals("pistol") ? "§7M1911 권총" : id.equals("smg") ? "§fMP-18 기관단총" : "§6SF-01 돌격소총";
        ItemStack item = new ItemStack(material);
        ItemMeta meta = item.getItemMeta();
        meta.setDisplayName(title);
        meta.setCustomModelData(id.equals("pistol") ? 1002 : id.equals("smg") ? 1003 : 1001);
        meta.getPersistentDataContainer().set(weaponKey, PersistentDataType.STRING, id);
        meta.setLore(java.util.List.of("§8STEEL FRONT 커스텀 장비", "§7우클릭: 발사", "§7탄약/재장전 시스템은 후속 업데이트 예정"));
        item.setItemMeta(meta);
        return item;
    }

    @Override public boolean onCommand(org.bukkit.command.CommandSender sender, org.bukkit.command.Command command, String label, String[] args) {
        if (!(sender instanceof Player player)) { sender.sendMessage("Players only."); return true; }
        if (!player.hasPermission("steelfront.admin")) { player.sendMessage("§c권한이 없습니다."); return true; }
        if (args.length != 1 || !java.util.List.of("rifle", "pistol", "smg").contains(args[0].toLowerCase())) {
            player.sendMessage("§e사용법: /sfweapon <rifle|pistol|smg>"); return true;
        }
        player.getInventory().addItem(createWeapon(args[0].toLowerCase()));
        player.sendMessage("§a커스텀 무기를 지급했습니다.");
        return true;
    }
}
