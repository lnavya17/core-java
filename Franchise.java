class Franchise {
    String ownerName;
    int budgetInMillions;
    String engineSupplier;
	
	public Franchise(String ownerName, int budgetInMillions, String engineSupplier){
		this.ownerName = ownerName;
		this.budgetInMillions = budgetInMillions;
		this.engineSupplier = engineSupplier;
	}

    public void getFranchiseDetails() {
        System.out.println("Franchise Owner: " + ownerName);
        System.out.println("Annual Budget: $" + budgetInMillions + "M");
        System.out.println("Engine Supplier: " + engineSupplier);
        
    }
}