class RCBExecutor {
    public static void main(String[] args) {

        RCB r = new RCB();

        r.addPlayer("Virat Kohli");
        r.addPlayer("Faf du Plessis");
        r.addPlayer("Glenn Maxwell");
        r.addPlayer("Rajat Patidar");
        r.addPlayer("Dinesh Karthik");
        r.addPlayer("Mohammed Siraj");
        r.addPlayer("Harshal Patel");
        r.addPlayer("Wanindu Hasaranga");
        r.addPlayer("Josh Hazlewood");
        r.addPlayer("Shahbaz Ahmed");
        r.addPlayer("Anuj Rawat");
        r.addPlayer("Mahipal Lomror");
        r.addPlayer("Karn Sharma");
        r.addPlayer("Suyash Prabhudessai");
        r.addPlayer("Finn Allen");

        System.out.println("All Players:");
        r.getPlayers();

        int i = 2;
        String player = r.getPlayerByIndex(i);
        System.out.println("Player at index " + i + " is: " + player);

        String name = "Virat Kohli";
        int index = r.getIndexByPlayer(name);
        System.out.println("Index of " + name + " is: " + index);

        System.out.println("Updating player...");
        boolean isUpdated = r.updatePlayer("Virat Kohli", "Virat Kohli (Captain)");
        System.out.println("Is updated: " + isUpdated);

        System.out.println("After Update:");
        r.getPlayers();

        System.out.println("Deleting player...");
        boolean isDeleted = r.deletePlayer("Finn Allen");
        System.out.println("Is deleted: " + isDeleted);

        System.out.println("After Deletion:");
        r.getPlayers();
    }
}