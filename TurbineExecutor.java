class TurbineExecutor {
    public static void main(String[] args) {

        Turbine t = new Turbine();

        t.add("Steam Turbine");
        t.add("Gas Turbine");
        t.add("Wind Turbine");
        t.add("Water Turbine");
        t.add("Hydraulic Turbine");
        t.add("Impulse Turbine");
        t.add("Reaction Turbine");
        t.add("Kaplan Turbine");
        t.add("Francis Turbine");
        t.add("Pelton Wheel Turbine");

        System.out.println("All Turbine Types:");
        t.getAll();

        String searchItem = "Wind Turbine";
        int index = t.search(searchItem);
        System.out.println("Index of " + searchItem + " is: " + index);

        System.out.println("Updating turbine...");
        boolean isUpdated = t.update("Gas Turbine", "Advanced Gas Turbine");
        System.out.println("Is updated: " + isUpdated);

        System.out.println("After Update:");
        t.getAll();

        System.out.println("Deleting turbine...");
        boolean isDeleted = t.delete("Pelton Wheel Turbine");
        System.out.println("Is deleted: " + isDeleted);

        System.out.println("After Deletion:");
        t.getAll();
    }
}