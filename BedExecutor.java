class BedExecutor {
    public static void main(String[] args) {

        Bed b = new Bed();

        b.add("Single Bed");
        b.add("Double Bed");
        b.add("Queen Size Bed");
        b.add("King Size Bed");
        b.add("Bunk Bed");
        b.add("Sofa Bed");
        b.add("Folding Bed");
        b.add("Adjustable Bed");
        b.add("Platform Bed");
        b.add("Canopy Bed");

        System.out.println("All Bed Types:");
        b.getAll();

        String searchItem = "Queen Size Bed";
        int index = b.search(searchItem);
        System.out.println("Index of " + searchItem + " is: " + index);

        System.out.println("Updating bed...");
        boolean isUpdated = b.update("Sofa Bed", "Modern Sofa Bed");
        System.out.println("Is updated: " + isUpdated);

        System.out.println("After Update:");
        b.getAll();

        System.out.println("Deleting bed...");
        boolean isDeleted = b.delete("Bunk Bed");
        System.out.println("Is deleted: " + isDeleted);

        System.out.println("After Deletion:");
        b.getAll();
    }
}