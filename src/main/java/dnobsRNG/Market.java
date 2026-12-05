package dnobsRNG;
import static dnobsRNG.GameData.*;
import static dnobsRNG.Main.*;

/**
 *
 * @author 8261105101
 */
public class Market {

    static boolean marketRepeat = true;
    
    static void marketLuckCharms() {
            
        System.out.println("""
        
        {=====} Luck Charms {=====}

        [1] Luck Charm I
        [2] Luck Charm II
        [3] Luck Charm III
        [4] Powered Luck Charm
        
        Choose which one you want to see a little bit more about...
        Or say [L] to leave this page.""");

        String confirmation = scanner.nextLine();

        if (confirmation.equalsIgnoreCase("L")) {
            leaveConfirmation(confirmation);
        }

        else {

            switch (confirmation.toUpperCase()) {

                case "1" -> itemShowcase("LuckCharmI");

                case "2" -> itemShowcase("LuckCharmII");

                case "3" -> itemShowcase("LuckCharmIII");

                case "4" -> itemShowcase("PoweredLuckCharm");

                default -> System.out.println("This is not a valid option!");
            }
        }
    }
    
    static void marketMultiRollUpgrades() {
        System.out.println("""
        {=====} Multi Roll Items {=====}
        
        [1] Multi-Roll Charm
        [2] Advanced Multi-Roll Charm
        
        Choose which one you want to see a little bit more about...
        Or say [L] to leave this page.""");

        String confirmation = scanner.nextLine();

        if (confirmation.equalsIgnoreCase("L")) {
            leaveConfirmation(confirmation);
        }

        else {

            switch (confirmation.toUpperCase()) {

                case "1" -> itemShowcase("Multi_RollingCharm");

                case "2" -> itemShowcase("AdvancedMulti_RollingCharm");

                default -> System.out.println("This is not a valid option!");
            }
        }
    }
    
    static void marketMiscellaneous() {
        System.out.println("\n{=====} Miscellaneous {=====}");
    }
    
    static void itemShowcase (String itemID) {
        
        Item item = ITEMS.get(itemID);

        String description = item.description;
        String requirement = item.requirementMessage;

        if (requirement.isEmpty()) {
            requirement = "None";
        }
        
        System.out.println("\n{=====} "+item.name+" {=====}\n");
        System.out.println(description);
        IO.println("Price: "+MAGENTA+String.format("%,d", item.price)+" RP"+RESET);
        IO.println("Requirement: "+requirement);
        System.out.println("\nDo you want to buy it? [Y/N]");

        checkPurchaseRequirements(itemID);
    }

    static void checkPurchaseRequirements(String itemID) {

        Item item = ITEMS.get(itemID);

        String confirmation = scanner.nextLine();

        boolean proceed = false;

        while (!proceed) {
            switch (confirmation.toUpperCase()) {

                case "Y" -> {
                    proceed = true;

                    boolean ownLimitIsReached = PlayerData.itemsInventory.getOrDefault(item.name, 0) >= item.ownLimit;
                    boolean itemRequirementIsNotMet = !item.requirement;
                    boolean playerDoesNotHaveEnoughPoints = PlayerData.pointsOwned < item.price;

                    if (ownLimitIsReached) {
                        System.out.println("\n{=====} Item Already Owned {=====}\n");

                        System.out.println("You can only have "+item.ownLimit+" of this item. You are not allowed to get more.");
                        try {Thread.sleep(2000);} catch (InterruptedException _) {}
                        break;
                    }

                    if (itemRequirementIsNotMet) {
                        System.out.println("\n{=====} Requirement Not Fulfilled {=====}\n");

                        System.out.println("Purchase failed: "+item.requirementMessage+"\n");
                        try {Thread.sleep(2000);} catch (InterruptedException _) {}
                        break;
                    }

                    if (playerDoesNotHaveEnoughPoints) {
                        System.out.println("\n{=====} Not Enough Points {=====}\n");

                        System.out.println("Unfortunately, you don't have enough points for that. Get some points and come back later!");
                        try {Thread.sleep(2000);} catch (InterruptedException _) {}
                        System.out.print("I'll wait for you");
                        try {Thread.sleep(1000);} catch (InterruptedException _) {}
                        System.out.print(".");
                        try {Thread.sleep(1000);} catch (InterruptedException _) {}
                        System.out.print(".");
                        try {Thread.sleep(1000);} catch (InterruptedException _) {}
                        System.out.println(".");
                        break;
                    }

                    System.out.println("\n{=====} Item Acquired {=====}\n");

                    itemBought(itemID);

                    System.out.println("\nSuccessfully bringing you back to the Market...");
                    try {Thread.sleep(2000);} catch (InterruptedException _) {}
                }

                case "N" ->  {
                    proceed = true;

                    System.out.println("\nSure! Bringing you one page back...");
                    try {Thread.sleep(2000);} catch (InterruptedException _) {}
                }

                default -> {
                    System.out.println("Invalid answer.");
                    confirmation = scanner.nextLine();
                }
            }
        }
    }
    
    static void itemBought (String itemID)  {
        
        Item item = ITEMS.get(itemID);

        PlayerData.pointsOwned = PlayerData.pointsOwned - item.price;
        System.out.println("You successfully bought "+GREEN+item.name+RESET+"! "+MAGENTA+String.format("%,d", item.price)+RESET+" RP was deducted from your balance.");
        
        try {Thread.sleep(2000);} catch (InterruptedException _) {}

        PlayerData.itemsInventory.put(itemID, PlayerData.itemsInventory.getOrDefault(itemID, 0) + 1);
        System.out.println(GREEN+item.name+RESET+" was added to your Items Inventory.");
        
        try {Thread.sleep(2000);} catch (InterruptedException _) {}
    }
}