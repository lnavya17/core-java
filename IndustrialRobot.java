class IndustrialRobot {
    int robotId; 
	String model; 
	double armReach; 
	int payload; 
	String controller;
    double precision; 
	String factory; 
	int axes; 
	double power; 
	int safetyScore;
    String manufacturer; 
	boolean isCalibrated;

    IndustrialRobot(int robotId) 
	{ 
		this.robotId = robotId; 
		System.out.println("ID:" + robotId); 
	}
	
    IndustrialRobot(String model) 
	{ 
		this.model = model; 
		System.out.println("Model:" + model); 
	}
	
    IndustrialRobot(double armReach) 
	{ 
		this.armReach = armReach; 
		System.out.println("Reach:" + armReach); 
	}
	
    IndustrialRobot(int payload, String controller) 
	{ 
		this.payload = payload; 
		this.controller = controller; 
		System.out.println("Payload:" + payload); 
		System.out.println("Controller:"+controller);
	}
	
    IndustrialRobot(double precision, String factory, int axes) 
	{ 
		this.precision = precision; 
		this.factory = factory; 
		this.axes = axes; 
		System.out.println("Precision:"+precision);
		System.out.println("Factory:"+factory);
		System.out.println("Axes:" + axes); 
	}
	
    IndustrialRobot(double power, int safetyScore) 
	{ 
		this.power = power; 
		this.safetyScore = safetyScore; 
		System.out.println("Power:" + power); 
		System.out.println("Safety Score:"+safetyScore);
	}
	
    IndustrialRobot(String manufacturer, boolean isCalibrated) 
	{ 
		this.manufacturer = manufacturer; 
		this.isCalibrated = isCalibrated; 
		System.out.println("Manufacturer:"+manufacturer);
		System.out.println("Calibrated:" + isCalibrated); 
	}
	
}