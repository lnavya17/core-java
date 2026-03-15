class CyberPhysicalSystem {
    int sysId; 
	String firmware; 
	double dataRate; 
	int nodeDensity; 
	String protocol;
    double efficiency; 
	String vendor; 
	int sensors; 
	double reliability; 
	int lifetime;
    String application; 
	boolean redundant;

    CyberPhysicalSystem(int sysId) {
        this.sysId = sysId;
        System.out.println("System ID: " + sysId);
    }

    CyberPhysicalSystem(String firmware) {
        this.firmware = firmware;
        System.out.println("Firmware: " + firmware);
    }

    CyberPhysicalSystem(double dataRate) {
        this.dataRate = dataRate;
        System.out.println("Data Rate: " + dataRate);
    }

    CyberPhysicalSystem(int nodeDensity, String protocol) {
        this.nodeDensity = nodeDensity;
        this.protocol = protocol;
        System.out.println("Node Density: " + nodeDensity);
        System.out.println("Protocol: " + protocol);
    }

    CyberPhysicalSystem(double efficiency, String vendor, int sensors) {
        this.efficiency = efficiency;
        this.vendor = vendor;
        this.sensors = sensors;
        System.out.println("Efficiency: " + efficiency);
        System.out.println("Vendor: " + vendor);
        System.out.println("Sensors: " + sensors);
    }

    CyberPhysicalSystem(double reliability, int lifetime) {
        this.reliability = reliability;
        this.lifetime = lifetime;
        System.out.println("Reliability: " + reliability);
        System.out.println("Lifetime: " + lifetime);
    }

    CyberPhysicalSystem(String application, boolean redundant) {
        this.application = application;
        this.redundant = redundant;
        System.out.println("Application: " + application);
        System.out.println("Redundant: " + redundant);
    }
}