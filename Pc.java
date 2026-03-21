class Pc {
    int pcSerialNumber;
    String pcModel;
    String cabinetType;
    Hardware hardware;
	
	public Pc(int pcSerialNumber, String pcModel, String cabinetType, Hardware hardware){
		this.pcSerialNumber = pcSerialNumber;
		this.pcModel = pcModel;
		this.cabinetType = cabinetType;
		this.hardware = hardware;
	}

    public void getPcDetails() {
        System.out.println("PC Serial: " + pcSerialNumber);
        System.out.println("Model: " + pcModel);
        System.out.println("Chassis: " + cabinetType);
        System.out.println("--- Internal Hardware ---");
        this.hardware.getHardwareDetails();
        System.out.println("================================");
    }
}