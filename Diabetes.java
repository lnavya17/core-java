class Diabetes {
    String type;
    double glucoseLevel;
    boolean isInsulinDependent;
    int ageAtDiagnosis;
    String patientName;
    boolean isHereditary;
    double a1cLevel;
    String medication;
    int dosePerDay;
    boolean hasComplications;
    String dietPlan;
    int dailyCarbLimit;
    boolean usesSensor;
    String doctorName;
    int exerciseMinutesDaily;
    double bmi;
    boolean hasEyeDamage;
    int checkupFrequencyMonths;
    String clinicName;
    boolean isControlled;

    Diabetes(String type, double glucoseLevel, boolean isInsulinDependent, int ageAtDiagnosis, String patientName, boolean isHereditary, double a1cLevel, String medication, int dosePerDay, boolean hasComplications, String dietPlan, int dailyCarbLimit, boolean usesSensor, String doctorName, int exerciseMinutesDaily, double bmi, boolean hasEyeDamage, int checkupFrequencyMonths, String clinicName, boolean isControlled) {
        this.type = type;
        this.glucoseLevel = glucoseLevel;
        this.isInsulinDependent = isInsulinDependent;
        this.ageAtDiagnosis = ageAtDiagnosis;
        this.patientName = patientName;
        this.isHereditary = isHereditary;
        this.a1cLevel = a1cLevel;
        this.medication = medication;
        this.dosePerDay = dosePerDay;
        this.hasComplications = hasComplications;
        this.dietPlan = dietPlan;
        this.dailyCarbLimit = dailyCarbLimit;
        this.usesSensor = usesSensor;
        this.doctorName = doctorName;
        this.exerciseMinutesDaily = exerciseMinutesDaily;
        this.bmi = bmi;
        this.hasEyeDamage = hasEyeDamage;
        this.checkupFrequencyMonths = checkupFrequencyMonths;
        this.clinicName = clinicName;
        this.isControlled = isControlled;
    }

    void display() {
        System.out.println("Type: " + type);
        System.out.println("Glucose Level: " + glucoseLevel);
        System.out.println("Is Insulin Dependent: " + isInsulinDependent);
        System.out.println("Age At Diagnosis: " + ageAtDiagnosis);
        System.out.println("Patient Name: " + patientName);
        System.out.println("Is Hereditary: " + isHereditary);
        System.out.println("A1c Level: " + a1cLevel);
        System.out.println("Medication: " + medication);
        System.out.println("Dose Per Day: " + dosePerDay);
        System.out.println("Has Complications: " + hasComplications);
        System.out.println("Diet Plan: " + dietPlan);
        System.out.println("Daily Carb Limit: " + dailyCarbLimit);
        System.out.println("Uses Sensor: " + usesSensor);
        System.out.println("Doctor Name: " + doctorName);
        System.out.println("Exercise Minutes Daily: " + exerciseMinutesDaily);
        System.out.println("BMI: " + bmi);
        System.out.println("Has Eye Damage: " + hasEyeDamage);
        System.out.println("Checkup Frequency Months: " + checkupFrequencyMonths);
        System.out.println("Clinic Name: " + clinicName);
        System.out.println("Is Controlled: " + isControlled);
		System.out.println("-----------------------");
    }
}