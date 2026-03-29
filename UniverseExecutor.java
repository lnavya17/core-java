class UniverseExecutor {
    public static void main(String[] args) {

        Universe u = new Universe();

        u.addGalaxy("Milky Way");
        u.addGalaxy("Andromeda");
        u.addGalaxy("Triangulum");
        u.addGalaxy("Whirlpool");
        u.addGalaxy("Sombrero");
        u.addGalaxy("Pinwheel");
        u.addGalaxy("Cartwheel");
        u.addGalaxy("Black Eye Galaxy");
        u.addGalaxy("Messier 81");
        u.addGalaxy("Messier 82");
        u.addGalaxy("NGC 1300");
        u.addGalaxy("NGC 4993");
        u.addGalaxy("IC 1101");
        u.addGalaxy("Large Magellanic Cloud");
        u.addGalaxy("Small Magellanic Cloud");
        u.addGalaxy("Centaurus A");
        u.addGalaxy("Messier 87");

        System.out.println("All Galaxies:");
        u.getGalaxies();

        int i = 7;
        String galaxy = u.getGalaxyByIndex(i);
        System.out.println("Galaxy at index " + i + " is: " + galaxy);

        String name = "Milky Way";
        int index = u.getIndexByGalaxy(name);
        System.out.println("Index of " + name + " is: " + index);

        System.out.println("Updating galaxy...");
        boolean isUpdated = u.updateGalaxy("Milky Way", "Milky Way Galaxy");
        System.out.println("Is updated: " + isUpdated);

        System.out.println("After Update:");
        u.getGalaxies();

        System.out.println("Deleting galaxy...");
        boolean isDeleted = u.deleteGalaxy("Messier 87");
        System.out.println("Is deleted: " + isDeleted);

        System.out.println("After Deletion:");
        u.getGalaxies();
    }
}