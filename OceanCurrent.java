class OceanCurrent {
    int flowId; 
	String name; 
	double avgDepth; 
	int speed; 
	String region;
    double salinity; 
	String ocean; 
	int buoyCount; 
	double temp; 
	int sensors;
    String monitor; 
	boolean affectsClimate;

    OceanCurrent(int flowId) {
        this.flowId = flowId;
        System.out.println("ID: " + flowId);
    }

    OceanCurrent(String name) {
        this.name = name;
        System.out.println("Name: " + name);
    }

    OceanCurrent(double avgDepth) {
        this.avgDepth = avgDepth;
        System.out.println("Depth: " + avgDepth);
    }

    OceanCurrent(int speed, String region) {
        this.speed = speed;
        this.region = region;
        System.out.println("Speed: " + speed);
        System.out.println("Region: " + region);
    }

    OceanCurrent(double salinity, String ocean, int buoyCount) {
        this.salinity = salinity;
        this.ocean = ocean;
        this.buoyCount = buoyCount;
        System.out.println("Salinity: " + salinity);
        System.out.println("Ocean: " + ocean);
        System.out.println("Buoy Count: " + buoyCount);
    }

    OceanCurrent(double temp, int sensors) {
        this.temp = temp;
        this.sensors = sensors;
        System.out.println("Temp: " + temp);
        System.out.println("Sensors: " + sensors);
    }

    OceanCurrent(String monitor, boolean affectsClimate) {
        this.monitor = monitor;
        this.affectsClimate = affectsClimate;
        System.out.println("Monitor: " + monitor);
        System.out.println("Climate Effect: " + affectsClimate);
    }
}