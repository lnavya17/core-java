class OrbitalSatellite {
    int id; 
	String name; 
	double altitude; 
	int inclination; 
	String agency;
    double velocity; 
	String mission; 
	int sensors; 
	double signalStrength; 
	int batteryLevel;
    String status; 
	boolean isActive;

    OrbitalSatellite(int id) 
	{ 
		this.id = id; 
		System.out.println("ID:" + id); 
	}
	
    OrbitalSatellite(String name) 
	{ 
		this.name = name; 
		System.out.println("Name:" + name); 
	}
	
    OrbitalSatellite(double altitude) 
	{ 
		this.altitude = altitude; 
		System.out.println("Altitude:" + altitude); 
	}
	
    OrbitalSatellite(int inclination, String agency) 
	{ 
		this.inclination = inclination; 
		this.agency = agency; 
		System.out.println("Inclination:" + inclination );
		System.out.println("Agency:" + agency);
	}
	
    OrbitalSatellite(double velocity, String mission, int sensors) 
	{ 
		this.velocity = velocity; 
		this.mission = mission; 
		this.sensors = sensors; 
		System.out.println("Velocity:" + velocity);
		System.out.println("Mission: "+mission);
		System.out.println("Sensors: "+sensors);
	}
	
    OrbitalSatellite(double signalStrength, int batteryLevel) 
	{ 
		this.signalStrength = signalStrength; 
		this.batteryLevel = batteryLevel; 
		System.out.println("Signal:" + signalStrength); 
		System.out.println("Battery Level:"+batteryLevel);
	}
	
    OrbitalSatellite(String status, boolean isActive) 
	{ 
		this.status = status; 
		this.isActive = isActive; 
		System.out.println("Status: "+status);
		System.out.println("Active:" + isActive); 
	}
}