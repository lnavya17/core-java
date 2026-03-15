class LaserCutter {
    int machineId;
    String gasType;
    double power;
    int pulses;
    String material;
    double precision;
    String factory;
    int nozzleSize;
    double bedArea;
    int lifeHours;
    String tech;
    boolean isEngaged;

    LaserCutter(int machineId) {
        this.machineId = machineId;
        System.out.println("ID: " + machineId);
    }

    LaserCutter(String gasType) {
        this.gasType = gasType;
        System.out.println("Gas: " + gasType);
    }

    LaserCutter(double power) {
        this.power = power;
        System.out.println("Power: " + power);
    }

    LaserCutter(int pulses, String material) {
        this.pulses = pulses;
        this.material = material;
        System.out.println("Pulses: " + pulses + " | Material: " + material);
    }

    LaserCutter(double precision, String factory, int nozzleSize) {
        this.precision = precision;
        this.factory = factory;
        this.nozzleSize = nozzleSize;
        System.out.println("Prec: " + precision + " | Fact: " + factory + " | Nozzle: " + nozzleSize);
    }

    LaserCutter(double bedArea, int lifeHours) {
        this.bedArea = bedArea;
        this.lifeHours = lifeHours;
        System.out.println("Area: " + bedArea + " | Life: " + lifeHours);
    }

    LaserCutter(String tech, boolean isEngaged) {
        this.tech = tech;
        this.isEngaged = isEngaged;
        System.out.println("Tech: " + tech + " | Engaged: " + isEngaged);
    }
}