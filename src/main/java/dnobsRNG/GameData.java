package dnobsRNG;

import java.util.*;
import java.util.function.BooleanSupplier;

/**
 *
 * @author java-dnobrega
 */
public class GameData {

    static Scanner scanner = new Scanner(System.in);
    
    // Colors & Text Variation

    static final String RED = "\033[38;2;196;0;0m";
    static final String GREEN = "\033[38;2;0;196;0m";
    static final String YELLOW = "\033[38;2;255;255;0m";
    static final String BLUE = "\033[38;2;0;0;196m";
    static final String MAGENTA = "\033[38;2;196;0;196m";
    static final String ORANGE = "\033[38;2;255;101;0m";
    static final String MAGMA_RED = "\033[38;2;255;50;0m";
    static final String WINDY_BLUE = "\033[38;2;200;255;255m";
    static final String SUNNY_YELLOW = "\033[38;2;255;200;0m";
    static final String DARK_GRAY = "\033[38;2;40;40;40m";
    static final String RESET = "\033[0m";

    // Other Text

    static String theBookName = RESET+YELLOW+"The Book"+RESET;
    
    // Auras Names
    
    static final String[] auras = {
        
        // Entertaining
        
        "Common", // 0 
        "Uncommon", // 1
        "Noob", // 2
        "Dirt", // 3
        "Starter", // 4
        "Player", // 5
        "Anger", // 6
        "Sad", // 7
        "Battery", // 8
        "Joke", // 9
        "Capybara", // 10 | sayumika
        "Berry", // 11
        "Candy", // 12 | sayumika
        "Chocolate", // 13 | sayumika
        "Lemon", // 14
        "Banana", // 15
        
        // Challenging
        
        "Butterfly", // 16 | sayumika
        "Scream", // 17
        "Apple", // 18
        "Frozen", // 19 | sayumika
        
        // Remarkable
        
        "Water", // 20 | sayumika
        "Apple : Sugar Apple", // 21
        
        // Difficult
        
        "Stars", // 22 | sayumika
        "Banana : SPLIT", // 23
        
        // Nightmare
        
        "Chocolate : FOUNTAIN", // 24 | sayumika
        "Candy : Candyland", // 25 | sayumika
        "Apple : Golden Apple", // 26
        
        // Traumatizing
        
        "Stars : The North Star", // 27 | sayumika
        
        // DEDICATED
        
        "Stars : CONSTELLATION", // 28 | sayumika
        "Soul Hunter", // 29
        
        // DELUSIONAL
        
        "Orage", // 30
        "Orage : SOUL CRUSHING" // 31
    };
    
    // Rarity Names
    
    static final String[] rarity = {
        "Entertaining", 
        "Challenging", 
        "Remarkable", 
        "Difficult", 
        "Nightmare", 
        "Traumatizing", 
        "DEDICATED", 
        "DELUSIONAL"
    };
    
    // Create the object Aura
    
    static class Aura {

        String name;
        String rarity;
        int ownLimit;

        long price;
        long rollChance;
        Map<String, Integer> craftingMaterials;

        int mutationCount;
        String[] mutations;
        int mutationChance;

        boolean isPurchasable;
        boolean isRollable;
        boolean isCraftable;

        boolean isAdmin;
        boolean isLimited;
        String eventName;
        String description;

        Aura(
                String name,
                String rarity,
                int ownLimit,

                long price,
                long rollChance,
                Map<String, Integer> craftingMaterials,

                int mutationCount,
                String[] mutations,
                int mutationChance,

                boolean isPurchasable,
                boolean isRollable,
                boolean isCraftable,

                boolean isAdmin,
                boolean isLimited,
                String eventName,
                String description
        ) {
            this.name = name;
            this.rarity = rarity;
            this.ownLimit = ownLimit;

            this.price = price;
            this.rollChance = rollChance;
            this.craftingMaterials = craftingMaterials;

            this.mutationCount = mutationCount;
            this.mutations = mutations;
            this.mutationChance = mutationChance;

            this.isPurchasable = isPurchasable;
            this.isRollable = isRollable;
            this.isCraftable = isCraftable;

            this.isAdmin = isAdmin;
            this.isLimited = isLimited;
            this.eventName = eventName;
            this.description = description;
        }
    }

