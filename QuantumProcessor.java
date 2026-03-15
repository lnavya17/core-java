class QuantumProcessor {
    int chipId; 
	String architecture; 
	double errorRate; 
	int qubitCount; 
	String coolingMethod;
    double operatingTemp; 
	String foundry; 
	int gateDepth; 
	double coherenceTime; 
	int voltage;
    String substrate; 
	boolean isSuperconducting;

    QuantumProcessor(int chipId){ 
		this.chipId = chipId; 
		System.out.println("Chip ID: " + chipId); 
	}
	
    QuantumProcessor(String architecture){ 
		this.architecture = architecture; 
		System.out.println("Architecture: " + architecture); 
	}
	
    QuantumProcessor(double errorRate){ 
		this.errorRate = errorRate;
		System.out.println("Error Rate: " + errorRate); 
	}
	
    QuantumProcessor(int qubitCount, String coolingMethod){ 
		this.qubitCount = qubitCount; 
		this.coolingMethod = coolingMethod; 
		System.out.println("Qubit Count: " + qubitCount); 
		System.out.println("Cooling : "+coolingMethod);
	}
	
    QuantumProcessor(double operatingTemp, String foundry, int gateDepth){ 
		this.operatingTemp = operatingTemp; 
		this.foundry = foundry; 
		this.gateDepth = gateDepth; 
		System.out.println("Foundry: " + foundry); 
		System.out.println("Operating Temperature: "+operatingTemp);
		System.out.println("Gate Depth: "+gateDepth);
	}
    QuantumProcessor(double coherenceTime, int voltage){ 
		this.coherenceTime = coherenceTime; 
		this.voltage = voltage; 
		System.out.println("Coherence: " + coherenceTime);
		System.out.println("Voltage: "+voltage);
	}
	
    QuantumProcessor(String substrate, boolean isSuperconducting){ 
		this.substrate = substrate; 
		this.isSuperconducting = isSuperconducting; 
		System.out.println("Superconducting: " + isSuperconducting);
		System.out.println("Substrate: "+substrate);
	}
}