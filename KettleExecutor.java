class KettleExecutor {
    public static void main(String[] args) {

        Kettle k = new Kettle();

        k.add("Electric Kettle");
        k.add("Stainless Steel Kettle");
        k.add("Glass Kettle");
        k.add("Whistling Kettle");
        k.add("Cordless Kettle");
        k.add("Travel Kettle");
        k.add("Tea Kettle");
        k.add("Gooseneck Kettle");
        k.add("Copper Kettle");
        k.add("Cast Iron Kettle");

        System.out.println("All Kettle Types:");
        k.getAll();

        String searchItem = "Tea Kettle";
        int index = k.search(searchItem);
        System.out.println("Index of " + searchItem + " is: " + index);

        System.out.println("Updating kettle...");
        boolean isUpdated = k.update("Glass Kettle", "Transparent Glass Kettle");
        System.out.println("Is updated: " + isUpdated);

        System.out.println("After Update:");
        k.getAll();

        System.out.println("Deleting kettle...");
        boolean isDeleted = k.delete("Copper Kettle");
        System.out.println("Is deleted: " + isDeleted);

        System.out.println("After Deletion:");
        k.getAll();
    }
}