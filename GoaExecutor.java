class GoaExecutor {
    public static void main(String[] args) {

        Goa g = new Goa();

        g.addBeach("Baga Beach");
        g.addBeach("Calangute Beach");
        g.addBeach("Anjuna Beach");
        g.addBeach("Vagator Beach");
        g.addBeach("Colva Beach");
        g.addBeach("Candolim Beach");
        g.addBeach("Palolem Beach");
        g.addBeach("Morjim Beach");
        g.addBeach("Arambol Beach");
        g.addBeach("Agonda Beach");
        g.addBeach("Butterfly Beach");
        g.addBeach("Cavelossim Beach");
        g.addBeach("Benaulim Beach");
        g.addBeach("Sinquerim Beach");
        g.addBeach("Ashwem Beach");
        g.addBeach("Mandrem Beach");
        g.addBeach("Querim Beach");
        g.addBeach("Betalbatim Beach");
        g.addBeach("Majorda Beach");

        System.out.println("All Beaches:");
        g.getBeaches();

        int i = 5;
        String beach = g.getBeachByIndex(i);
        System.out.println("Beach at index " + i + " is: " + beach);

        String name = "Baga Beach";
        int index = g.getIndexByBeach(name);
        System.out.println("Index of " + name + " is: " + index);

        System.out.println("Updating beach...");
        boolean isUpdated = g.updateBeach("Baga Beach", "Baga Beach (North Goa)");
        System.out.println("Is updated: " + isUpdated);

        System.out.println("After Update:");
        g.getBeaches();

        System.out.println("Deleting beach...");
        boolean isDeleted = g.deleteBeach("Morjim Beach");
        System.out.println("Is deleted: " + isDeleted);

        System.out.println("After Deletion:");
        g.getBeaches();
    }
}