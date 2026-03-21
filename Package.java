class Package {
    String destination;
    int durationInDays;
    double costPerPerson;
	
	public Package(String destination, int durationInDays, double costPerPerson){
		this.destination = destination;
		this.durationInDays = durationInDays;
		this.costPerPerson = costPerPerson;
	}
	
    public void getPackageDetails() {
        System.out.println("Destination: " + destination);
        System.out.println("Duration: " + durationInDays + " Days / " + (durationInDays - 1) + " Nights");
        System.out.println("Package Cost: ₹" + costPerPerson);
    }
}