    // Create the object Item
    
    static class Item {

        String name;
        long price;
        long chance;
        Map<String, Integer> materials;

        double luckBoost;
        int multiRollBoost;
        int ownLimit;

        boolean requirement;
        String requirementMessage;

        boolean isPurchasable;
        boolean isRollable;
        boolean isCraftable;

        boolean isAdmin;
        boolean isLimited;
        String eventName;
        String description;

        Item (
                String name,
                long price,
                long chance,
                Map<String, Integer> materials,

                double luckBoost,
                int multiRollBoost,
                int ownLimit,

                boolean requirement,
                String requirementMessage,

                boolean isPurchasable,
                boolean isRollable,
                boolean isCraftable,

                boolean isAdmin,
                boolean isLimited,
                String eventName,
                String description
        ) {

            this.name = name;
            this.price = price;
            this.chance = chance;
            this.materials = materials;

            this.luckBoost = luckBoost;
            this.multiRollBoost = multiRollBoost;
            this.ownLimit = ownLimit;

            this.requirement = requirement;
            this.requirementMessage = requirementMessage;

            this.isPurchasable = isPurchasable;
            this.isRollable = isRollable;
            this.isCraftable = isCraftable;

            this.isAdmin = isAdmin;
            this.isLimited = isLimited;
            this.eventName = eventName;
            this.description = description;
        }
    }

    // Create the object Achievement

    static class Achievement {
        String name;
        BooleanSupplier requirement;

        Achievement (
                String name,
                BooleanSupplier requirement
        ) {
            this.name = name;
            this.requirement = requirement;
        }
    }

    // Create the object Biome

    static class Biome {
        String name;
        long duration;
        long chance;
        boolean isMutation;
        LinkedHashMap<String, Integer> mutations; // use as String the ID of the biome, not the name.
        String spawnMessage;
        String endMessage;

        boolean active = false;
        long startTime = 0;
        long endTime = 0;

        Biome (
                String name,
                long duration,
                long chance,
                boolean isMutation,
                LinkedHashMap<String, Integer> mutations
        ) {
            this.name = name;
            this.duration = duration;
            this.chance = chance;
            this.isMutation = isMutation;
            this.mutations = mutations;
        }

        void setActive() {

            this.active = true;
            Calendar calendar = Calendar.getInstance();
            this.startTime = calendar.getTimeInMillis();
            this.endTime = this.startTime + this.duration;

            IO.println(this.spawnMessage);
        }

        void checkActive() {

            if (this.active) {

                Calendar tmpCal = Calendar.getInstance();
                long currentTime = tmpCal.getTimeInMillis();

                if (currentTime >= this.endTime) {
                    this.active = false;
                    IO.println(this.endMessage);
                }
            }
        }
    }
    
    // Create the map (object with Key, Value values). The key is a String, and the value it will access will be a value "Aura" (has string, int, string and boolean...)
    
