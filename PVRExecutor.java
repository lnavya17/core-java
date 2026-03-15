public class PVRExecutor {
    public static void main(String[] args) {

        PVR p1 = new PVR("PVR Director's Cut, Delhi", 4, 250, true, false, 850.0, "Inception", 60, true, "Cheese, Caramel, Salted", 15000, "Laser 4K", true, 200, "Rajesh Kumar", true, 250, 45.5, "10:00 AM", true);
        PVR p2 = new PVR("PVR Phoenix, Mumbai", 12, 1800, true, true, 450.0, "The Dark Knight", 150, true, "Butter, Peri Peri", 25000, "Digital", true, 500, "Suman Sharma", true, 100, 120.0, "09:00 AM", true);
        PVR p3 = new PVR("PVR Forum, Bangalore", 9, 1200, true, false, 350.0, "Avatar", 120, true, "Cheese, Salted", 18000, "IMAX Laser", true, 400, "Anil Murthy", true, 80, 85.2, "09:30 AM", true);
        PVR p4 = new PVR("PVR Lulu, Kochi", 11, 2000, false, true, 280.0, "RRR", 130, true, "Caramel, Masala", 22000, "4K Xenon", true, 1000, "John Varghese", true, 50, 95.0, "08:30 AM", false);
        PVR p5 = new PVR("PVR Icon, Pune", 6, 950, false, false, 320.0, "Dune", 80, true, "Cheese, Caramel", 12000, "Sony 4K", true, 300, "Megha Deshmukh", true, 150, 40.8, "10:15 AM", true);
        PVR p6 = new PVR("PVR Sangam, Delhi", 2, 400, false, false, 200.0, "Pathaan", 40, false, "Salted", 8000, "Standard Digital", true, 50, "Vikram Singh", true, 20, 15.5, "11:00 AM", false);
        PVR p7 = new PVR("PVR Orion, Bangalore", 6, 1100, true, false, 400.0, "Oppenheimer", 90, true, "Butter, Cheese", 20000, "Christie Laser", true, 600, "Suresh Raina", true, 120, 65.0, "09:45 AM", true);
        PVR p8 = new PVR("PVR Select Citywalk, Delhi", 6, 1000, true, true, 550.0, "Interstellar", 100, true, "Caramel, Cheese, BBQ", 21000, "Laser 4K", true, 450, "Pooja Hegde", true, 200, 75.4, "10:00 AM", true);
        PVR p9 = new PVR("PVR Velachery, Chennai", 5, 800, false, true, 190.0, "Leo", 70, true, "Salted, Peri Peri", 14000, "Barco 4K", true, 250, "Karthik Raja", true, 40, 30.2, "08:00 AM", true);
        PVR p10 = new PVR("PVR Galleria, Hyderabad", 8, 1400, false, false, 250.0, "Baahubali", 110, true, "Butter, Masala", 16000, "Digital Projection", true, 350, "Md. Ali", true, 60, 55.7, "09:00 AM", true);

        p1.display();
        p2.display();
        p3.display();
        p4.display();
        p5.display();
        p6.display();
        p7.display();
        p8.display();
        p9.display();
        p10.display();
    }
}