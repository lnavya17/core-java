class CylinderExecutor {
    public static void main(String[] args) {

        Cylinder c = new Cylinder();

        c.add("Gas Cylinder");
        c.add("Hydraulic Cylinder");
        c.add("Pneumatic Cylinder");
        c.add("Engine Cylinder");
        c.add("Steel Cylinder");
        c.add("Aluminum Cylinder");
        c.add("LPG Cylinder");
        c.add("Oxygen Cylinder");
        c.add("Nitrogen Cylinder");
        c.add("CO2 Cylinder");

        System.out.println("All Cylinder Items:");
        c.getAll();

        String searchVal = "LPG Cylinder";
        int index = c.search(searchVal);
        System.out.println("Index of " + searchVal + " is: " + index);

        System.out.println("Updating item...");
        boolean isUpdated = c.update("LPG Cylinder", "Domestic LPG Cylinder");
        System.out.println("Is updated: " + isUpdated);

        System.out.println("After Update:");
        c.getAll();

        System.out.println("Deleting item...");
        boolean isDeleted = c.delete("CO2 Cylinder");
        System.out.println("Is deleted: " + isDeleted);

        System.out.println("After Deletion:");
        c.getAll();
    }
}