class Toxic {
    String substanceName;
    String chemicalFormula;
    double toxicityLevel;
    String hazardClass;
    boolean isFlammable;
    double boilingPoint;
    double meltingPoint;
    String stateOfMatter;
    boolean isRadioactive;
    String antidote;
    double lethalDose50;
    String odor;
    String color;
    boolean isWaterSoluble;
    double phLevel;
    String manufacturer;
    int safetyRating;
    String disposalMethod;
    double molecularWeight;
    boolean isCarcinogenic;

    Toxic(String substanceName, String chemicalFormula, double toxicityLevel, String hazardClass, boolean isFlammable, double boilingPoint, double meltingPoint, String stateOfMatter, boolean isRadioactive, String antidote, double lethalDose50, String odor, String color, boolean isWaterSoluble, double phLevel, String manufacturer, int safetyRating, String disposalMethod, double molecularWeight, boolean isCarcinogenic) {
        this.substanceName = substanceName;
        this.chemicalFormula = chemicalFormula;
        this.toxicityLevel = toxicityLevel;
        this.hazardClass = hazardClass;
        this.isFlammable = isFlammable;
        this.boilingPoint = boilingPoint;
        this.meltingPoint = meltingPoint;
        this.stateOfMatter = stateOfMatter;
        this.isRadioactive = isRadioactive;
        this.antidote = antidote;
        this.lethalDose50 = lethalDose50;
        this.odor = odor;
        this.color = color;
        this.isWaterSoluble = isWaterSoluble;
        this.phLevel = phLevel;
        this.manufacturer = manufacturer;
        this.safetyRating = safetyRating;
        this.disposalMethod = disposalMethod;
        this.molecularWeight = molecularWeight;
        this.isCarcinogenic = isCarcinogenic;
    }

    void display() {
        System.out.println("Substance Name: " + substanceName);
        System.out.println("Chemical Formula: " + chemicalFormula);
        System.out.println("Toxicity Level: " + toxicityLevel);
        System.out.println("Hazard Class: " + hazardClass);
        System.out.println("Is Flammable: " + isFlammable);
        System.out.println("Boiling Point: " + boilingPoint);
        System.out.println("Melting Point: " + meltingPoint);
        System.out.println("State Of Matter: " + stateOfMatter);
        System.out.println("Is Radioactive: " + isRadioactive);
        System.out.println("Antidote: " + antidote);
        System.out.println("Lethal Dose 50: " + lethalDose50);
        System.out.println("Odor: " + odor);
        System.out.println("Color: " + color);
        System.out.println("Is Water Soluble: " + isWaterSoluble);
        System.out.println("PH Level: " + phLevel);
        System.out.println("Manufacturer: " + manufacturer);
        System.out.println("Safety Rating: " + safetyRating);
        System.out.println("Disposal Method: " + disposalMethod);
        System.out.println("Molecular Weight: " + molecularWeight);
        System.out.println("Is Carcinogenic: " + isCarcinogenic);
		System.out.println("----------------------------");
    }
}