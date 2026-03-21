class Salon {
    int salonId;
    String salonName;
    String location;
    Service service;
	
	public Salon(int salonId, String salonName, String location, Service service){
		this.salonId = salonId;
		this.salonName = salonName;
		this.location = location;
		this.service = service;
	}

    public void getSalonDetails() {
        System.out.println("Salon ID: " + salonId);
        System.out.println("Name: " + salonName);
        System.out.println("Location: " + location);
        System.out.println("--- Selected Treatment ---");
        this.service.getServiceDetails();
        System.out.println("================================");
    }
}