    static final Map<String, Aura> AURAS = new LinkedHashMap<>();
    static {

        AURAS.put("Orage_SoulCrushing", new Aura(auras[31], rarity[7], 99_999,
                0, 7_777_777_777L, null,
                0, null, 7,
                false, false, false,
                false, false, null,
                "The absolute Soul Crushing version of Orage. People is still afraid of finding it. Soul Crushing is in their nightmares, and they can't escape from being reminded of it.")); // Orage : Soul Crushing

        // above 2.1B long numbers, below without L

        AURAS.put(auras[30], new Aura(auras[30], rarity[7], 99_999,
                0, 1_111_111_111, null,
                1, new String[]{"Orage_SoulCrushing"}, 0,
                false, true, false,
                false, false, null,
                "A goofy-looking orange. This special variation of the orange fruit has a personality and holds a massive potential to transform into anything you can think of.")); // Orage

        // DEDICATED Rarity (up to 1B)

        AURAS.put("SoulHunter", new Aura(auras[29], rarity[6], 99_999,
                0, 131_131_131, null,
                0, null, 0,
                false, true, false,
                false, false, null,
                "")); // Soul Hunter

        AURAS.put("Stars_CONSTELLATION", new Aura(auras[28], rarity[6], 99_999,
                0, 100_000_000, null,
                0, null, 1_000,
                false, true, false,
                false, false, null,
                "THE STARS ARE ALIGNED! THIS IS A VERY RARE MOMENT IN HISTORY, SO REMEMBER TO REGISTER IT!!!")); // Stars : CONSTELLATION | sayumika

        // Traumatizing Rarity (up to 100M)

        AURAS.put("Stars_TheNorthStar", new Aura(auras[27], rarity[5], 99_999,
                0, 25_000_000, null,
                0, null, 250,
                false, true, false,
                false, false, null,
                "This star is very important to space enthusiasts. It is used as reference to many space and calendar events.")); // Stars : The North Star | sayumika

        AURAS.put("Apple_GoldenApple", new Aura(auras[26], rarity[5], 99_999,
                0, 16_777_216, null,
                0, null, 4_096,
                false, true, false,
                false, false, null,
                "Legends say that eating it can grant you temporary super powers and even heals you from sicknesses.")); // Apple : Golden Apple

        // Nightmare Rarity (up to 10M)

        AURAS.put("Candy_Candyland", new Aura(auras[25], rarity[4], 99_999,
                0, 2_500_000, null,
                0, null, 10_000,
                false, true, false,
                false, false, null,
                "A world full of candy? I can't wait to eat the world!")); // Candy : Candyland | sayumika

        AURAS.put("Chocolate_FOUNTAIN", new Aura(auras[24], rarity[4], 99_999,
                0, 1_048_576, null,
                0, null, 4_096,
                false, true, false,
                false, false, null,
                "Endless chocolate coming from it, I wonder where it all came from...")); // Chocolate : FOUNTAIN | sayumika

        // Difficult Rarity (up to 1M)

        AURAS.put("Banana_SPLIT", new Aura(auras[23], rarity[3], 99_999,
                0, 131_072, null,
                0, null, 256,
                false, true, false,
                false, false, null,
                "A very tasty dessert.")); // Banana : SPLIT

        AURAS.put(auras[22], new Aura(auras[22], rarity[3], 99_999,
                0, 100_000, null,
                2, new String[]{"Stars_TheNorthStar", "Stars_CONSTELLATION"}, 0,
                false, true, false,
                false, false, null,
                "They shine really bright in the sky at night. Make sure you are not in a very light-polluted city, so you can see this masterpiece yourself.")); // Stars | sayumika

        // Remarkable Rarity (up to 100k)

        AURAS.put("Apple_SugarApple", new Aura(auras[21], rarity[2], 99_999,
                0, 65_536, null,
                0, null, 16,
                false, true, false,
                false, false, null,
                "Exotic variant of the apple... is this even an apple? I think they lied to me!")); // Apple : Sugar Apple

        AURAS.put(auras[20], new Aura(auras[20], rarity[2], 99_999,
                0, 10_000, null,
                0, null, 0,
                false, true, false,
                false, false, null,
                "You can't live without it, whether you want it or not. Drink fresh water is a blessing.")); // Water | sayumika

        // Challenging Rarity (up to 10k)

        AURAS.put(auras[19], new Aura(auras[19], rarity[1], 99_999,
                0, 5_000, null,
                0, null, 0,
                false, true, false,
                false, false, null,
                "It FeElS sO cHiLly...")); // Frozen | sayumika

        AURAS.put(auras[18], new Aura(auras[18], rarity[1], 99_999,
                0, 4_096, null,
                2, new String[]{"Apple_GoldenApple", "Apple_SugarApple"}, 0,
                false, true, false,
                false, false, null,
                "An ordinary apple. Some people say they could be found, very rarely, in a form that heals whoever eats them.")); // Apple

        AURAS.put(auras[17], new Aura(auras[17], rarity[1], 99_999,
                0, 3_008, null,
                0, null, 0,
                false, true, false,
                false, false, null,
                "AAAAAAAAAAHHHHHHHHHHHHHHHHHHHHHHHHHHH")); // Scream

        AURAS.put(auras[16], new Aura(auras[16], rarity[1], 99_999,
                0, 1_296, null,
                0, null, 0,
                false, true, false,
                false, false, null,
                "A very good-looking insect. Maybe it has any superpowers?")); // Butterfly | sayumika

        // Entertaining Rarity (up to 1k)

        AURAS.put(auras[15], new Aura(auras[15], rarity[0], 99_999,
                0, 512, null,
                1, new String[]{"Banana_SPLIT"}, 0,
                false, true, false,
                false, false, null,
                "Banana!")); // Banana

        AURAS.put(auras[14], new Aura(auras[14], rarity[0], 99_999,
                0, 396, null,
                0, null, 0,
                false, true, false,
                false, false, null,
                "Very sour fruit, and also very versatile.")); // Lemon

        AURAS.put(auras[13], new Aura(auras[13], rarity[0], 99_999,
                0, 256, null,
                1, new String[]{"Chocolate_FOUNTAIN"}, 0,
                false, true, false,
                false, false, null,
                "The possibilities are almost endless.")); // Chocolate | sayumika

        AURAS.put(auras[12], new Aura(auras[12], rarity[0], 99_999,
                0, 250, null,
                1, new String[]{"Candy_Candyland"}, 0,
                false, true, false,
                false, false, null,
                "\"They come in many colors and shapes!\"")); // Candy | sayumika

        AURAS.put(auras[11], new Aura(auras[11], rarity[0], 99_999,
                0, 136, null,
                0, null, 0,
                false, true, false,
                false, false, null,
                "The berry will be your friend when you are alone in the jungle. At least you can't starve if you get a few berries.")); // Berry

        AURAS.put(auras[10], new Aura(auras[10], rarity[0], 99_999,
                0, 100, null,
                0, null, 0,
                false, true, false,
                false, false, null,
                "\"Ok I pull up\"")); // Capybara | sayumika

        AURAS.put(auras[9], new Aura(auras[9], rarity[0], 99_999,
                0, 69, null,
                0, null, 0,
                false, true, false,
                false, false, null,
                "\"Am I a joke to you?\"")); // Joke

        AURAS.put(auras[8], new Aura(auras[8], rarity[0], 99_999,
                0, 62, null,
                0, null, 0,
                false, true, false,
                false, false, null,
                "Remember to charge your device, or else you can't roll more auras!")); // Battery

        AURAS.put(auras[7], new Aura(auras[7], rarity[0], 99_999,
                0, 50, null,
                0, null, 0,
                false, true, false,
                false, false, null,
                "Roll some auras to lighten up your day!")); // Sad

        AURAS.put(auras[6], new Aura(auras[6], rarity[0], 99_999,
                0, 35, null,
                0, null, 0,
                false, true, false,
                false, false, null,
                "PURE ANGER")); // Anger

        AURAS.put(auras[5], new Aura(auras[5], rarity[0], 99_999,
                0, 20, null,
                0, null, 0,
                false, true, false,
                false, false, null,
                "You are part of the game now. You belong to auras. Auras belong to you. You are aura, aura are you.")); // Player

        AURAS.put(auras[4], new Aura(auras[4], rarity[0], 99_999,
                0, 10, null,
                0, null, 0,
                false, true, false,
                false, false, null,
                "Welcome to the game! Remember that your auras can be crafted into many powerful and useful objects or even more auras!")); // Starter

        AURAS.put(auras[3], new Aura(auras[3], rarity[0], 99_999,
                0, 8, null,
                0, null, 0,
                false, true, false,
                false, false, null,
                "\"Make a better house! Come on, it's not that hard.\"")); // Dirt

        AURAS.put(auras[2], new Aura(auras[2], rarity[0], 99_999,
                0, 5, null,
                0, null, 0,
                false, true, false,
                false, false, null,
                "\"Sorry, noob!\"")); // Noob

        AURAS.put(auras[1], new Aura(auras[1], rarity[0], 99_999,
                0, 4, null,
                0, null, 0,
                false, true, false,
                false, false, null,
                "The second most common aura.")); // Uncommon

        AURAS.put(auras[0], new Aura(auras[0], rarity[0], 99_999,
                0, 2, null,
                0, null, 0,
                false, true, false,
                false, false, null,
                "The most common aura. It can be reused later!")); // Common
    }
    
