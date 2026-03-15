class Brain {
    double weight;
    int neuronCountBillions;
    String region;
    double oxygenConsumption;
    boolean isConscious;
    int lobeCount;
    String dominantHemisphere;
    double volume;
    int grayMatterPercentage;
    int whiteMatterPercentage;
    double glucoseUsage;
    boolean isSleepState;
    int memoryCapacityPB;
    String ownerSpecies;
    boolean hasPlasticity;
    int synapsisCountTrillions;
    double temperature;
    boolean isHydrated;
    int ProcessingSpeed;
    boolean hasDiseases;

    Brain(double weight, int neuronCountBillions, String region, double oxygenConsumption, boolean isConscious, int lobeCount, String dominantHemisphere, double volume, int grayMatterPercentage, int whiteMatterPercentage, double glucoseUsage, boolean isSleepState, int memoryCapacityPB, String ownerSpecies, boolean hasPlasticity, int synapsisCountTrillions, double temperature, boolean isHydrated, int ProcessingSpeed, boolean hasDiseases) {
        this.weight = weight;
        this.neuronCountBillions = neuronCountBillions;
        this.region = region;
        this.oxygenConsumption = oxygenConsumption;
        this.isConscious = isConscious;
        this.lobeCount = lobeCount;
        this.dominantHemisphere = dominantHemisphere;
        this.volume = volume;
        this.grayMatterPercentage = grayMatterPercentage;
        this.whiteMatterPercentage = whiteMatterPercentage;
        this.glucoseUsage = glucoseUsage;
        this.isSleepState = isSleepState;
        this.memoryCapacityPB = memoryCapacityPB;
        this.ownerSpecies = ownerSpecies;
        this.hasPlasticity = hasPlasticity;
        this.synapsisCountTrillions = synapsisCountTrillions;
        this.temperature = temperature;
        this.isHydrated = isHydrated;
        this.ProcessingSpeed = ProcessingSpeed;
        this.hasDiseases = hasDiseases;
    }

    void display() {
        System.out.println("Weight: " + weight);
        System.out.println("Neuron Count Billions: " + neuronCountBillions);
        System.out.println("Region: " + region);
        System.out.println("Oxygen Consumption: " + oxygenConsumption);
        System.out.println("Is Conscious: " + isConscious);
        System.out.println("Lobe Count: " + lobeCount);
        System.out.println("Dominant Hemisphere: " + dominantHemisphere);
        System.out.println("Volume: " + volume);
        System.out.println("Gray Matter Percentage: " + grayMatterPercentage);
        System.out.println("White Matter Percentage: " + whiteMatterPercentage);
        System.out.println("Glucose Usage: " + glucoseUsage);
        System.out.println("Is Sleep State: " + isSleepState);
        System.out.println("Memory Capacity PB: " + memoryCapacityPB);
        System.out.println("Owner Species: " + ownerSpecies);
        System.out.println("Has Plasticity: " + hasPlasticity);
        System.out.println("Synapsis Count Trillions: " + synapsisCountTrillions);
        System.out.println("Temperature: " + temperature);
        System.out.println("Is Hydrated: " + isHydrated);
        System.out.println("Processing Speed: " + ProcessingSpeed);
        System.out.println("Has Diseases: " + hasDiseases);
		System.out.println("---------------------------------------");
    }
}