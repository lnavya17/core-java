public class OfficeExecutor {
    public static void main(String[] args) {

        Office o1 = new Office("Skyline Tower", 42, 5500.0, 80, true, "New York", 15000.0, 100, true, "Verizon", 5, true, "Alice Vance", 24, 1200.0, true, "SafeGuard", 8, true, "Slate Gray");
        Office o2 = new Office("Tech Park", 2, 2500.0, 40, true, "San Francisco", 8500.0, 50, true, "Comcast", 3, true, "Bob Miller", 12, 600.0, false, "Securitas", 2, true, "Ocean Blue");
        Office o3 = new Office("Green Plaza", 5, 1200.0, 15, false, "Austin", 3200.0, 20, true, "AT&T", 1, false, "Charlie Day", 6, 350.0, false, "Local Patrol", 3, false, "Beige");
        Office o4 = new Office("Cyber Hub", 10, 10000.0, 150, true, "Bangalore", 12000.0, 200, true, "ACT Fiber", 10, true, "Deepika R.", 40, 2500.0, true, "G4S", 12, true, "Modern White");
        Office o5 = new Office("Old Town Suites", 1, 800.0, 8, false, "London", 4500.0, 10, false, "BT", 1, false, "Edward Holt", 4, 150.0, false, "NightWatch", 0, false, "Classic Oak");
        Office o6 = new Office("Marina Bay Sands", 15, 4000.0, 60, true, "Singapore", 18000.0, 75, true, "Singtel", 4, true, "Fiona Lim", 18, 900.0, true, "Certis", 10, true, "Silver");
        Office o7 = new Office("Innovation Lab", 3, 3300.0, 45, true, "Berlin", 5500.0, 55, true, "Telekom", 2, true, "Gustav Koch", 10, 500.0, true, "Berlin Protect", 4, true, "Industrial Black");
        Office o8 = new Office("Sunrise Loft", 7, 1500.0, 20, true, "Sydney", 4000.0, 25, true, "Telstra", 2, true, "Hannah Abbott", 30, 400.0, false, "SecureOne", 2, true, "Sunset Orange");
        Office o9 = new Office("Pinnacle Point", 28, 7000.0, 100, true, "Dubai", 22000.0, 120, true, "Etisalat", 6, true, "Ibrahim K.", 50, 3000.0, true, "Shield Services", 15, false, "Gold/Cream");
        Office o10 = new Office("Co-Work Collective", 4, 2000.0, 35, true, "Seattle", 2800.0, 40, true, "CenturyLink", 3, false, "Jack Frost", 8, 450.0, false, "CCTV Pro", 3, true, "Neon Green");

        o1.display();
        o2.display();
        o3.display();
        o4.display();
        o5.display();
        o6.display();
        o7.display();
        o8.display();
        o9.display();
        o10.display();
    }
}