package dnobsRNG;

import java.util.Map;
import static dnobsRNG.GameData.*;

public class BiomeManager {

    static void biomeStart() {
        IO.println("\n{==============================} START OF ALL {==============================}\n");

        boolean gameRunning = true;

        Biome activeBiome = null;

        int i = 0;

        while (gameRunning) {
            while (i < 5) {

                if (activeBiome != null) {

                    activeBiome.checkActive();

                    if (!activeBiome.active) {
                        activeBiome = null;
                    }
                }

                else {

                    String biomeObtained = biomeChecker();

                    if (biomeObtained != null) {
                        i++;
                        IO.println("{====================}");
                        activeBiome = BIOMES.get(biomeObtained);
                        activeBiome.setActive();
                    }
                }

                try {Thread.sleep(1000);} catch (InterruptedException _) {}
            }

            String confirmation = scanner.nextLine().toUpperCase();

            if (confirmation.equals("SKIP")) {
                gameRunning = false;
            }
        }
    }

    static String biomeChecker() {
        for (Map.Entry<String, dnobsRNG.GameData.Biome> biomeEntry : BIOMES.entrySet()) {

            String biomeID = biomeEntry.getKey();
            dnobsRNG.GameData.Biome biome = biomeEntry.getValue();

            double biomeChance = 1.0 / biome.chance;

            if (!biome.isMutation) {
                if (Math.random() < biomeChance) {

                    if (biome.mutations != null) {
                        return mutationChecker(biomeID);
                    }

                    return biomeID;
                }
            }
        }

        return null;
    }

    static String mutationChecker(String biomeID) {

        dnobsRNG.GameData.Biome biome = BIOMES.get(biomeID);

        for (Map.Entry<String, Integer> mutationEntry : biome.mutations.entrySet()) {

            String mutationID = mutationEntry.getKey();

            int biomeMutationChance = mutationEntry.getValue();

            if (Math.random() < 1.0 / biomeMutationChance) {
                return mutationID;
            }
        }
        return biomeID;
    }
}
