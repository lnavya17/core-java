class Factory {
    int factoryCode;
    String factoryName;
    String city;
    Machine machine;

    public void getFactoryDetails() {
        System.out.println("Factory Code: " + factoryCode);
        System.out.println("Factory Name: " + factoryName);
        System.out.println("Location: " + city);
        System.out.println("--- Active Machine Stats ---");
        this.machine.getMachineDetails();
        System.out.println("================================");
    }
}