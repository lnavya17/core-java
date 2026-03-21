class Player {
    String playerName;
    String role; 
    int jerseyNumber;
	
	public Player(String playerName, String role, int jerseyNumber){
		this.playerName = playerName;
		this.role = role;
		this.jerseyNumber = jerseyNumber;
	}

    public void getPlayerDetails() {
        System.out.println("Player Name: " + playerName);
        System.out.println("Role: " + role);
        System.out.println("Jersey Number: " + jerseyNumber);
    }
}