class Pc {
    int pcSerialNumber;
    String pcModel;
    String cabinetType;
    Hardware hardware;

    public void getPcDetails() {
        System.out.println("PC Serial: " + pcSerialNumber);
        System.out.println("Model: " + pcModel);
        System.out.println("Chassis: " + cabinetType);
        System.out.println("--- Internal Hardware ---");
        this.hardware.getHardwareDetails();
        System.out.println("================================");
    }
}