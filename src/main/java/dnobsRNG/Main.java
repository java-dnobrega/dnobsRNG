package dnobsRNG;

import static dnobsRNG.Roll.*;
import static dnobsRNG.GameData.*;
import static dnobsRNG.Inventory.*;
import static dnobsRNG.User.*;
import static dnobsRNG.Market.*;
import static dnobsRNG.Craft.*;

/**
 *
 * @author java-dnobrega
 * entire code, most auras
 * sayumika = some auras
 */

public class Main {

    static boolean menuRepeat = true;

    Thread gameThread = new Thread(Main::gameStart);
    Thread biomeThread = new Thread(BiomeManager::biomeStart);

    void main() {
        gameThread.start();
       // biomeThread.start();
    }

    public static void gameStart() {
        System.out.println("Hello and welcome to dnob's RNG");
        System.out.println("This is a game about rolling auras and items. Are you ready?");
        System.out.println("\n[Y/N]");

        firstConfirmation();
    }
    
    public static void firstConfirmation() {
        
        String confirmation = scanner.nextLine();
        
        boolean proceed = false;
        
        while (!proceed) {
            switch (confirmation.toUpperCase()) {
                
                case "Y" -> {
                    menu();
                    proceed = true;
                }

                case "N" ->  {
                    System.out.println("No worries. Thanks for tuning in. See you next time!");
                    proceed = true;
                }
                    
                default -> {
                    System.out.println("Invalid answer.");
                    confirmation = scanner.nextLine();
                }
            }
        }
    }

    static boolean ynConfirmation() {

        while (true) {
            String confirmation = scanner.nextLine();

            switch (confirmation.toUpperCase()) {

                case "Y" -> {
                    return true;
                }

                case "N" -> {
                    return false;
                }

                default -> System.out.println("Invalid answer.");
            }
        }
    }

    public static void leaveConfirmation(String confirmationReceived) {
        boolean proceed = false;

        while (!proceed) {

            if (confirmationReceived.equalsIgnoreCase("L")) {
                proceed = true;
            }

            else {
                System.out.println("Invalid answer. Try again.");
                confirmationReceived = scanner.nextLine();
            }
        }
    }
    
    public static void menu() {

        while (menuRepeat) {

            System.out.println("""
            
            {==========} MENU {==========}
            
            What do you want to do now?
            
            [1] Roll
            [2] Market
            [3] Craft
            [4] Inventory
            [5] User
            [6] End Game""");

            String confirmation = scanner.nextLine();

            boolean repeat = true;

            while (repeat) {

                if (confirmation.contains("access") || confirmation.contains("sudo")) {
                    confirmation = Admin.adminAccess(confirmation);
                    if (confirmation.equals("false")) {
                        repeat = false;
                    }
                }

                else {
                    switch (confirmation) {

                        case "1" -> {
                            startRoll();
                            repeat = false;
                        }

                        case "2" -> {
                            startMarket();
                            repeat = false;
                        }

                        case "3" -> {
                            startCraft();
                            repeat = false;
                        }

                        case "4" -> {
                            startInventory();
                            repeat = false;
                        }

                        case "5" -> {
                            startUser();
                            repeat = false;
                        }

                        case "6" -> {
                            endGameConfirmation();
                            repeat = false;
                        }

                        case "67" -> {
                            System.out.println("You idiot.");
                            System.exit(0);
                        }

                        default -> {
                            System.out.println("Invalid answer. Try again.");
                            confirmation = scanner.nextLine();
                        }
                    }
                }
            }
        }
    }
    
    // ROLLING IS SO READY!!! TEMPORARY LUCK EFFECTS IS A PROJECT.
    public static void startRoll() {

        boolean rollRepeat = true;

        while (rollRepeat) {

            System.out.println("\n{==========} Starting Roll {==========}\n");

            try {Thread.sleep(1000);} catch (InterruptedException _) {}

            for (int i = 1; i <= PlayerData.multiRollAmount(); i++) {
                startAuraRoll();
            }

            for (int i = 1; i <= PlayerData.multiRollAmount(); i++) {
                startItemRoll();
            }

            System.out.println("\nWant to roll again?");
            System.out.println("\n[Y/N]");

            rollRepeat = ynConfirmation();

        }
    }
    
    // MARKET IS BEING SHAPED INTO SOMETHING MEMORABLE!!
    public static void startMarket() {
        
        marketRepeat = true;
        
        while (marketRepeat) {

            System.out.println("""
            
            {==========} Market {==========}

            Welcome to the Market! What are you looking for?

            [1] Luck Charms
            [2] Multi Roll Upgrades
            [3] Miscellaneous [UNDER CONSTRUCTION]
            
            Send [L] to leave the Market""");

            String confirmation = scanner.nextLine();

            switch (confirmation.toUpperCase()) {

                case "1" -> marketLuckCharms();
                    
                case "2" -> marketMultiRollUpgrades();

                case "3" -> marketMiscellaneous();
                    
                case "L" -> marketRepeat = false;

                default -> {
                    System.out.println("Invalid answer.");
                }
            }
        }
    }

