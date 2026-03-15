class RocketStage {
    int stageNo;
    String fuel;
    double thrust;
    int burnTime;
    String engine;
    double dryMass;
    String alloy;
    int sensors;
    double pressure;
    int valves;
    String mission;
    boolean separated;

    RocketStage(int stageNo) {
        this.stageNo = stageNo;
        System.out.println("Stage: " + stageNo);
    }

    RocketStage(String fuel) {
        this.fuel = fuel;
        System.out.println("Fuel: " + fuel);
    }

    RocketStage(double thrust) {
        this.thrust = thrust;
        System.out.println("Thrust: " + thrust);
    }

    RocketStage(int burnTime, String engine) {
        this.burnTime = burnTime;
        this.engine = engine;
        System.out.println("Burn Time: " + burnTime + " | Engine: " + engine);
    }

    RocketStage(double dryMass, String alloy, int sensors) {
        this.dryMass = dryMass;
        this.alloy = alloy;
        this.sensors = sensors;
        System.out.println("Mass: " + dryMass + " | Alloy: " + alloy + " | Sensors: " + sensors);
    }

    RocketStage(double pressure, int valves) {
        this.pressure = pressure;
        this.valves = valves;
        System.out.println("Pressure: " + pressure + " | Valves: " + valves);
    }

    RocketStage(String mission, boolean separated) {
        this.mission = mission;
        this.separated = separated;
        System.out.println("Mission: " + mission + " | Separated: " + separated);
    }
}