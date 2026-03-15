class NeuralInterface {
    int chipId; 
	String version; 
	double latency; 
	int electrodes; 
	String placement;
    double bandwidth; 
	String developer; 
	int channels; 
	double voltage; 
	int frequency;
    String substrate; 
	boolean isPaired;

    NeuralInterface(int chipId) {
        this.chipId = chipId;
        System.out.println("Chip ID: " + chipId);
    }

    NeuralInterface(String version) {
        this.version = version;
        System.out.println("Version: " + version);
    }

    NeuralInterface(double latency) {
        this.latency = latency;
        System.out.println("Latency: " + latency);
    }

    NeuralInterface(int electrodes, String placement) {
        this.electrodes = electrodes;
        this.placement = placement;
        System.out.println("Electrodes: " + electrodes);
        System.out.println("Placement: " + placement);
    }

    NeuralInterface(double bandwidth, String developer, int channels) {
        this.bandwidth = bandwidth;
        this.developer = developer;
        this.channels = channels;
        System.out.println("Bandwidth: " + bandwidth);
        System.out.println("Developer: " + developer);
        System.out.println("Channels: " + channels);
    }

    NeuralInterface(double voltage, int frequency) {
        this.voltage = voltage;
        this.frequency = frequency;
        System.out.println("Voltage: " + voltage);
        System.out.println("Frequency: " + frequency);
    }

    NeuralInterface(String substrate, boolean isPaired) {
        this.substrate = substrate;
        this.isPaired = isPaired;
        System.out.println("Substrate: " + substrate);
        System.out.println("Is Paired: " + isPaired);
    }
}