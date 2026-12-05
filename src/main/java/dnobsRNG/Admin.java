package dnobsRNG;
import static dnobsRNG.GameData.*;

public class Admin {
    public static String adminAccess (String confirmation) {

        if (confirmation.equals("sudo access panel ADMIN-PANEL")) {
            System.out.println("Input the password to access the Admin Panel:");

            System.out.print("> ");

            String password = scanner.nextLine();

            if (password.equals("3196972106")) {

                if (!PlayerData.adminDiscovered) {

                    PlayerData.adminDiscovered = true;

                    System.out.print(ORANGE+"New achievement unlocked! Check your achievements."+RESET);

                }
                adminPanel();
            }

            else {
                System.out.println("Wrong password.");
            }

            return "false";
        }

        else {
            System.out.println("Invalid command. Please try again.");
            confirmation = scanner.nextLine();
            return confirmation;
        }
    }

    public static void adminPanel() {

        String[] headerChars = {
                "\n{==========}", " A", "d", "m", "i", "n", " P", "a", "n", "e", "l", " {==========}"
        };

        for (String headerChar : headerChars) {
            System.out.print(headerChar);
            try {Thread.sleep(250);} catch (InterruptedException _) {}
        }

        try {Thread.sleep(1500);} catch (InterruptedException _) {}

        System.out.print("\n\nWelcome to the Admin Panel. ");
        try {Thread.sleep(1000);} catch (InterruptedException _) {}
        System.out.println("What would you like to do?");
        try {Thread.sleep(1000);} catch (InterruptedException _) {}
        System.out.print("> ");

        String chooseOption = scanner.nextLine();

        adminPanelChooser(chooseOption);
    }

    public static void adminPanelChooser(String option) {

        boolean adminPanelRepeat = true;

        while (adminPanelRepeat) {

            switch (option) {
                case "access panel ITEM-ADD" -> {
                    System.out.println("Send the ID of an item to be added to the inventory:");
                    System.out.print("> ");

                    String itemID = scanner.nextLine();

                    if (ITEMS.get(itemID) != null) {

                        Item item = ITEMS.get(itemID);

                        System.out.println(itemID + " was searched and " + item.name + " was found.");

                        System.out.println("How many of " + item.name + " you want to be added?");
                        System.out.print("> ");

                        int itemAmount = scanner.nextInt();
                        scanner.nextLine();

                        if (itemAmount <= 0) {
                            System.out.println("Invalid amount. No amount of "+item.name+" was added.");
                        }

                        else {
                            if (PlayerData.itemsInventory.get(itemID) != null) {
                                int itemAmountOwned = PlayerData.itemsInventory.getOrDefault(itemID, 0);
                                PlayerData.itemsInventory.put(itemID, itemAmountOwned + itemAmount);
                                System.out.println(itemAmount+"x "+item.name+" was added to your inventory.");
                            }

                            else {
                                PlayerData.itemsInventory.put(itemID, itemAmount);
                                System.out.println("Item added was put from a null value.");
                                System.out.println(itemAmount+"x "+item.name+" was added to your inventory.");
                            }
                        }
                    }

                    else {
                        System.out.println("No item with " + itemID + " was found.");
                    }

                    System.out.println("Want to try again?");
                    System.out.println("[Y/N]");
                    System.out.print("> ");

                    String confirmation = scanner.nextLine();

                    boolean repeat = true;

                    while (repeat) {

                        switch (confirmation.toUpperCase()) {

                            case "Y" -> repeat= false;

                            case "N" -> {
                                repeat = false;
                                adminPanelRepeat = false;
                            }

                            default -> {
                                System.out.println("Invalid answer.");
                                confirmation = scanner.nextLine();
                            }
                        }
                    }
                }

                case "access panel AURA-ADD" -> {
                    System.out.println("Send the ID of an aura to be added to the inventory:");
                    System.out.print("> ");

                    String auraID = scanner.nextLine();

                    if (AURAS.get(auraID) != null) {

                        Aura aura = AURAS.get(auraID);

                        System.out.println(auraID + " was searched and " +aura.name+ " was found.");

                        System.out.println("Type the amount of " +aura.name+ " you want to add or 0 to remove it from your inventory.");
                        System.out.print("> ");

                        int auraAmount = scanner.nextInt();
                        scanner.nextLine();

                        if (auraAmount < 0) {
                            System.out.println("Invalid amount. No amount of "+aura.name+" was added.");
                        }

                        else if (auraAmount == 0) {
                            PlayerData.aurasInventory.remove(auraID);
                            IO.println("The aura "+aura.name+" was removed from your inventory.");
                        }

                        else {
                            if (PlayerData.aurasInventory.get(auraID) != null) {
                                int auraAmountOwned = PlayerData.aurasInventory.getOrDefault(auraID, 0);
                                PlayerData.aurasInventory.put(auraID, auraAmountOwned + auraAmount);
                                System.out.println(auraAmount +"x "+aura.name+" was added to your inventory.");
                            }

                            else {
                                PlayerData.aurasInventory.put(auraID, auraAmount);
                                System.out.println("Aura added was not present in the inventory.");
                                System.out.println(auraAmount +"x "+aura.name+" was added to your inventory.");
                            }
                        }
                    }

                    else {
                        System.out.println("No aura with " + auraID + " was found.");
                    }

                    System.out.println("Want to try again?");
                    System.out.println("[Y/N]");
                    System.out.print("> ");

                    String confirmation = scanner.nextLine();

                    boolean repeat = true;

                    while (repeat) {

                        switch (confirmation.toUpperCase()) {

                            case "Y" -> repeat = false;

                            case "N" -> {
                                repeat = false;
                                adminPanelRepeat = false;
                            }

                            default -> {
                                System.out.println("Invalid answer.");
                                confirmation = scanner.nextLine();
                            }
                        }
                    }
                }

                case "access panel SET-ROLLS" -> {
                    IO.println("Current amount of rolls: "+PlayerData.totalRolls);
                    IO.println("Send the amount of rolls you want to assign to your profile stats: ");
                    IO.print("> ");
                    PlayerData.totalRolls = scanner.nextInt();
                    scanner.nextLine();

                    IO.println("Your amount of rolls is now "+PlayerData.totalRolls+".");
                }

                default -> {
                    System.out.println("This is not a valid option.");
                    option = scanner.nextLine();
                }
            }
        }
        System.out.println();
    }
}
