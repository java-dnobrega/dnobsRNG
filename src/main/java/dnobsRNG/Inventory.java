package dnobsRNG;

import static dnobsRNG.GameData.*;

import java.util.ArrayList;
import java.util.Map;
import static dnobsRNG.Main.*;

/**
 *
 * @author davi
 */
public class Inventory {

    public static void inventoryCaseCall() {

        String aurasInventoryCheck;
        String itemsInventoryCheck;

        if (!PlayerData.aurasInventory.isEmpty()) {
            aurasInventoryCheck = "[1] Auras Inventory";
        }

        else {
            aurasInventoryCheck = "[1] Auras Inventory [EMPTY]";
        }

        if (!PlayerData.itemsInventory.isEmpty()) {
            itemsInventoryCheck = "[2] Items Inventory";
        }

        else {
            itemsInventoryCheck = "[2] Items Inventory [EMPTY]";
        }

        System.out.println("\n{==========} Inventory Selector {==========}\n");

        System.out.println("Choose an Inventory to enter:\n");
        System.out.println(aurasInventoryCheck);
        System.out.println(itemsInventoryCheck);
        System.out.println("\nOr [L] to leave and go back to Menu.");

        String confirmation = scanner.nextLine();

        if (confirmation.equalsIgnoreCase("L")) {

            leaveConfirmation(confirmation);

        } else {

            boolean proceed = false;

            while (!proceed) {

                switch (confirmation) {

                    case "1" -> {
                        aurasInventoryCall();
                        proceed = true;
                    }

                    case "2" -> {
                        itemsInventoryCall();
                        proceed = true;
                    }

                    default -> {
                        System.out.println("Invalid answer. Try again");
                        confirmation = scanner.nextLine();
                    }
                }
            }
        }
    }

    public static void aurasInventoryCall() {
        System.out.println("\n{==========} Auras Inventory {==========}\n");

        if (PlayerData.aurasInventory.isEmpty()) {
            System.out.println("You don't have any auras yet.");
        }

        else {
            currentSortMode(PlayerData.currentSort);
        }

        System.out.println("\n{=====} Send [L] to leave the inventory or [S] to manage Inventory Sorting. {=====}");

        String confirmation = scanner.nextLine();

        if (confirmation.equalsIgnoreCase("L")) {
            leaveConfirmation(confirmation);
        }

        else {

            boolean proceed = false;

            while (!proceed) {

                if (confirmation.equalsIgnoreCase("S")) {

                    System.out.println("How do you want the inventory to be sorted? Currently using: " + PlayerData.currentSort);
                    System.out.println("""
                            
                            [1] Date: First obtained --> Last obtained
                            [2] Date: Last obtained --> First obtained
                            [3] Rarity: Common --> Rarest
                            [4] Rarity: Rarest --> Common
                            [5] Name: A --> Z
                            [6] Name: Z --> A""");

                    String currentSortNew = scanner.next();
                    scanner.nextLine();

                    if (currentSortNew.equals(PlayerData.currentSort)) {
                        System.out.println("This is your current sorting mode!");
                    } else {
                        sortModeChoose(currentSortNew);
                    }

                    proceed = true;

                } else {
                    System.out.println("Invalid answer. Try again.");
                    confirmation = scanner.nextLine();
                }
            }
        }
    }

    public static void itemsInventoryCall() {
        System.out.println("\n{==========} Items Inventory {==========}\n");

        if (PlayerData.itemsInventory.isEmpty()) {
            System.out.println("You don't have any items yet.");
        }

        else {
            itemsCurrentSortMode();
        }

        System.out.println("\n{=====} Send [L] to leave the inventory or [I] to start item inspection. {=====}");

        String confirmation = scanner.nextLine();

        if (confirmation.equalsIgnoreCase("L")) {
            leaveConfirmation(confirmation);
        } else {
            boolean proceed = false;

            while (!proceed) {

                if (confirmation.equalsIgnoreCase("I")) {

                    System.out.println("Type the name of an item you own to see more about it:");

                    String itemSearched = scanner.nextLine();

                    inspectItem(itemSearched);

                    proceed = true;
                }

                else {
                    System.out.println("Invalid answer. Try again.");
                    confirmation = scanner.nextLine();
                }
            }
        }
    }

