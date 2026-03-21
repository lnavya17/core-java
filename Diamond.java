class Diamond {
    String stoneName;
    String cutType;
    double carats;
	
	public Diamond(String stoneName, String cutType, double carats){
		this.stoneName = stoneName;
		this.cutType = cutType;
		this.carats = carats;
	}

    public void getDiamondDetails() {
        System.out.println("Diamond Name: " + stoneName);
        System.out.println("Cut Style: " + cutType);
        System.out.println("Weight: " + carats + " carats");
    }
}