    static final Map<String, Item> ITEMS = new LinkedHashMap<>();
    static {
        
        // Luck Charm I
        
        Item LuckCharmI = new Item("Luck Charm I", 1000L, 0L, null,
                0.1, 0, 1,
                true, "",
                true, false, false,
                false, false, null,"");
        LuckCharmI.description = """
        The Luck Charm gives you a permanent luck increase, improving your roll outcomes!
        Level 1 gives you a permanent +0,1% luck increase.""";

        ITEMS.put("LuckCharmI", LuckCharmI);
        
        // Luck Charm II
        
        Item LuckCharmII = new Item("Luck Charm II", 50000L, 0L, null,
                0.15, 0, 1,
                PlayerData.itemsInventory.containsKey("LuckCharmI"), "",
                true, false, false,
                false, false, null, "");
        LuckCharmII.requirementMessage = "You must own Luck Charm I to craft this item.";
        LuckCharmII.description = """
        The Luck Charm gives you a permanent luck increase, improving your roll outcomes!
        Level 2 gives you a permanent +0,15% luck increase. Stacks with previous levels!""";
        
        ITEMS.put("LuckCharmII", LuckCharmII);
        
        // Luck Charm III
        
        Item LuckCharmIII = new Item("Luck Charm III", 200000L, 0L, null,
                0.25, 0, 1,
                PlayerData.itemsInventory.containsKey("LuckCharmII"), "",
                true,false, false,
                false, false, null, "");
        LuckCharmIII.requirementMessage = "You must own Luck Charm II to craft this item.";
        LuckCharmIII.description = """
        The Luck Charm gives you a permanent luck increase, improving your roll outcomes!
        Level 3 gives you a permanent +0,25% luck increase. Stacks with previous levels!""";
        
        ITEMS.put("LuckCharmIII", LuckCharmIII);
        
        // Powered Luck Charm
        
        Item PoweredLuckCharm = new Item("Powered Luck Charm", 2500000L, 0L, null,
                0.5, 0, 1,
                PlayerData.itemsInventory.containsKey("LuckCharmIII"), "",
                true, false, false,
                false, false, null, "");
        PoweredLuckCharm.requirementMessage = "You must own Luck Charm III to craft this item.";
        PoweredLuckCharm.description = """
        The Luck Charm gives you a permanent luck increase, improving your roll outcomes!
        Powered Level gives you a permanent +0,5% luck increase. Stacks with previous levels!""";

        ITEMS.put("PoweredLuckCharm", PoweredLuckCharm);

        // Stick

        Item Stick = new Item("Stick", 0L, 15, null,
                0, 0, 99_999,
                true, "",
                false, true, false,
                false, false, null, "");
        Stick.description = "A stick, which probably fell from a dead tree. Might be useful for crafting stuff...";

        ITEMS.put("Stick", Stick);

        // Cloud Sample

        Item CloudSample = new Item("Cloud Sample", 0, 30, null,
                0, 0, 99_999,
                true, "",
                false, true, false,
                false, false, null, "");
        CloudSample.description = "A small portion of a cloud. I wonder how it tastes like.";

        ITEMS.put("CloudSample", CloudSample);

        // Cloud On A Stick

        Item CloudOnAStick = new Item("Cloud On A Stick", 0, 0, new LinkedHashMap<>(),
                0, 0, 1,
                true, "",
                false, false, true,
                false, false, null, "");
        CloudOnAStick.materials.put(Stick.name, 2);
        CloudOnAStick.materials.put(CloudSample.name, 1);
        CloudOnAStick.description = "A cloud attached to a stick! Maybe it can be used as a magic wand, or is it a hidden cotton candy with superpowers?";

        ITEMS.put("CloudOnAStick", CloudOnAStick);

        // Lucky Necklace

        Item LuckyNecklace = new Item("Lucky Necklace", 0, 0, new LinkedHashMap<>(),
                0.15, 0, 1,
                true, "",
                false, false, true,
                false, false, null, "");
        LuckyNecklace.materials.put(CloudSample.name, 2);
        LuckyNecklace.materials.put(LuckCharmI.name, 1);
        LuckyNecklace.description = """
                A small accessory that will improve your luck applied on rolling!
                It gives +0.15% luck while present on the inventory.""";

        ITEMS.put("LuckyNecklace", LuckyNecklace);

        // Multi-Rolling Charm

        Item Multi_RollingCharm = new Item("Multi-Rolling Charm", 150_000, 0, null,
                0, 1, 1,
                !PlayerData.itemsInventory.containsKey("AdvancedMulti_RollingCharm"),  "",
                true, false, false,
                false, false, null, "");
        Multi_RollingCharm.description = """
                This accessory allows you to roll once more per roll!""";

        ITEMS.put("Multi_RollingCharm", Multi_RollingCharm);

        // Advanced Multi-Rolling Charm

        Item AdvancedMulti_RollingCharm = new Item("Advanced Multi-Rolling Charm", 2_000_000_000, 0, null,
                0, 2, 1,
                PlayerData.totalRolls > 50_000, "",
                true, false, false,
                false, false, null, "");
        AdvancedMulti_RollingCharm.requirementMessage = "You must own Multi-Rolling Charm to purchase it.";
        AdvancedMulti_RollingCharm.description = """
                The improved version of the Multi-Rolling Charm.
                It now allows you to roll two more times per roll!""";

        ITEMS.put("AdvancedMulti_RollingCharm", AdvancedMulti_RollingCharm);

        // {====================} ADMIN ITEMS {====================}

        // Overpowered Multi-Rolling Charm

        Item OverpoweredMulti_RollingCharm = new Item("Overpowered Multi-Rolling Charm", 0, 0, null,
                100, 2, 1,
                true, "",
                false, false, false,
                true, false, null, "");
        OverpoweredMulti_RollingCharm.description = """
                An overpowered accessory. It allows you to roll two more times each roll!
                If you have this accessory, you are either privileged or VERY lucky...""";

        ITEMS.put("OverpoweredMulti_RollingCharm", OverpoweredMulti_RollingCharm);
    }

