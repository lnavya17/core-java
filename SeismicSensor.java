class SeismicSensor {
    int sensorId; 
	String type; 
	double threshold; 
	int range; 
	String location;
    double magnitude; 
	String network; 
	int battery; 
	double depth; 
	int frequency;
    String owner; 
	boolean triggered;

    SeismicSensor(int sensorId) { 
        this.sensorId = sensorId; 
        System.out.println("ID: " + sensorId);
    }
    SeismicSensor(String type) { 
        this.type = type; 
        System.out.println("Type: " + type);
    }
    SeismicSensor(double threshold) { 
        this.threshold = threshold; 
        System.out.println("Threshold: " + threshold);
    }
    SeismicSensor(int range, String location) { 
        this.range = range; 
        this.location = location; 
        System.out.println("Range: " + range + " | Location: " + location);
    }
    SeismicSensor(double magnitude, String network, int battery) { 
        this.magnitude = magnitude; 
        this.network = network; 
        this.battery = battery; 
        System.out.println("Magnitude: " + magnitude + " | Network: " + network + " | Battery: " + battery);
    }
    SeismicSensor(double depth, int frequency) { 
        this.depth = depth; 
        this.frequency = frequency; 
        System.out.println("Depth: " + depth + " | Freq: " + frequency);
    }
    SeismicSensor(String owner, boolean triggered) { 
        this.owner = owner; 
        this.triggered = triggered; 
        System.out.println("Owner: " + owner + " | Triggered: " + triggered);
    }
}