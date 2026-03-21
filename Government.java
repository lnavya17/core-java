class Government {
    int governmentId;
    String state;
    String partyInPower;
    Policy policy;
	
	public Government(int governmentId, String state, String partyInPower, Policy policy){
		this.governmentId = governmentId;
		this.state = state;
		this.partyInPower = partyInPower;
		this.policy = policy;
	}

    public void getGovernmentDetails() {
        System.out.println("Gov ID: " + governmentId);
        System.out.println("State/Region: " + state);
        System.out.println("Lead Party: " + partyInPower);
        System.out.println("--- Active Policy Framework ---");
        this.policy.getPolicyDetails();
        System.out.println("================================");
    }
}