class Hardware {
    String componentName;
    String brand;
    String specification;
	
	public Hardware(String componentName, String brand, String specification){
		this.componentName = componentName;
		this.brand = brand;
		this.specification = specification;
	}

    public void getHardwareDetails() {
        System.out.println("Component: " + componentName);
        System.out.println("Brand: " + brand);
        System.out.println("Specs: " + specification);
    }
}