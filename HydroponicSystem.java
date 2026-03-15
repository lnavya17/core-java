class HydroponicSystem {
    int trayId;
    String method;
    double ecLevel;
    int cycles;
    String lightType;
    double waterTemp;
    String reservoir;
    int pumpCount;
    double ph;
    int sensors;
    String grower;
    boolean lightsOn;

    HydroponicSystem(int trayId) {
        this.trayId = trayId;
        System.out.println("ID: " + trayId);
    }

    HydroponicSystem(String method) {
        this.method = method;
        System.out.println("Method: " + method);
    }

    HydroponicSystem(double ecLevel) {
        this.ecLevel = ecLevel;
        System.out.println("EC: " + ecLevel);
    }

    HydroponicSystem(int cycles, String lightType) {
        this.cycles = cycles;
        this.lightType = lightType;
        System.out.println("Cycles: " + cycles + " | Light: " + lightType);
    }

    HydroponicSystem(double waterTemp, String reservoir, int pumpCount) {
        this.waterTemp = waterTemp;
        this.reservoir = reservoir;
        this.pumpCount = pumpCount;
        System.out.println("Temp: " + waterTemp + " | Reservoir: " + reservoir + " | Pumps: " + pumpCount);
    }

    HydroponicSystem(double ph, int sensors) {
        this.ph = ph;
        this.sensors = sensors;
        System.out.println("PH: " + ph + " | Sensors: " + sensors);
    }

    HydroponicSystem(String grower, boolean lightsOn) {
        this.grower = grower;
        this.lightsOn = lightsOn;
        System.out.println("Grower: " + grower + " | Lights: " + lightsOn);
    }
}