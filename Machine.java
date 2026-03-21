class Machine {
    String machineType;
    String powerSource; 
    int productionRate;
	
	public Machine(String machineType, String powerSource, int productionRate){
		this.machineType = machineType;
		this.powerSource = powerSource;
		this.productionRate = productionRate;
	}

    public void getMachineDetails() {
        System.out.println("Machine Type: " + machineType);
        System.out.println("Power Source: " + powerSource);
        System.out.println("Output Rate: " + productionRate + " units/hr");
    }
}