class Profile {
    String headline;
    String skills; 
    int connections;
	
	public Profile(String headline, String skills, int connections){
		this.headline = headline;
		this.skills = skills;
		this.connections = connections;
	}

    public void getProfileDetails() {
        System.out.println("Headline: " + headline);
        System.out.println("Top Skills: " + skills);
        System.out.println("Network Size: " + connections + "+ connections");
    }
}