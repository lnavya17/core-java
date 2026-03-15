public class DiabetesExecutor {
    public static void main(String[] args) {

        Diabetes d1 = new Diabetes("Type 1", 110.5, true, 10, "Rahul Sharma", true, 6.2, "Humalog", 4, false, "Low Carb", 150, true, "Dr. Mehta", 45, 21.5, false, 3, "City Endocrine", true);
        Diabetes d2 = new Diabetes("Type 2", 145.0, false, 45, "Anita Desai", true, 7.5, "Metformin", 2, true, "Keto", 50, false, "Dr. Gupta", 30, 28.4, false, 6, "HealthFirst Clinic", false);
        Diabetes d3 = new Diabetes("Gestational", 98.2, false, 28, "Sneha Kapoor", false, 5.4, "None", 0, false, "Balanced", 200, false, "Dr. Iyer", 20, 24.1, false, 1, "Motherhood Care", true);
        Diabetes d4 = new Diabetes("Type 1", 180.0, true, 8, "James Wilson", true, 8.1, "Novolog", 5, true, "Standard", 180, true, "Dr. Smith", 60, 19.8, true, 2, "General Hospital", false);
        Diabetes d5 = new Diabetes("Type 2", 120.0, true, 55, "Robert Brown", false, 6.8, "Metformin + Insulin", 3, false, "Mediterranean", 120, true, "Dr. Wilson", 40, 31.2, false, 4, "Wellness Center", true);
        Diabetes d6 = new Diabetes("Type 1", 95.5, true, 15, "Emily Davis", false, 5.9, "Lantus", 1, false, "Vegan", 160, true, "Dr. Miller", 50, 20.5, false, 3, "Children's Health", true);
        Diabetes d7 = new Diabetes("Type 2", 210.0, false, 62, "George Miller", true, 9.4, "Glimepiride", 2, true, "Calorie Restricted", 100, false, "Dr. Adams", 15, 33.5, true, 2, "Senior Care Clinic", false);
        Diabetes d8 = new Diabetes("MODY", 115.0, false, 19, "Zara Khan", true, 6.1, "Sulfonylureas", 1, false, "Low GI", 140, false, "Dr. Ali", 30, 22.0, false, 6, "Genetic Med Center", true);
        Diabetes d9 = new Diabetes("Type 2", 135.5, false, 38, "David Lee", false, 7.1, "Januvia", 1, false, "Intermittent Fasting", 80, true, "Dr. Chen", 45, 27.8, false, 4, "Metro Health", true);
        Diabetes d10 = new Diabetes("Type 1", 105.2, true, 12, "Sophie Martin", true, 6.4, "Fiasp", 4, false, "Low Carb", 130, true, "Dr. Bernard", 35, 20.2, false, 3, "Saint-Luc Hospital", true);

        d1.display();
        d2.display();
        d3.display();
        d4.display();
        d5.display();
        d6.display();
        d7.display();
        d8.display();
        d9.display();
        d10.display();
    }
}