    public static void sortModeChoose(String currentSortNew) {

        boolean proceed = false;

        while (!proceed) {

            switch (currentSortNew) {

                case "1" ->  {
                    System.out.println("Now ordering by Date: First obtained --> Last obtained.");
                    proceed = true;
                }

                case "2" ->  {
                    System.out.println("Now ordering by Date: Last obtained --> First obtained");
                    proceed = true;
                }

                case "3" ->  {
                    System.out.println("Now ordering by Rarity: Common --> Rarest");
                    proceed = true;
                }

                case "4" ->  {
                    System.out.println("Now ordering by Rarity: Rarest --> Common");
                    proceed = true;
                }

                case "5" ->  {
                    System.out.println("Now ordering by Name: A --> Z");
                    proceed = true;
                }

                case "6" ->  {
                    System.out.println("Now ordering by Name: Z --> A");
                    proceed = true;
                }

                default -> {
                    System.out.println("Invalid option. Try again.");
                    currentSortNew = scanner.nextLine();
                }
            }
        }
        PlayerData.currentSort = currentSortNew;
        try {Thread.sleep(2000);} catch (InterruptedException _) {}
    }

    public static void currentSortMode(String sortSelected) {

        switch (sortSelected) {

            // First to Last Obtained
            case "1" -> {

                for (Map.Entry<String, Integer> entry : PlayerData.aurasInventory.entrySet()) {
                    Aura data = AURAS.get(entry.getKey());

                    System.out.printf("- %s (1 in %,d) x%d%n", // - [1] Common x1
                            data.name, data.rollChance, entry.getValue());
                }
            }

            // Last to First Obtained
            case "2" -> {

                ArrayList<String> auraList = new ArrayList<>();

                for (Map.Entry<String, Integer> entry : PlayerData.aurasInventory.entrySet()) {
                    Aura data = AURAS.get(entry.getKey());
                    auraList.add(data.name);
                }

                int aurasRolledCount = auraList.size();

                for (int i = aurasRolledCount - 1; i >= 0; i--) {

                    String auraName = AURAS.get(auraList.get(i)).name;
                    long auraChance = AURAS.get(auraList.get(i)).rollChance;
                    int auraAmountInInventory = PlayerData.aurasInventory.get(auraName);

                    System.out.printf("- %s (1 in %,d) x%s%n",
                                        auraName, auraChance, auraAmountInInventory);
                }
            }

            // Common to Rarest
            case "3" -> {

                ArrayList<Aura> auraList = new ArrayList<>();
                ArrayList<Aura> aurasOrganized = new ArrayList<>();

                for (Map.Entry<String, Integer> entry : PlayerData.aurasInventory.entrySet()) {

                    Aura data = AURAS.get(entry.getKey());

                    auraList.add(data);
                }

                ArrayList<Aura> tempAuras = new ArrayList<>(auraList);

                for (int j = tempAuras.size() - 1; j >= 0; j--) {

                    int rarestIndex = 0;

                    for (int i = 0; i < tempAuras.size(); i++) {

                        if (tempAuras.get(i).rollChance > tempAuras.get(rarestIndex).rollChance) {
                            rarestIndex = i;
                        }
                    }

                    aurasOrganized.add(tempAuras.get(rarestIndex));
                    tempAuras.remove(rarestIndex);
                }

                for (int i = aurasOrganized.size() - 1; i >= 0; i--) {

                    String auraName = aurasOrganized.get(i).name;
                    long auraChance = aurasOrganized.get(i).rollChance;
                    int auraAmountInInventory = PlayerData.aurasInventory.get(auraName);

                    System.out.printf("- %s (1 in %,d) x%s%n",
                                    auraName, auraChance, auraAmountInInventory);
                }
            }

            // Rarest to Common
            case "4" -> {

                ArrayList<Aura> auraList = new ArrayList<>();
                ArrayList<Aura> aurasOrganized = new ArrayList<>();

                for (Map.Entry<String, Integer> entry : PlayerData.aurasInventory.entrySet()) {

                    Aura data = AURAS.get(entry.getKey());

                    auraList.add(data);
                }

                ArrayList<Aura> tempAuras = new ArrayList<>(auraList);

                for (int i = tempAuras.size() - 1; i >= 0; i--) {

                    int commonIndex = 0;

                    for (int j = 0; j < tempAuras.size(); j++) {

                        if (tempAuras.get(j).rollChance < tempAuras.get(commonIndex).rollChance) {
                            commonIndex = j;
                        }
                    }

                    aurasOrganized.add(tempAuras.get(commonIndex));
                    tempAuras.remove(commonIndex);
                }

                for (int i = aurasOrganized.size() - 1; i >= 0; i--) {

                    String auraName = aurasOrganized.get(i).name;
                    long auraChance = aurasOrganized.get(i).rollChance;
                    int auraAmountInInventory = PlayerData.aurasInventory.get(auraName);

                    System.out.printf("- %s (1 in %,d) x%s%n",
                                    auraName, auraChance, auraAmountInInventory);
                }
            }

            // A-Z
            case "5" -> {

                ArrayList<Aura> auraList = new ArrayList<>();
                ArrayList<Aura> aurasOrganized = new ArrayList<>();

                for (Map.Entry<String, Integer> entry : PlayerData.aurasInventory.entrySet()) {

                    Aura data = AURAS.get(entry.getKey());

                    auraList.add(data);
                }

                int auraListSizeStart = auraList.size();

                for (int i = auraListSizeStart - 1; i > -1; i--) {

                    Aura lowestAura = auraList.getLast();

                    for (int j = auraList.size() - 1; j > -1; j--) {

                        Aura possibleLowestAura = auraList.get(j);

                        if (i != j) {
                            if (lowestAura.name.compareTo(possibleLowestAura.name) < 0) {
                                lowestAura = possibleLowestAura;
                            }
                        }
                    }
                    aurasOrganized.addFirst(AURAS.get(lowestAura.name));
                    auraList.remove(AURAS.get(lowestAura.name));
                }

                for (Aura aura : aurasOrganized) {
                    String auraName = aura.name;
                    long auraChance = aura.rollChance;
                    int auraAmountInInventory = PlayerData.aurasInventory.get(auraName);

                    System.out.printf("- %s (1 in %,d) x%s%n",
                            auraName, auraChance, auraAmountInInventory);
                }
            }

            // Z-A
            case "6" -> {

                ArrayList<Aura> auraList = new ArrayList<>();
                ArrayList<Aura> aurasOrganized = new ArrayList<>();

                for (Map.Entry<String, Integer> entry : PlayerData.aurasInventory.entrySet()) {

                    Aura data = AURAS.get(entry.getKey());

                    auraList.add(data);
                }

                int auraListSizeStart = auraList.size();

                for (int i = auraListSizeStart - 1; i > -1; i--) {

                    Aura lowestAura = auraList.getLast();

                    for (int j = auraList.size() - 1; j > -1; j--) {

                        Aura possibleLowestAura = auraList.get(j);

                        if (i != j) {
                            if (lowestAura.name.compareTo(possibleLowestAura.name) < 0) {
                                lowestAura = possibleLowestAura;
                            }
                        }
                    }
                    aurasOrganized.add(AURAS.get(lowestAura.name));
                    auraList.remove(AURAS.get(lowestAura.name));
                }

                for (Aura aura : aurasOrganized) {
                    String auraName = aura.name;
                    long auraChance = aura.rollChance;
                    int auraAmountInInventory = PlayerData.aurasInventory.get(auraName);

                    System.out.printf("- %s (1 in %,d) x%s%n",
                            auraName, auraChance, auraAmountInInventory);
                }
            }

            default -> System.out.println("Invalid option. Try again.");
        }
    }

