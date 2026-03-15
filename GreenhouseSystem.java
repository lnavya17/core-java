class GreenhouseSystem {
    int zoneId; 
	String plantType; 
	double humidity; 
	int lightHours; 
	String nutrientMix;
    double temperature; 
	String waterSource; 
	int fanCount; 
	double co2Level; 
	int harvestDays;
    String technician; 
	boolean irrigationOn;

    GreenhouseSystem(int zoneId) 
	{ 
		this.zoneId = zoneId; 
		System.out.println("Zone:" + zoneId); 
	}
	
    GreenhouseSystem(String plantType) 
	{ 
		this.plantType = plantType; 
		System.out.println("Plant:" + plantType); 
	}
	
    GreenhouseSystem(double humidity) 
	{ 
		this.humidity = humidity; 
		System.out.println("Humidity:" + humidity); 
	}
	
    GreenhouseSystem(int lightHours, String nutrientMix) 
	{ 
		this.lightHours = lightHours; 
		this.nutrientMix = nutrientMix; 
		System.out.println("Light:" + lightHours);
		System.out.println("Nutrient mix: "+nutrientMix);
	}
	
    GreenhouseSystem(double temperature, String waterSource, int fanCount) 
	{ 
		this.temperature = temperature; 
		this.waterSource = waterSource; 
		this.fanCount = fanCount; 
		System.out.println("Temp:" + temperature);
		System.out.println("Water Source:"+waterSource);
		System.out.println("Fan Count:"+fanCount);
	}
	
    GreenhouseSystem(double co2Level, int harvestDays) 
	{ 
		this.co2Level = co2Level; 
		this.harvestDays = harvestDays; 
		System.out.println("CO2:" + co2Level);
		System.out.println("Harvest Days:"+harvestDays);
	}
	
    GreenhouseSystem(String technician, boolean irrigationOn) 
	{ 
		this.technician = technician; 
		this.irrigationOn = irrigationOn; 
		System.out.println("Technician: "+technician);
		System.out.println("Irrigation:" + irrigationOn); 
	}
}