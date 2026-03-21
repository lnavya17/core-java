class Factory {
    int factoryCode;
    String factoryName;
    String city;
    Machine machine;
	
	public Factory(int factoryCode, String factoryName, String city, Machine machine){
		this.factoryCode = factoryCode;
		this.factoryName = factoryName;
		this.city = city;
		this.machine = machine;
	}

    public void getFactoryDetails() {
        System.out.println("Factory Code: " + factoryCode);
        System.out.println("Factory Name: " + factoryName);
        System.out.println("Location: " + city);
        System.out.println("--- Active Machine Stats ---");
        this.machine.getMachineDetails();
        System.out.println("================================");
    }
}