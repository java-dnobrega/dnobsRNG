package dnobsRNG;

import static dnobsRNG.GameData.*;

/**
 *
 * @author java-dnobrega
 */
public class Roll {

    static void startAuraRoll() {

        String auraID = auraRoll();
        Aura auraObtained = AURAS.get(auraID);
        boolean auraWasObtained = auraObtained != null;

        if (!auraWasObtained) {
            System.out.println("You haven't obtained anything. How unlucky!");
            return;
        }

        boolean aurasHasMutation = auraObtained.mutationCount > 0;

        if (aurasHasMutation) {
            auraID = mutationRoll(auraID);
            auraObtained = AURAS.get(auraID);
        }

        PlayerData.aurasInventory.put(auraID, PlayerData.aurasInventory.getOrDefault(auraID, 0) + 1);

        PlayerData.pointsOwned = PlayerData.pointsOwned + rollPointsReward.get(auraObtained.rarity);

        PlayerData.totalRolls++;

        if (PlayerData.Preferences.rollingCompactMode) {
            System.out.printf("You rolled %s, with a base chance of 1/%,d.%n", auraObtained.name, auraObtained.rollChance);
        }

        else {
            System.out.printf("You rolled %s, which has a chance of 1/" +
                            "%,d" + " of being rolled.%n"
                            + "Rarity: %s%n",
                    auraObtained.name, auraObtained.rollChance, auraObtained.rarity
            );

            System.out.println("You just got: " + String.format("%,d", rollPointsReward.get(auraObtained.rarity)) + " roll points!");
            System.out.println("You now own: " + String.format("%,d", PlayerData.pointsOwned) + " points.");
        }

        // Checks if the aura was registered and registers if not
        registerAura(auraID);
    }

    // (For WebServer use only)
    static Aura startAuraRollTester() {

        String auraID = auraRoll();
        Aura auraObtained = AURAS.get(auraID);

        // An aura was rolled
        if (auraObtained != null) {

            // Checks if it has a mutation and tries rolling them if they exist.
            if (auraObtained.mutationCount > 0) {
                auraID = mutationRoll(auraID);
                auraObtained = AURAS.get(auraID);
            }

            // Adds the final obtained aura to inventory and also the points accordingly to its rarity.
            PlayerData.aurasInventory.put(auraID, PlayerData.aurasInventory.getOrDefault(auraID, 0) + 1);

            PlayerData.pointsOwned = PlayerData.pointsOwned + rollPointsReward.get(auraObtained.rarity);

            // Prints the message in compact mode if activated
            if (PlayerData.Preferences.rollingCompactMode) {
                System.out.printf("You rolled %s, with a base chance of 1/%,d.%n", auraObtained.name, auraObtained.rollChance);
            }

            // Prints the full message if not compact mode.
            else {
                System.out.printf("You rolled %s, which has a chance of 1/" +
                                "%,d" + " of being rolled.%n"
                                + "Rarity: %s%n",
                        auraObtained.name, auraObtained.rollChance, auraObtained.rarity/*%n is just a line break*/);

                System.out.println("You just got: " + String.format("%,d", rollPointsReward.get(auraObtained.rarity)) + " roll points!");
                System.out.println("You now own: " + String.format("%,d", PlayerData.pointsOwned) + " points.");
            }

            // Checks if the aura was registered and registers if not
            registerAura(auraID);
        }

        // No auras rolled
        else {
            System.out.println("You haven't obtained anything. How unlucky!");
        }

        // Finally increments the player total roll count by 1.
        PlayerData.totalRolls++;

        return auraObtained;
    }

    static void startItemRoll() {
        String itemID = itemRoll();
        Item itemObtained = ITEMS.get(itemID);

        if (itemObtained != null) {
            System.out.print("\nYou rolled an item! "+itemObtained.name+" was rolled, with a base chance of 1/"+String.format("%,d", itemObtained.chance)+"!\n");

            PlayerData.itemsInventory.put(itemID, PlayerData.itemsInventory.getOrDefault(itemID, 0) + 1);
            registerItem(itemID);
        }
    }

    static String auraRoll() {

        for (String auraID : AURAS.keySet()) {
            Aura aura = AURAS.get(auraID);
            if (!aura.isRollable) continue;

            double currentChance = (PlayerData.luck() / aura.rollChance);
            if (Math.random() < currentChance) return auraID;
        }

        return null;
    }

    static String itemRoll() {

        for (String itemID : ITEMS.keySet()) {
            Item item = ITEMS.get(itemID);
            if (!item.isRollable) continue;
            if (Math.random() >= (1.0 / item.chance)) continue;
            return itemID;
        }

        return null;
    }

    static void registerAura(String auraID) {
        if (!PlayerData.registeredAuras.contains(auraID)) {
            PlayerData.registeredAuras.add(auraID);
            System.out.println(GREEN+"You rolled "+AURAS.get(auraID).name+" for the first time! Added to "+theBookName+GREEN+"."+RESET);
        }
    }

    static void registerItem(String itemID) {
        if (!PlayerData.registeredItems.contains(itemID)) {
            PlayerData.registeredItems.add(itemID);
            System.out.println(GREEN+"You rolled "+ITEMS.get(itemID).name+" for the first time! Added to the "+YELLOW+"Item Index."+RESET);
        }
    }

    static String mutationRoll(String auraID) {

        for (String mutation : AURAS.get(auraID).mutations) {
            double mutationChance = (1.0 / AURAS.get(mutation).mutationChance);
            if (Math.random() < mutationChance) {
                return mutation;
            }
        }
        
        return auraID;
    }
}