    static final Map<String, Achievement> ACHIEVEMENTS = new LinkedHashMap<>();
    static {
        
        // 10k Rolls

        Achievement Rolls10k = new Achievement("10k Rolls", () -> PlayerData.totalRolls >= 10_000);

        ACHIEVEMENTS.put("Rolls10k", Rolls10k);

        // Enter The Admin Realm

        Achievement EnterTheAdminRealm = new Achievement("Enter The Admin Realm", () -> PlayerData.adminDiscovered);

        ACHIEVEMENTS.put("EnterTheAdminRealm", EnterTheAdminRealm);
    }

    static final Map<String, Biome> BIOMES = new LinkedHashMap<>();
    static {

        // Volcano

        Biome Volcano = new Biome("Volcano", 10_000, 20, true, null);
        Volcano.spawnMessage = MAGMA_RED+"The HEAT burns the world..."+RESET;
        Volcano.endMessage = MAGMA_RED+"The HEAT cools down..."+RESET;

        BIOMES.put("Volcano", Volcano);

        // Sunny

        Biome Sunny = new Biome("Sunny", 5_000, 5, false, new LinkedHashMap<>());
        Sunny.mutations.put("Volcano", 20);
        Sunny.spawnMessage = SUNNY_YELLOW+"The Sun warms your surroundings..."+RESET;
        Sunny.endMessage = SUNNY_YELLOW+"The Sun has stepped away..."+RESET;

        BIOMES.put("Sunny", Sunny);

        // Windy

        Biome Windy = new Biome("Windy", 3_000, 3, false, null);
        Windy.spawnMessage = WINDY_BLUE+"The clouds brings a fresh breeze..."+RESET;
        Windy.endMessage = WINDY_BLUE+"The fresh breeze is gone..."+RESET;

        BIOMES.put("Windy", Windy);
    }

    public static final Map<String, Long> rollPointsReward = new LinkedHashMap<>();
    static {
        rollPointsReward.put(rarity[0], 1L); // Entertaining (1-1k)
        rollPointsReward.put(rarity[1], 50L); // Challenging (1k-10k)
        rollPointsReward.put(rarity[2], 1_000L); // Remarkable (10k-100k)
        rollPointsReward.put(rarity[3], 50_000L); // Difficult (100k-1M)
        rollPointsReward.put(rarity[4], 1_000_000L); // Nightmare (1M-10M)
        rollPointsReward.put(rarity[5], 50_000_000L); // Traumatizing (10M-100M)
        rollPointsReward.put(rarity[6], 1_000_000_000L); // DEDICATED (100M-1B)
        rollPointsReward.put(rarity[7], 5_000_000_000L); // DELUSIONAL (1B-10B)
    }
}