    // CRAFTING ALREADY WORKS PARTIALLY!!
    public static void startCraft() {
        boolean craftRepeat = true;

        while (craftRepeat) {

            System.out.println("""
                    
                    {==========} Craft {==========}
                    
                    Welcome to the Craft area! Choose a category to dive into:
                    
                    [1] Luck Items
                    [2] Auras
                    [3] Temporary Boosts
                    [4] Other Materials
                    
                    Or send [L] to leave the Craft area.""");
    
            String confirmation = scanner.nextLine();
    
            switch (confirmation.toUpperCase()) {
                case "1" -> craftLuckItems();

                case "2" -> craftAuras();

                case "3" -> craftTemporaryBoosts();

                case "4" -> craftOtherMaterials();

                case "L" -> craftRepeat = false;

                default -> {
                    System.out.println("Invalid option. Try again.");
                }
            }
        }
    }
    
    // AURAS INVENTORY AND ITEMS INVENTORY ARE SO READY!!! INSPECTING IS ALSO READYYYYY
    public static void startInventory() {
        inventoryCaseCall();
    }
    
    // FIRST PART IS SO READY!!! SETTINGS AND TIME-RELATED STATS ARE STILL A PROJECT.
    public static void startUser() {
        
        System.out.println("\n{==========} Your Profile {==========}\n");
        
        System.out.println("Total Rolls: "+PlayerData.totalRolls);
        System.out.println("Total Auras Crafted: "/* +aurasCraftedCount+"/"+craftableAurasAmount */+"WORK IN PROGRESS");
        System.out.println("Auras Registered: "+registeredAurasCounter()+"/"+AURAS.size());
        System.out.println("Current Luck: "+PlayerData.luck());
        System.out.println("Rarest Aura Rolled's Chance: "+String.format("%,d", rarestAuraOwned()));
        System.out.println("Total RNG: "+String.format("%,d", totalRNG()));
        System.out.println("Roll Points owned: "+String.format("%,d", PlayerData.pointsOwned));

        IO.println("\n{==========} Your Profile {==========}\n");

        IO.println("""
                Send [1] to open Index Selection;
                Send [2] to see your Achievements;
                Send [3] to change your Settings""");

        IO.println("\n{=====} Or send [L] to leave your profile. {=====}");

        // [ALREADY DONE!!!] Aura Index (Executable. Prints "Index auras registered: x/max" in the first line, skips a line and prints theBook.
        // Also lets you inspect each REGISTERED aura, by sending its name, and with that, you can see the name, description, rarity (if rollable) and crafting materials required (if craftable).)

        String confirmation = scanner.nextLine();

        if (confirmation.equalsIgnoreCase("L")) {
            leaveConfirmation(confirmation);
        }

        else {
            boolean proceed = false;

            while (!proceed) {

                switch (confirmation.toUpperCase()) {

                    case "1" -> {
                        indexChooser();
                        proceed = true;
                    }

                    case "2" -> {
                        userAchievements();
                        proceed = true;
                    }

                    case "3" -> {
                        userSettings();
                        proceed = true;
                    }

                    default -> {
                        System.out.println("Invalid answer. Try again.");
                        confirmation = scanner.nextLine();
                    }
                }
            }
        }
    }
    
    // END GAME IS SO READY!!!
    public static void endGameConfirmation() {
        System.out.println("\nAre you sure you want to end your game?");
        System.out.println("\nOnce you end the game,"+RED+" all your progress will be lost."+RESET);
        
        try {Thread.sleep(2500);} catch (InterruptedException _) {}
        
        System.out.println("\nSend [Y] to confirm or [N] to leave this page.");

        boolean continueGame = ynConfirmation();

        if (continueGame) {
            System.out.println("Moving you back...\n");

            try {Thread.sleep(1000);} catch (InterruptedException _) { }
        }

        else {
            endGame();
        }
    }
    
    public static void endGame() {
        
        System.out.println("\nGame finished.");
        System.out.println("Generating your report...");
        
        try {Thread.sleep(2000);} catch (InterruptedException _) {}
        
        System.out.println("\nThanks for playing!");
        System.out.println("Check what you have rolled below:");
        
        try {Thread.sleep(250);} catch (InterruptedException _) {}
        
        System.out.println("\n"+theBookRegenerate());
        
        menuRepeat = false;
    }
}