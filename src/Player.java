import java.util.HashMap;
import java.util.Map;

public class Player {

    int x, y;
    int selectedSlot = 0;

    // hotbar layout
    String[] hotbar = {"HOE", "SEED", "WATER", "AXE", "PICKAXE", "CROP", "WOOD", "STONE"};

    Map<String, Integer> inventory = new HashMap<>();
    int money = 20;

    public Player() {
        x = 5;
        y = 5;

        // how the starting inventory look like
        // the player only has the tools and 3 seds
        inventory.put("SEED", 3);
        inventory.put("CROP", 0);
        inventory.put("WOOD", 0);
        inventory.put("STONE", 0);
        inventory.put("HOE", 1);
        inventory.put("WATER", 1);
        inventory.put("AXE", 1);
        inventory.put("PICKAXE", 1);
    }

    public String getSelectedItem() {
        return hotbar[selectedSlot];
    }

    public void selectSlot(int slot) {
        if (slot >= 0 && slot < hotbar.length) selectedSlot = slot;
    }

    public void addItem(String item, int amount) {
        inventory.put(item, inventory.getOrDefault(item, 0) + amount);
    }

    public boolean removeItem(String item, int amount) {
        if (inventory.getOrDefault(item, 0) >= amount) {
            inventory.put(item, inventory.get(item) - amount);
            return true;
        }
        return false;
    }

    public int getItemCount(String item) {
        return inventory.getOrDefault(item, 0);
    }
}