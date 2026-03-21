public class TourismExecutor {
    public static void main(String[] args) {

        Package p1 = new Package("Coorg, Karnataka", 3, 12500.0);
        TourismAngadi t1 = new TourismAngadi(8801, "Rahul Dravid", "Flight", p1);
        t1.getTourismDetails();
        System.out.println("-------------------------");

        Package p2 = new Package("Varanasi, UP", 5, 8000.0);
        TourismAngadi t2 = new TourismAngadi(8802, "Anjali Sharma", "Train", p2);
        t2.getTourismDetails();
        System.out.println("-------------------------");

        Package p3 = new Package("Gokarna, Karnataka", 2, 4500.0);
        TourismAngadi t3 = new TourismAngadi(8803, "Sneha Hegde", "Bus", p3);
        t3.getTourismDetails();
        System.out.println("-------------------------");

        Package p4 = new Package("Goa", 4, 15000.0);
        TourismAngadi t4 = new TourismAngadi(8804, "Michael Scott", "Flight", p4);
        t4.getTourismDetails();
        System.out.println("-------------------------");

        Package p5 = new Package("Leh-Ladakh", 7, 35000.0);
        TourismAngadi t5 = new TourismAngadi(8805, "Vikram Singh", "Flight", p5);
        t5.getTourismDetails();
        System.out.println("-------------------------");

        Package p6 = new Package("Ooty, Tamil Nadu", 3, 7500.0);
        TourismAngadi t6 = new TourismAngadi(8806, "Priya Mani", "Train", p6);
        t6.getTourismDetails();
        System.out.println("-------------------------");

        Package p7 = new Package("Mysuru, Karnataka", 2, 3200.0);
        TourismAngadi t7 = new TourismAngadi(8807, "John Doe", "Bus", p7);
        t7.getTourismDetails();
        System.out.println("-------------------------");

        Package p8 = new Package("Andaman Islands", 6, 45000.0);
        TourismAngadi t8 = new TourismAngadi(8808, "Suresh Raina", "Flight", p8);
        t8.getTourismDetails();
        System.out.println("-------------------------");

        Package p9 = new Package("Rann of Kutch", 4, 18000.0);
        TourismAngadi t9 = new TourismAngadi(8809, "Amitabh B.", "Flight", p9);
        t9.getTourismDetails();
        System.out.println("-------------------------");

        Package p10 = new Package("Munnar, Kerala", 4, 14000.0);
        TourismAngadi t10 = new TourismAngadi(8810, "Deepika P.", "Flight", p10);
        t10.getTourismDetails();
        System.out.println("-------------------------");

        Package p11 = new Package("Switzerland", 10, 150000.0);
        TourismAngadi t11 = new TourismAngadi(8811, "Virat K.", "Flight", p11);
        t11.getTourismDetails();
        System.out.println("-------------------------");

        Package p12 = new Package("Shimla, HP", 5, 11000.0);
        TourismAngadi t12 = new TourismAngadi(8812, "Kavita Rao", "Train", p12);
        t12.getTourismDetails();
        System.out.println("-------------------------");

        Package p13 = new Package("Pondicherry", 3, 6000.0);
        TourismAngadi t13 = new TourismAngadi(8813, "Rohan Das", "Bus", p13);
        t13.getTourismDetails();
        System.out.println("-------------------------");

        Package p14 = new Package("Sydney, Australia", 8, 120000.0);
        TourismAngadi t14 = new TourismAngadi(8814, "Steve Smith", "Flight", p14);
        t14.getTourismDetails();
        System.out.println("-------------------------");

        Package p15 = new Package("Alleppey, Kerala", 4, 9500.0);
        TourismAngadi t15 = new TourismAngadi(8815, "Meera Nair", "Train", p15);
        t15.getTourismDetails();
        System.out.println("-------------------------");

        Package p16 = new Package("Gotham City", 3, 50000.0);
        TourismAngadi t16 = new TourismAngadi(8816, "Bruce Wayne", "Flight", p16);
        t16.getTourismDetails();
        System.out.println("-------------------------");

        Package p17 = new Package("Shirdi, Maharashtra", 2, 4000.0);
        TourismAngadi t17 = new TourismAngadi(8817, "Lata M.", "Train", p17);
        t17.getTourismDetails();
        System.out.println("-------------------------");

        Package p18 = new Package("Mars (Boca Chica)", 365, 1000000.0);
        TourismAngadi t18 = new TourismAngadi(8818, "Elon Musk", "Flight", p18);
        t18.getTourismDetails();
        System.out.println("-------------------------");

        Package p19 = new Package("ISS Orbit", 15, 500000.0);
        TourismAngadi t19 = new TourismAngadi(8819, "Sunita Williams", "Flight", p19);
        t19.getTourismDetails();
        System.out.println("-------------------------");

        Package p20 = new Package("Nandi Hills", 1, 1200.0);
        TourismAngadi t20 = new TourismAngadi(8820, "Local Traveler", "Bus", p20);
        t20.getTourismDetails();
        System.out.println("-------------------------");
    }
}