public class SalonExecutor {
    public static void main(String[] args) {

        Service sr1 = new Service("Haircut", 45, 500.0);
        Salon s1 = new Salon(701, "Naturals", "Indiranagar", sr1);
        s1.getSalonDetails();
        System.out.println("-------------------------");

        Service sr2 = new Service("Facial", 60, 1500.0);
        Salon s2 = new Salon(702, "Green Trends", "Koramangala", sr2);
        s2.getSalonDetails();
        System.out.println("-------------------------");

        Service sr3 = new Service("Pedicure", 40, 800.0);
        Salon s3 = new Salon(703, "Lakme Salon", "Jayanagar", sr3);
        s3.getSalonDetails();
        System.out.println("-------------------------");

        Service sr4 = new Service("Hair Coloring", 120, 3500.0);
        Salon s4 = new Salon(704, "Bounce", "Lavelle Road", sr4);
        s4.getSalonDetails();
        System.out.println("-------------------------");

        Service sr5 = new Service("Waxing", 30, 600.0);
        Salon s5 = new Salon(705, "YLG", "HSR Layout", sr5);
        s5.getSalonDetails();
        System.out.println("-------------------------");

        Service sr6 = new Service("Full Body Massage", 90, 2500.0);
        Salon s6 = new Salon(706, "Bodycraft", "Whitefield", sr6);
        s6.getSalonDetails();
        System.out.println("-------------------------");

        Service sr7 = new Service("Beard Trim", 20, 300.0);
        Salon s7 = new Salon(707, "Toni & Guy", "MG Road", sr7);
        s7.getSalonDetails();
        System.out.println("-------------------------");

        Service sr8 = new Service("Hair Spa", 60, 1800.0);
        Salon s8 = new Salon(708, "BBlunt", "Sadashivnagar", sr8);
        s8.getSalonDetails();
        System.out.println("-------------------------");

        Service sr9 = new Service("Manicure", 45, 750.0);
        Salon s9 = new Salon(709, "Enrich Salon", "Bannerghatta", sr9);
        s9.getSalonDetails();
        System.out.println("-------------------------");

        Service sr10 = new Service("Hair Straightening", 180, 5000.0);
        Salon s10 = new Salon(710, "Jawed Habib", "Malleshwaram", sr10);
        s10.getSalonDetails();
        System.out.println("-------------------------");

        Service sr11 = new Service("Shave", 15, 150.0);
        Salon s11 = new Salon(711, "The Barber Shop", "Frazer Town", sr11);
        s11.getSalonDetails();
        System.out.println("-------------------------");

        Service sr12 = new Service("Threadings", 10, 50.0);
        Salon s12 = new Salon(712, "Style n Smile", "BTM Layout", sr12);
        s12.getSalonDetails();
        System.out.println("-------------------------");

        Service sr13 = new Service("De-tan Pack", 25, 450.0);
        Salon s13 = new Salon(713, "Urban Spa", "Kammanahalli", sr13);
        s13.getSalonDetails();
        System.out.println("-------------------------");

        Service sr14 = new Service("Head Massage", 30, 400.0);
        Salon s14 = new Salon(714, "Cuts & Curves", "Electronic City", sr14);
        s14.getSalonDetails();
        System.out.println("-------------------------");

        Service sr15 = new Service("Bridal Makeup", 150, 10000.0);
        Salon s15 = new Salon(715, "Glow Studio", "Basavanagudi", sr15);
        s15.getSalonDetails();
        System.out.println("-------------------------");

        Service sr16 = new Service("Keratin Treatment", 120, 4500.0);
        Salon s16 = new Salon(716, "Fame Salon", "Rajajinagar", sr16);
        s16.getSalonDetails();
        System.out.println("-------------------------");

        Service sr17 = new Service("Nail Art", 50, 1200.0);
        Salon s17 = new Salon(717, "Mirror Mirror", "Ulsoor", sr17);
        s17.getSalonDetails();
        System.out.println("-------------------------");

        Service sr18 = new Service("Royal Shave", 45, 2000.0);
        Salon s18 = new Salon(718, "Truefitt & Hill", "Cunningham Road", sr18);
        s18.getSalonDetails();
        System.out.println("-------------------------");

        Service sr19 = new Service("Blow Dry", 30, 550.0);
        Salon s19 = new Salon(719, "Scissors Sound", "Kalyan Nagar", sr19);
        s19.getSalonDetails();
        System.out.println("-------------------------");

        Service sr20 = new Service("Cleanup", 35, 900.0);
        Salon s20 = new Salon(720, "Fab Styles", "Hebbal", sr20);
        s20.getSalonDetails();
        System.out.println("-------------------------");
    }
}