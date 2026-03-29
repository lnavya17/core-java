class CricBuzExecutor {
    public static void main(String[] buz) {

        CricBuz cric = new CricBuz();

        cric.addTeamName("India");
        cric.addTeamName("Australia");
        cric.addTeamName("England");
        cric.addTeamName("Pakistan");
        cric.addTeamName("New Zealand");
        cric.addTeamName("South Africa");
        cric.addTeamName("Sri Lanka");
        cric.addTeamName("West Indies");

        System.out.println("All Teams:");
        cric.getTeamNames();

        int i = 3;
        String team = cric.getTeamByIndex(i);
        System.out.println("Team at index " + i + " is: " + team);

        String name = "India";
        int index = cric.getIndexByTeam(name);
        System.out.println("Index of " + name + " is: " + index);

        System.out.println("Updating team...");
        boolean isUpdated = cric.updateTeam("India", "Team India");
        System.out.println("Is updated: " + isUpdated);

        System.out.println("After Update:");
        cric.getTeamNames();

        System.out.println("Deleting team...");
        boolean isDeleted = cric.deleteTeam("Pakistan");
        System.out.println("Is deleted: " + isDeleted);

        System.out.println("After Deletion:");
        cric.getTeamNames();
    }
}