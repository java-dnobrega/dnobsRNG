package dnobsRNG;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

import static dnobsRNG.GameData.*;

public class PlayerData {

    // Inventories

    public static final Map<String, Integer> aurasInventory = new LinkedHashMap<>();

    public static final Map<String, Integer> itemsInventory = new LinkedHashMap<>();

    // Player Stats

    static int totalRolls = 0;

    static long pointsOwned = 0;

    static int multiRollAmount() {

        int multiRollBuffAmount = 0;

        for (Map.Entry<String, Integer> entry : itemsInventory.entrySet()) {

            String itemID = entry.getKey();
            Item item = ITEMS.get(itemID);

            if (item.multiRollBoost > 0) {
                multiRollBuffAmount += item.multiRollBoost;
            }
        }

        return 1 + multiRollBuffAmount;
    }

    static String currentSort = "1";

    public static final Set<String> registeredAuras = new LinkedHashSet<>();

    public static final Set<String> registeredItems = new LinkedHashSet<>();

    // Preferences

    static class Preferences {
        static boolean rollingCompactMode = false;

        static String displayState(boolean currentState) {
            if (currentState) {
               return GREEN+"On"+RESET;
            }

            else {
                return RED+"Off"+RESET;
            }
        }

        static boolean changeState(boolean oldState) {
            return !oldState;
        }
    }

    // Achievements

    static boolean adminDiscovered = false;

    // Luck

    static double specialLuck = 0;
    static double bonusLuck = 1;

    static double luck() {

        double baseBoostLuck = 0;

        for (Map.Entry<String, Integer> entry : itemsInventory.entrySet()) {
            String itemName = entry.getKey();
            int itemAmountOwned = entry.getValue();


            if (ITEMS.get(itemName).luckBoost > 0) {
                double luckBoostAdded = ITEMS.get(itemName).luckBoost;
                baseBoostLuck += itemAmountOwned * luckBoostAdded;
            }
        }

        return (1.0 + baseBoostLuck + specialLuck) * bonusLuck;
    }
}