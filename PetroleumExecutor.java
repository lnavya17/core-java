class PetroleumExecutor {
    public static void main(String[] args) {

        Petroleum p = new Petroleum();

        p.add("Crude Oil");
        p.add("Petrol");
        p.add("Diesel");
        p.add("Kerosene");
        p.add("LPG");
        p.add("CNG");
        p.add("Bitumen");
        p.add("Paraffin Wax");
        p.add("Lubricating Oil");
        p.add("Naphtha");

        System.out.println("All Petroleum Products:");
        p.getAll();

        String searchItem = "Diesel";
        int index = p.search(searchItem);
        System.out.println("Index of " + searchItem + " is: " + index);

        System.out.println("Updating product...");
        boolean isUpdated = p.update("Diesel", "High-Speed Diesel");
        System.out.println("Is updated: " + isUpdated);

        System.out.println("After Update:");
        p.getAll();

        System.out.println("Deleting product...");
        boolean isDeleted = p.delete("Bitumen");
        System.out.println("Is deleted: " + isDeleted);

        System.out.println("After Deletion:");
        p.getAll();
    }
}