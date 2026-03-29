class StateExecutor {
    public static void main(String[] args) {

        State s = new State();

        s.addHighway("NH44");
        s.addHighway("NH48");
        s.addHighway("NH75");
        s.addHighway("NH66");
        s.addHighway("NH275");
        s.addHighway("NH50");
        s.addHighway("NH367");
        s.addHighway("NH69");
        s.addHighway("NH234");

        System.out.println("All Highways:");
        s.getHighways();

        int i = 3;
        String highway = s.getHighwayByIndex(i);
        System.out.println("Highway at index " + i + " is: " + highway);

        String name = "NH44";
        int index = s.getIndexByHighway(name);
        System.out.println("Index of " + name + " is: " + index);

        System.out.println("Updating highway...");
        boolean isUpdated = s.updateHighway("NH44", "NH44 Express");
        System.out.println("Is updated: " + isUpdated);

        System.out.println("After Update:");
        s.getHighways();

        System.out.println("Deleting highway...");
        boolean isDeleted = s.deleteHighway("NH50");
        System.out.println("Is deleted: " + isDeleted);

        System.out.println("After Deletion:");
        s.getHighways();
    }
}