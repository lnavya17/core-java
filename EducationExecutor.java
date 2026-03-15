public class EducationExecutor {
    public static void main(String[] args) {

        Education e1 = new Education("B.S.", "Computer Science", "Stanford University", 4, 56000.0, false, 120, "Undergraduate", 3.8, true, "USA", 500, 4.0, "English", true, 220000, "2024-06-15", true, 98.5, 2500);
        Education e2 = new Education("MBA", "Business Analytics", "Wharton School", 2, 80000.0, false, 60, "Graduate", 3.9, true, "USA", 200, 9.0, "English", true, 100000, "2025-05-20", true, 99.2, 1200);
        Education e3 = new Education("B.A.", "Philosophy", "Oxford University", 3, 35000.0, false, 180, "Undergraduate", 3.7, true, "UK", 150, 15.0, "English", true, 350000, "2023-07-10", true, 97.8, 1800);
        Education e4 = new Education("M.S.", "Data Science", "Coursera (IBM)", 1, 5000.0, true, 30, "Graduate", 3.6, false, "Online", 0, 85.0, "English", false, 50000, "2024-12-01", false, 82.0, 50);
        Education e5 = new Education("MBBS", "Medicine", "AIIMS Delhi", 5, 2000.0, false, 250, "Undergraduate", 3.9, true, "India", 1000, 0.01, "English", true, 15000, "2027-03-30", true, 95.0, 800);
        Education e6 = new Education("B.Des.", "Graphic Design", "RISD", 4, 54000.0, false, 125, "Undergraduate", 3.5, true, "USA", 80, 20.0, "English", true, 30000, "2024-05-15", true, 91.5, 400);
        Education e7 = new Education("Ph.D.", "Quantum Physics", "MIT", 6, 0.0, false, 72, "Doctorate", 4.0, true, "USA", 50, 7.0, "English", true, 140000, "2028-08-20", false, 99.8, 1000);
        Education e8 = new Education("Associate Degree", "Culinary Arts", "Le Cordon Bleu", 2, 25000.0, false, 60, "Vocational", 3.4, true, "France", 10, 45.0, "French/English", true, 20000, "2023-11-15", false, 88.0, 150);
        Education e9 = new Education("M.A.", "International Relations", "ANU", 2, 30000.0, false, 96, "Graduate", 3.6, true, "Australia", 40, 30.0, "English", true, 110000, "2024-12-10", true, 90.0, 600);
        Education e10 = new Education("B.Eng.", "Robotics", "TUM", 4, 500.0, false, 240, "Undergraduate", 3.7, true, "Germany", 300, 18.0, "German", true, 180000, "2025-09-01", true, 94.0, 950);

        e1.display();
        e2.display();
        e3.display();
        e4.display();
        e5.display();
        e6.display();
        e7.display();
        e8.display();
        e9.display();
        e10.display();
    }
}