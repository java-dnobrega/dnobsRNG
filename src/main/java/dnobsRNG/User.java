package dnobsRNG;
import static dnobsRNG.GameData.*;

import java.util.Arrays;
import java.util.Map;

/**
 *
 * @author java-dnobrega
 */
public class User {
    
    static int registeredAurasCount = 0;
    
    static int registeredAurasCounter() {
        
        registeredAurasCount = 0;
        
        for (Map.Entry<String, Aura> registeredCheck : AURAS.entrySet()) {
            String auraID = registeredCheck.getKey();
            boolean auraIsRegistered = PlayerData.registeredAuras.contains(auraID);
            
            if (auraIsRegistered) {
                registeredAurasCount++;
            }
        }
        
        return registeredAurasCount;
    }
    
    static void indexChooser() {

        IO.println("""
        {==========} Index Selection {==========}
        \s
        Choose an Index to enter:
        \s
        [1] Aura Index
        [2] Item Index""");

        boolean repeat = true;

        while (repeat) {
            String confirmation = scanner.nextLine();

            if (confirmation.equalsIgnoreCase("1")) {
                System.out.println("\n{==========} Aura Index {==========}\n");
                System.out.println(theBookRegenerate());
                System.out.println("\nPress [Enter] to leave.");

                String confirmation2 = scanner.nextLine();

                while (!confirmation2.isEmpty()) {
                    System.out.println("That is not an Enter!");
                    confirmation2 = scanner.nextLine();
                }

                repeat = false;
            }

            else if (confirmation.equalsIgnoreCase("2")) {
                System.out.println("\n{==========} Item Index {==========}\n");
                System.out.println("The Item Index is still a concept. Come back later.");
                System.out.println("Press [Enter] to leave.");

                String confirmation2 = scanner.nextLine();

                while (!confirmation2.isEmpty()) {
                    System.out.println("That is not an Enter!");
                    confirmation2 = scanner.nextLine();
                }

                repeat = false;
            }

            else {
                IO.println("Invalid option. Choose again.");
            }
        }
    }

    static void userAchievements() {
        int i = 0;
        int mapSize = ACHIEVEMENTS.size();

        IO.println("\n{==========} Achievements {==========}\n");

        for (Map.Entry<String, Achievement> entry : ACHIEVEMENTS.entrySet()) {
            
            String achievementID = entry.getKey();
            Achievement achievement = entry.getValue();
            String achievementState = RED+"Locked"+RESET;

            if (achievement.requirement.getAsBoolean()) {
                achievementState = GREEN+"Unlocked"+RESET;
            }

            IO.println("Name: "+achievement.name);
            IO.println("State: "+achievementState);

            i++;

            if (i < mapSize) {
                IO.println("[--------------------]");
            }
        }

        IO.println("\n{=====} Press [Enter] to go back to menu. {=====}");

        scanner.nextLine();
    }

    static void userSettings() {

        boolean superRepeat = true;

        while (superRepeat) {

            System.out.println("""
                    \s
                    {==========} User Settings {==========}
                    \s
                    Choose which setting you want to change:
                    \s""");

            IO.println("[1] Rolling Compact Mode: " + PlayerData.Preferences.displayState(PlayerData.Preferences.rollingCompactMode));
            IO.println("[2] Not implemented yet");
            IO.println("[3] Not implemented yet");

            IO.println("\n{=====} Or send [L] to leave. {=====}");

            String confirmation = scanner.nextLine();

            boolean repeat = true;

            while (repeat) {

                switch (confirmation.toUpperCase()) {

                    case "1" -> {
                        PlayerData.Preferences.rollingCompactMode = PlayerData.Preferences.changeState(PlayerData.Preferences.rollingCompactMode);
                        repeat = false;
                    }

                    case "2", "3" -> {
                        IO.println("INVALID ANSWER");
                        confirmation = scanner.nextLine();
                    }

                    case "L" -> {
                        repeat = false;
                        superRepeat = false;
                    }

                    default -> {
                        System.out.println("Invalid answer.");
                        confirmation = scanner.nextLine();
                    }
                }
            }
        }
    }

    static String getResult(Aura aura) {

        String auraID = null;

        for (Map.Entry<String, Aura> entry : AURAS.entrySet()) {
            if (entry.getValue() == aura) {
                auraID = entry.getKey();
                break;
            }
        }

        if (!PlayerData.registeredAuras.contains(auraID)) {
            return (RED+"Not found. "+RESET);
        }

        else {
            return (GREEN+"Found! "+RESET);
        }
    }
    
