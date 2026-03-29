class SteelExecutor {
    public static void main(String[] args) {

        Steel s = new Steel();

        s.add("Carbon Steel");
        s.add("Alloy Steel");
        s.add("Stainless Steel");
        s.add("Tool Steel");
        s.add("Mild Steel");
        s.add("High Speed Steel");
        s.add("Spring Steel");
        s.add("Galvanized Steel");
        s.add("Structural Steel");
        s.add("Cast Steel");

        System.out.println("All Steel Types:");
        s.getAll();

        String searchItem = "Stainless Steel";
        int index = s.search(searchItem);
        System.out.println("Index of " + searchItem + " is: " + index);

        System.out.println("Updating steel type...");
        boolean isUpdated = s.update("Mild Steel", "Low Carbon Steel");
        System.out.println("Is updated: " + isUpdated);

        System.out.println("After Update:");
        s.getAll();

        System.out.println("Deleting steel type...");
        boolean isDeleted = s.delete("Cast Steel");
        System.out.println("Is deleted: " + isDeleted);

        System.out.println("After Deletion:");
        s.getAll();
    }
}