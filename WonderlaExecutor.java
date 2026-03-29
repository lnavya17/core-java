class WonderlaExecutor {
    public static void main(String[] wonder) {

        Wonderla wonderla = new Wonderla();

        wonderla.addGame("Boomerang");
        wonderla.addGame("Harakiri");
        wonderla.addGame("Water Pendulum");
        wonderla.addGame("Banded Kraits");
        wonderla.addGame("Twisters");
        wonderla.addGame("Wavy and Vertical Fall");
        wonderla.addGame("Fun Racers");
        wonderla.addGame("Uphill Racers");
        wonderla.addGame("Wave Pool 1 (Main)");
        wonderla.addGame("Wave Pool 2 (Kids)");
        wonderla.addGame("Lazy River");
        wonderla.addGame("Jungle Lagoon");
        wonderla.addGame("Play Pools");
        wonderla.addGame("Water Tree-House");
        wonderla.addGame("Rain Disco");
        wonderla.addGame("Miniature Slides");
        wonderla.addGame("Vertical Fun Spray");
        wonderla.addGame("Toddler Pool");
        wonderla.addGame("Fun Zone Fountains");
        wonderla.addGame("Bucket Splasher");

        System.out.println("All Games:");
        wonderla.getGames();

        int i = 10;
        String game = wonderla.getGameByIndex(i);
        System.out.println("Game at index " + i + " is: " + game);

        String name = "Rain Disco";
        int index = wonderla.getIndexByGame(name);
        System.out.println("Index of " + name + " is: " + index);

        System.out.println("Updating game...");
        boolean isUpdated = wonderla.updateGame("Rain Disco", "Rain Disco Deluxe");
        System.out.println("Is updated: " + isUpdated);

        System.out.println("After Update:");
        wonderla.getGames();

        System.out.println("Deleting game...");
        boolean isDeleted = wonderla.deleteGame("Boomerang");
        System.out.println("Is deleted: " + isDeleted);

        System.out.println("After Deletion:");
        wonderla.getGames();
    }
}