    static String theBookRegenerate() {
        
        return ( theBookTemplate("Common", "Rollable")+
            "\n"+theBookTemplate("Uncommon", "Rollable")+
            "\n"+theBookTemplate("Noob", "Rollable")+
            "\n"+theBookTemplate("Dirt", "Rollable")+
            "\n"+theBookTemplate("Starter", "Rollable")+
            "\n"+theBookTemplate("Player", "Rollable")+
            "\n"+theBookTemplate("Anger", "Rollable")+
            "\n"+theBookTemplate("Sad", "Rollable")+
            "\n"+theBookTemplate("Battery", "Rollable")+
            "\n"+theBookTemplate("Joke", "Rollable")+
            "\n"+theBookTemplate("Capybara", "Rollable")+
            "\n"+theBookTemplate("Berry", "Rollable")+
            "\n"+theBookTemplate("Candy", "Rollable")+
            "\n"+theBookTemplate("Candy_Candyland", "Mutation")+
            "\n"+theBookTemplate("Chocolate", "Rollable")+
            "\n"+theBookTemplate("Chocolate_FOUNTAIN", "Mutation")+
            "\n"+theBookTemplate("Lemon", "Rollable")+
            "\n"+theBookTemplate("Banana", "Rollable")+
            "\n"+theBookTemplate("Banana_SPLIT", "Mutation")+
            "\n"+theBookTemplate("Butterfly", "Rollable")+
            "\n"+theBookTemplate("Scream", "Rollable")+
            "\n"+theBookTemplate("Apple", "Rollable")+
            "\n"+theBookTemplate("Apple_SugarApple", "Mutation")+
            "\n"+theBookTemplate("Apple_GoldenApple", "Mutation")+
            "\n"+theBookTemplate("Frozen", "Rollable")+
            "\n"+theBookTemplate("Water", "Rollable")+
            "\n"+theBookTemplate("Stars", "Rollable")+
            "\n"+theBookTemplate("Stars_TheNorthStar", "Mutation")+
            "\n"+theBookTemplate("Stars_CONSTELLATION", "Mutation")+
            "\n"+theBookTemplate("SoulHunter", "Dimensional")+
            "\n"+theBookTemplate("Orage", "Dimensional")+
            "\n"+theBookTemplate("Orage_SoulCrushing", "Mutation")
        );
    }
    
    static String theBookTemplate(String auraID, String key) {
        
        String stringReturning;
        
        switch (key) {
            case "Rollable" -> stringReturning = checkRollableAura(auraID).name+": "+getResult(AURAS.get(auraID))+rollAmount(AURAS.get(auraID));
            case "Mutation" -> stringReturning = getMutationName(auraID, AURAS.get(auraID))+": "+getResult(AURAS.get(auraID))+rollAmount(AURAS.get(auraID));
            case "Dimensional" -> {
                if (AURAS.get(auraID).rollChance >= 100_000_000) {
                    stringReturning = getGlobalName(AURAS.get(auraID))+": "+getResult(AURAS.get(auraID))+rollAmount(AURAS.get(auraID));
                }
                
                else {
                    stringReturning = RED+"<ERROR 102> NOT A DIMENSIONAL."+RESET;
                }
            }
            
            default -> stringReturning = RED+"<ERROR 101> GOT NOTHING TO RETURN."+RESET;
        }
        
        return stringReturning;
    }

    static Aura checkRollableAura(String auraID) {

        Aura auraChecked = AURAS.get(auraID);

        if (auraChecked.isRollable) {
            return auraChecked;
        }

        return null;
    }

    static String getMutationName(String auraMutationID, Aura aura) {

        String auraMutationName = aura.name;
        int rolledAmount = PlayerData.aurasInventory.getOrDefault(auraMutationName, 0);
        String auraName = "";

        if (rolledAmount > 0) {
            return (YELLOW+auraMutationName+RESET);
        }

        for (Map.Entry<String, Aura> entry : AURAS.entrySet()) {
            if (entry.getValue() == aura) {
                auraMutationID = entry.getKey();
                auraName = AURAS.get(auraMutationID).name;
                break;
            }
        }

        for (Map.Entry<String, Aura> entry : AURAS.entrySet()) {

            if (entry.getValue().mutations != null && Arrays.asList(entry.getValue().mutations).contains(auraMutationID)) {

                if (entry.getValue().rollChance >= 100_000_000) {
                    return BLUE + "???" + YELLOW + " : ???" + RESET;
                }

                else {
                    return YELLOW + entry.getValue().name + " : ???" + RESET;
                }
            }
        }

        if (rolledAmount == 0) {
            return YELLOW+AURAS.get(auraMutationID).name +" : ???"+RESET;
        }

        System.out.println(RED+"ERROR 104: RETURN NULL REACHED"+RESET);
        return null;
    }

    static String getGlobalName(Aura data) {

        int rolledAmount = PlayerData.aurasInventory.getOrDefault(data.name, 0);
        String auraName = data.name;

        if (rolledAmount == 0) {
            return (BLUE+"???"+RESET);
        }

        else {
            return (BLUE+auraName+RESET);
        }
    }

    static String rollAmount(Aura data) {

        int rolledAmount = PlayerData.aurasInventory.getOrDefault(data.name, 0);

        if (rolledAmount == 0) {
            return "";
        }

        else {
            return "(Rolled: "+rolledAmount+")";
        }
    }
    
    public static long rarestAuraOwned() {
        
        long highestChance = 0;
        String auraID;
        Aura aura;
        
        for (Map.Entry<String, Aura> entry : AURAS.entrySet()) {
            
            if (PlayerData.registeredAuras.contains(entry.getKey())) {

                auraID = entry.getKey();

                aura = AURAS.get(auraID);

                if (aura.rollChance > highestChance) {
                    highestChance = aura.rollChance;
                }
            }
        }
        
        return highestChance;
    }
    
    public static long totalRNG() {
        long totalRNG = 0;
        
        for (Map.Entry<String, Aura> entry : AURAS.entrySet()) {
            String auraID = entry.getKey();
            
            if (PlayerData.registeredAuras.contains(auraID)) {
                totalRNG = totalRNG + AURAS.get(auraID).rollChance;
            }
        }
        
        return totalRNG;
    }
}