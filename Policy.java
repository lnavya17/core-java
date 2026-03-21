class Policy {
    String policyName;
    String sector; 
    int validityYears;
	
	public Policy(String policyName, String sector, int validityYears){
		this.policyName = policyName;
		this.sector = sector;
		this.validityYears = validityYears;
	}

    public void getPolicyDetails() {
        System.out.println("Policy Name: " + policyName);
        System.out.println("Sector: " + sector);
        System.out.println("Duration: " + validityYears + " Years");
    }
}