class TreeExecutor {
    public static void main(String[] args) {

        Tree t = new Tree();

        t.add("Neem");
        t.add("Mango");
        t.add("Banyan");
        t.add("Peepal");
        t.add("Coconut");
        t.add("Palm");
        t.add("Oak");
        t.add("Pine");
        t.add("Teak");
        t.add("Cherry");

        System.out.println("All Trees:");
        t.getAll();

        String searchItem = "Banyan";
        int index = t.search(searchItem);
        System.out.println("Index of " + searchItem + " is: " + index);

        System.out.println("Updating tree...");
        boolean isUpdated = t.update("Cherry", "Cherry Blossom");
        System.out.println("Is updated: " + isUpdated);

        System.out.println("After Update:");
        t.getAll();

        System.out.println("Deleting tree...");
        boolean isDeleted = t.delete("Palm");
        System.out.println("Is deleted: " + isDeleted);

        System.out.println("After Deletion:");
        t.getAll();
    }
}