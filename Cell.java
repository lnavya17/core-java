class Cell {
    String type;
    double diameterMicrons;
    boolean hasNucleus;
    int organelleCount;
    double lifespanDays;
    boolean isProkaryotic;
    String function;
    double atpProduction;
    boolean isDividing;
    int chromosomeCount;
    double waterPercentage;
    String wallMaterial;
    boolean hasMitochondria;
    double rnaConcentration;
    String metabolismType;
    int receptorCount;
    boolean isPlantCell;
    double proteinSynthesisRate;
    String shape;
    boolean motility;

    Cell(String type, double diameterMicrons, boolean hasNucleus, int organelleCount, double lifespanDays, boolean isProkaryotic, String function, double atpProduction, boolean isDividing, int chromosomeCount, double waterPercentage, String wallMaterial, boolean hasMitochondria, double rnaConcentration, String metabolismType, int receptorCount, boolean isPlantCell, double proteinSynthesisRate, String shape, boolean motility) {
        this.type = type;
        this.diameterMicrons = diameterMicrons;
        this.hasNucleus = hasNucleus;
        this.organelleCount = organelleCount;
        this.lifespanDays = lifespanDays;
        this.isProkaryotic = isProkaryotic;
        this.function = function;
        this.atpProduction = atpProduction;
        this.isDividing = isDividing;
        this.chromosomeCount = chromosomeCount;
        this.waterPercentage = waterPercentage;
        this.wallMaterial = wallMaterial;
        this.hasMitochondria = hasMitochondria;
        this.rnaConcentration = rnaConcentration;
        this.metabolismType = metabolismType;
        this.receptorCount = receptorCount;
        this.isPlantCell = isPlantCell;
        this.proteinSynthesisRate = proteinSynthesisRate;
        this.shape = shape;
        this.motility = motility;
    }

    void display() {
        System.out.println("Type: " + type);
        System.out.println("Diameter Microns: " + diameterMicrons);
        System.out.println("Has Nucleus: " + hasNucleus);
        System.out.println("Organelle Count: " + organelleCount);
        System.out.println("Lifespan Days: " + lifespanDays);
        System.out.println("Is Prokaryotic: " + isProkaryotic);
        System.out.println("Function: " + function);
        System.out.println("Atp Production: " + atpProduction);
        System.out.println("Is Dividing: " + isDividing);
        System.out.println("Chromosome Count: " + chromosomeCount);
        System.out.println("Water Percentage: " + waterPercentage);
        System.out.println("Wall Material: " + wallMaterial);
        System.out.println("Has Mitochondria: " + hasMitochondria);
        System.out.println("Rna Concentration: " + rnaConcentration);
        System.out.println("Metabolism Type: " + metabolismType);
        System.out.println("Receptor Count: " + receptorCount);
        System.out.println("Is Plant Cell: " + isPlantCell);
        System.out.println("Protein Synthesis Rate: " + proteinSynthesisRate);
        System.out.println("Shape: " + shape);
        System.out.println("Motility: " + motility);
		System.out.println("------------------------");
    }
}