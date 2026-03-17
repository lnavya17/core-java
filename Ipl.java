class Ipl {
    int teamId;
    String teamName;
    String homeGround;
    Player player;

    public void getIplDetails() {
        System.out.println("Team ID: " + teamId);
        System.out.println("Team Name: " + teamName);
        System.out.println("Home Ground: " + homeGround);
        System.out.println("--- Star Player Details ---");
        this.player.getPlayerDetails();
        System.out.println("================================");
    }
}