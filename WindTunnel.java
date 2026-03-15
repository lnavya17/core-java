class WindTunnel {
    int facilityId;
    String fanType;
    double maxAirSpeed;
    int testHours;
    String city;
    double pressure;
    String model;
    int bladeCount;
    double length;
    int power;
    String engineer;
    boolean isOccupied;

    WindTunnel(int facilityId) {
        this.facilityId = facilityId;
        System.out.println("ID: " + facilityId);
    }

    WindTunnel(String fanType) {
        this.fanType = fanType;
        System.out.println("Fan: " + fanType);
    }

    WindTunnel(double maxAirSpeed) {
        this.maxAirSpeed = maxAirSpeed;
        System.out.println("Speed: " + maxAirSpeed);
    }

    WindTunnel(int testHours, String city) {
        this.testHours = testHours;
        this.city = city;
        System.out.println("Hours: " + testHours + " | City: " + city);
    }

    WindTunnel(double pressure, String model, int bladeCount) {
        this.pressure = pressure;
        this.model = model;
        this.bladeCount = bladeCount;
        System.out.println("Pressure: " + pressure + " | Model: " + model + " | Blades: " + bladeCount);
    }

    WindTunnel(double length, int power) {
        this.length = length;
        this.power = power;
        System.out.println("Length: " + length + " | Power: " + power);
    }

    WindTunnel(String engineer, boolean isOccupied) {
        this.engineer = engineer;
        this.isOccupied = isOccupied;
        System.out.println("Eng: " + engineer + " | Occupied: " + isOccupied);
    }
}