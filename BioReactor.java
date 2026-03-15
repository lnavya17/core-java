class BioReactor {
    int tankId; 
	String medium; 
	double phLevel; 
	int rpm; 
	String strain;
    double oxygen; 
	String lab; 
	int probes; 
	double glucose; 
	int hours;
    String supervisor; 
	boolean sterile;

    BioReactor(int tankId) {
        this.tankId = tankId;
        System.out.println("Tank ID: " + tankId);
    }

    BioReactor(String medium) {
        this.medium = medium;
        System.out.println("Medium: " + medium);
    }

    BioReactor(double phLevel) {
        this.phLevel = phLevel;
        System.out.println("PH Level: " + phLevel);
    }

    BioReactor(int rpm, String strain) {
        this.rpm = rpm;
        this.strain = strain;
        System.out.println("RPM: " + rpm);
        System.out.println("Strain: " + strain);
    }

    BioReactor(double oxygen, String lab, int probes) {
        this.oxygen = oxygen;
        this.lab = lab;
        this.probes = probes;
        System.out.println("Oxygen: " + oxygen);
        System.out.println("Lab: " + lab);
        System.out.println("Probes: " + probes);
    }

    BioReactor(double glucose, int hours) {
        this.glucose = glucose;
        this.hours = hours;
        System.out.println("Glucose: " + glucose);
        System.out.println("Hours: " + hours);
    }

    BioReactor(String supervisor, boolean sterile) {
        this.supervisor = supervisor;
        this.sterile = sterile;
        System.out.println("Supervisor: " + supervisor);
        System.out.println("Is Sterile: " + sterile);
    }
}