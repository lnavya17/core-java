class Machine {
    String machineType;
    String powerSource; 
    int productionRate;

    public void getMachineDetails() {
        System.out.println("Machine Type: " + machineType);
        System.out.println("Power Source: " + powerSource);
        System.out.println("Output Rate: " + productionRate + " units/hr");
    }
}