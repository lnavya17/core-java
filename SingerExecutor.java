class SingerExecutor {
    public static void main(String[] args) {

        Singer s = new Singer();

        s.add("Arijit Singh");
        s.add("Shreya Ghoshal");
        s.add("Sonu Nigam");
        s.add("Lata Mangeshkar");
        s.add("Kishore Kumar");
        s.add("Neha Kakkar");
        s.add("Atif Aslam");
        s.add("Armaan Malik");
        s.add("Sunidhi Chauhan");
        s.add("KK");

        System.out.println("All Singers:");
        s.getAll();

        String searchItem = "Sonu Nigam";
        int index = s.search(searchItem);
        System.out.println("Index of " + searchItem + " is: " + index);

        System.out.println("Updating singer...");
        boolean isUpdated = s.update("KK", "Krishnakumar Kunnath");
        System.out.println("Is updated: " + isUpdated);

        System.out.println("After Update:");
        s.getAll();

        System.out.println("Deleting singer...");
        boolean isDeleted = s.delete("Neha Kakkar");
        System.out.println("Is deleted: " + isDeleted);

        System.out.println("After Deletion:");
        s.getAll();
    }
}