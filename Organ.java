class Organ {
    String name;
    String system;
    double weightGrams;
    boolean isVital;
    double oxygenRequirement;
    boolean isTransplantable;
    String primaryFunction;
    int tissueTypeCount;
    double bloodFlowRate;
    boolean hasRegeneration;
    String location;
    double sizeCm;
    int vesselCount;
    boolean isHealthy;
    String commonDisease;
    int cellReplacementRate;
    double energyConsumption;
    boolean isSymmetrical;
    String developmentStage;
    int nervesConnected;

    Organ(String name, String system, double weightGrams, boolean isVital, double oxygenRequirement, boolean isTransplantable, String primaryFunction, int tissueTypeCount, double bloodFlowRate, boolean hasRegeneration, String location, double sizeCm, int vesselCount, boolean isHealthy, String commonDisease, int cellReplacementRate, double energyConsumption, boolean isSymmetrical, String developmentStage, int nervesConnected) {
        this.name = name;
        this.system = system;
        this.weightGrams = weightGrams;
        this.isVital = isVital;
        this.oxygenRequirement = oxygenRequirement;
        this.isTransplantable = isTransplantable;
        this.primaryFunction = primaryFunction;
        this.tissueTypeCount = tissueTypeCount;
        this.bloodFlowRate = bloodFlowRate;
        this.hasRegeneration = hasRegeneration;
        this.location = location;
        this.sizeCm = sizeCm;
        this.vesselCount = vesselCount;
        this.isHealthy = isHealthy;
        this.commonDisease = commonDisease;
        this.cellReplacementRate = cellReplacementRate;
        this.energyConsumption = energyConsumption;
        this.isSymmetrical = isSymmetrical;
        this.developmentStage = developmentStage;
        this.nervesConnected = nervesConnected;
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("System: " + system);
        System.out.println("Weight Grams: " + weightGrams);
        System.out.println("Is Vital: " + isVital);
        System.out.println("Oxygen Requirement: " + oxygenRequirement);
        System.out.println("Is Transplantable: " + isTransplantable);
        System.out.println("Primary Function: " + primaryFunction);
        System.out.println("Tissue Type Count: " + tissueTypeCount);
        System.out.println("Blood Flow Rate: " + bloodFlowRate);
        System.out.println("Has Regeneration: " + hasRegeneration);
        System.out.println("Location: " + location);
        System.out.println("Size Cm: " + sizeCm);
        System.out.println("Vessel Count: " + vesselCount);
        System.out.println("Is Healthy: " + isHealthy);
        System.out.println("Common Disease: " + commonDisease);
        System.out.println("Cell Replacement Rate: " + cellReplacementRate);
        System.out.println("Energy Consumption: " + energyConsumption);
        System.out.println("Is Symmetrical: " + isSymmetrical);
        System.out.println("Development Stage: " + developmentStage);
        System.out.println("Nerves Connected: " + nervesConnected);
		System.out.println("----------------------------");
    }
}