    public static void itemsCurrentSortMode() {

        for (Map.Entry<String, Integer> entry : PlayerData.itemsInventory.entrySet()) {

            String itemID = entry.getKey();
            int itemAmountInInventory = entry.getValue();

            Item item = ITEMS.get(itemID);
            String itemName = item.name;

            System.out.printf("- %s x%,d%n", itemName, itemAmountInInventory);
        }
    }

    public static void inspectItem(String itemSearched) {

        String itemSelectedID = null;
        String itemSelectedName = null;

        for (Map.Entry<String,Item> entry : ITEMS.entrySet()) {

            itemSelectedName = entry.getValue().name;

            if (itemSelectedName.equals(itemSearched)) {
                itemSelectedID = entry.getKey();
                break;
            }
        }

        Item itemSelected = ITEMS.get(itemSelectedID);

        if (itemSelected != null) {

            String cost = null;
            String costDetails = null;

            String obtainmentMethod;

            if (itemSelected.isPurchasable) {
                obtainmentMethod = "Purchasable";
                cost = "Price: "+MAGENTA;
                costDetails = String.format("%,d %s", itemSelected.price, RESET);
            }

            else if (itemSelected.isRollable) {
                obtainmentMethod = "Rollable";
                cost = "Chance: "+GREEN;
                costDetails = "1/"+itemSelected.chance+RESET;
            }

            else if (itemSelected.isCraftable) {
                obtainmentMethod = "Craftable";
                cost = "Materials required: "+ORANGE;
            }

            else {
                obtainmentMethod = "Unknown";
                costDetails = "This item appears to be " + DARK_GRAY + "not obtainable" + RESET + ". How did you even get this???";
            }

            System.out.println("\n{==========} Inspecting Item {==========}\n");

            System.out.println("Name: "+itemSelectedName);
            System.out.println("Obtainment method: "+obtainmentMethod);
            System.out.print(cost);

            if (obtainmentMethod.equals("Craftable")) {
                Craft.craftingMaterialsPrint(itemSelectedID);
            }

            else {
                System.out.println(costDetails);
            }

            System.out.println("\nDescription: "+itemSelected.description);
        }

        else {
            System.out.println("No items with matching name was found.");
        }

        System.out.println("\n{=====} Send [L] to leave item inspection. {=====}");

        String confirmation = scanner.nextLine();

        leaveConfirmation(confirmation);
    }
}