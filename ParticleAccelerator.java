class ParticleAccelerator {
    int tunnelId; 
	String target; 
	double magnetism; 
	int beamEnergy; 
	String location;
    double beamWidth; 
	String sensorType; 
	int magnets; 
	double vacuum; 
	int staff;
    String experiment; 
	boolean isRunning;

    ParticleAccelerator(int tunnelId) {
        this.tunnelId = tunnelId;
        System.out.println("Tunnel ID: " + tunnelId);
    }

    ParticleAccelerator(String target) {
        this.target = target;
        System.out.println("Target: " + target);
    }

    ParticleAccelerator(double magnetism) {
        this.magnetism = magnetism;
        System.out.println("Magnetism: " + magnetism);
    }

    ParticleAccelerator(int beamEnergy, String location) {
        this.beamEnergy = beamEnergy;
        this.location = location;
        System.out.println("Beam Energy: " + beamEnergy);
        System.out.println("Location: " + location);
    }

    ParticleAccelerator(double beamWidth, String sensorType, int magnets) {
        this.beamWidth = beamWidth;
        this.sensorType = sensorType;
        this.magnets = magnets;
        System.out.println("Beam Width: " + beamWidth);
        System.out.println("Sensor Type: " + sensorType);
        System.out.println("Magnets: " + magnets);
    }

    ParticleAccelerator(double vacuum, int staff) {
        this.vacuum = vacuum;
        this.staff = staff;
        System.out.println("Vacuum: " + vacuum);
        System.out.println("Staff: " + staff);
    }

    ParticleAccelerator(String experiment, boolean isRunning) {
        this.experiment = experiment;
        this.isRunning = isRunning;
        System.out.println("Experiment: " + experiment);
        System.out.println("Is Running: " + isRunning);
    }
}