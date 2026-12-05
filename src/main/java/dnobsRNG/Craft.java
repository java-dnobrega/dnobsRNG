package dnobsRNG;
import java.util.LinkedHashMap;
import java.util.Map;
import static dnobsRNG.Main.*;

import static dnobsRNG.GameData.*;

/**
 *
 * @author davi
 */
public class Craft {

    public static void craftLuckItems() {

        System.out.println("""
                
                {==========} Craft - Luck Items {==========}
                
                Select a Luck Item to start crafting.
                
                [1] Lucky Necklace
                [2] Spiky Lucky Necklace
                
                Send [L] to go back to the menu.""");

        String confirmation = scanner.nextLine();

        if (confirmation.equalsIgnoreCase("L")) {
            leaveConfirmation(confirmation);
        }

        else {

            boolean repeat = true;

            while (repeat) {

                switch (confirmation.toUpperCase()) {
                    case "1" -> {
                        String itemID = itemIDFinder(ITEMS.get("LuckyNecklace").name);
                        craftItem(itemID);
                        repeat = false;
                    }

                    case "2" -> {
                        String itemID = itemIDFinder(ITEMS.get("SpikyLuckyNecklace").name);
                        craftItem(itemID);
                        repeat = false;
                    }

                    default -> {
                        System.out.println("This is not a valid option!");
                        confirmation = scanner.nextLine();
                    }
                }
            }
        }
    }

    public static void craftAuras() {

    }

    public static void craftTemporaryBoosts() {

    }

    public static void craftOtherMaterials() {

    }

    // Give item.name, gets item Key
    public static String itemIDFinder(String itemName) {

        for (Map.Entry<String, Item> entry : ITEMS.entrySet()) {

            String itemID = entry.getKey();

            if (itemName.equals(ITEMS.get(itemID).name)) {
                return itemID;
            }
        }
        return null;
    }

    public static void craftItem(String itemID) {

        Item item = ITEMS.get(itemID);

        System.out.println("\n{==========} Crafting "+item.name+" {==========}\n");

        System.out.println("Item Name: "+item.name);
        System.out.print("Materials required to craft it: ");

        craftingMaterialsPrint(itemID);

        System.out.println("\n\nDo you want to craft it? [Y/N]");

        String confirmation = scanner.nextLine();

        boolean repeat = true;

        System.out.println();

        while (repeat) {

            boolean playerOwnsItem = PlayerData.itemsInventory.get(itemID) != null;
            boolean ownCountIsLesserThanOwnLimit = PlayerData.itemsInventory.get(itemID) >= ITEMS.get(itemID).ownLimit;

            switch (confirmation.toUpperCase()) {
                case "Y"-> {

                    int mapSize = 0;
                    int i = 0;
                    Map<String, Integer> materialChecker = new LinkedHashMap<>();
                    boolean finishPurchase = true;

                    if (playerOwnsItem && ownCountIsLesserThanOwnLimit) {

                        int itemOwnCount = PlayerData.itemsInventory.get(itemID);
                        int itemOwnLimit = item.ownLimit;

                        System.out.println(
                                "Player owns "+itemOwnCount+"/"+itemOwnLimit+" of "+item.name+". " +
                                "No more '"+item.name+"' can be crafted at this moment."
                        );
                    }

                    else {

                        // Check each material required to craft of an item
                        for (Map.Entry<String, Integer> entry : item.materials.entrySet()) {

                            String materialName = entry.getKey();
                            int materialRequiredAmount = entry.getValue();
                            String materialID = craftingMaterialIDFinder(itemID, materialName);
                            int materialOwnedCount = PlayerData.itemsInventory.getOrDefault(materialID, 0);

                            System.out.println("Player has " + materialOwnedCount + "/" + materialRequiredAmount + " of " + materialName + ".");

                            if (materialOwnedCount >= materialRequiredAmount) {
                                materialChecker.put(materialName, materialOwnedCount);
                            }

                            try {Thread.sleep(1000);} catch (InterruptedException _) {}
                        }

                        // Check the count of materials to proceed or not
                        for (Map.Entry<String, Integer> entry : item.materials.entrySet()) {

                            String materialName = entry.getKey();
                            int materialRequiredAmount = entry.getValue();
                            String materialID = craftingMaterialIDFinder(itemID, materialName);

                            boolean playerDoesntHaveItem = materialChecker.get(materialName) == null;
                            boolean itemOwnCountIsLesserThanRequired = materialChecker.get(materialName) < materialRequiredAmount;

                            // Checks if the material is not present and, if not, it does not add the item, blocking crafting later.
                            // Also checks for the amount present in the inventory, blocking if less than the required amount.
                            if (playerDoesntHaveItem || itemOwnCountIsLesserThanRequired) {
                                System.out.println("Material was not found or don't meet count requirement.");
                                finishPurchase = false;
                            }

                            // Amount is valid? Enter the else.
                            else {
                                updateOwnedMaterials(materialID, materialRequiredAmount);
                            }
                        }

                        // Was every material valid? Then finishPurchase is true, and the item is added to inventory.

                        try {Thread.sleep(1500);} catch (InterruptedException _) {}

                        if (finishPurchase) {
                            System.out.println("\n" + item.name + " was crafted " + GREEN + "successfully" + RESET + "!");
                            PlayerData.itemsInventory.put(itemID, PlayerData.itemsInventory.getOrDefault(itemID, 0) + 1);
                        }

                        // A material was not valid? Item will not be added.
                        else {
                            System.out.println("\nCrafting " + RED + "failed" + RESET + ": player didn't have enough materials.");
                        }
                    }

                    try {Thread.sleep(2000);} catch (InterruptedException _) {}

                    repeat = false;
                }

                case "N" -> {
                    System.out.println("Sure! Bringing you back to craft menu...");
                    repeat = false;
                }

                default -> {
                    System.out.println("Invalid option. Try again.");
                    confirmation = scanner.nextLine();
                }
            }
        }
    }

    public static void craftingMaterialsPrint(String itemID) {

        int i = 0;
        int mapSize = 0;
        Item item = ITEMS.get(itemID);

        for (Map.Entry<String, Integer> entry : item.materials.entrySet()) {
            mapSize = item.materials.size();

            System.out.print(ORANGE+entry.getKey()+" (x"+entry.getValue()+")"+RESET);
            i++;

            if (i < mapSize) {
                System.out.print(", ");
            }
        }
    }

    public static String craftingMaterialIDFinder(String itemID, String materialName) {
        // Checking if the item material's map has the item checked in the player inventory

        String materialID = null;

        for (Map.Entry<String, Integer> entry : ITEMS.get(itemID).materials.entrySet()) {

            // Get material's ID
            for (Map.Entry<String, Item> itemEntry : ITEMS.entrySet()) {
                if (itemEntry.getValue().name.equals(materialName)) {
                    materialID = itemEntry.getKey();
                    break;
                }
            }
        }
        return materialID;
    }

    public static void updateOwnedMaterials(String materialID, int materialRequiredAmount) {
        int materialOwnedCount = PlayerData.itemsInventory.getOrDefault(materialID, 0);

        // Amount is equal? Proceed to crafting. Why show in inventory "Item x0"? Remove it instead!
        if (materialOwnedCount == materialRequiredAmount) {
            PlayerData.itemsInventory.remove(materialID, materialOwnedCount);
        }

        // Amount is bigger? Subtract amount of materials used.
        else if (materialOwnedCount > materialRequiredAmount) {
            PlayerData.itemsInventory.put(materialID, PlayerData.itemsInventory.getOrDefault(materialID, 0) - materialRequiredAmount);
        }
    }
}
