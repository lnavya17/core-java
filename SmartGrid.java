class SmartGrid {
    int gridId; 
	String region; 
	double load; 
	int solarIn; 
	String status;
    double efficiency; 
	String utility; 
	int nodes; 
	double voltage; 
	int frequency;
    String manager; 
	boolean blackout;

    SmartGrid(int gridId) { 
        this.gridId = gridId; 
        System.out.println("Grid ID: " + gridId);
    }
    SmartGrid(String region) { 
        this.region = region; 
        System.out.println("Region: " + region);
    }
    SmartGrid(double load) { 
        this.load = load; 
        System.out.println("Load: " + load);
    }
    SmartGrid(int solarIn, String status) { 
        this.solarIn = solarIn; this.status = status; 
        System.out.println("Solar In: " + solarIn + " | Status: " + status);
    }
    SmartGrid(double efficiency, String utility, int nodes) { 
        this.efficiency = efficiency; this.utility = utility; this.nodes = nodes; 
        System.out.println("Efficiency: " + efficiency + " | Utility: " + utility + " | Nodes: " + nodes);
    }
    SmartGrid(double voltage, int frequency) { 
        this.voltage = voltage; this.frequency = frequency; 
        System.out.println("Voltage: " + voltage + " | Frequency: " + frequency);
    }
    SmartGrid(String manager, boolean blackout) { 
        this.manager = manager; this.blackout = blackout; 
        System.out.println("Manager: " + manager + " | Blackout: " + blackout);
    }
}