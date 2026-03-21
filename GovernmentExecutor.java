public class GovernmentExecutor {
    public static void main(String[] args) {

        Policy p1 = new Policy("Tech-Inclusion 2026", "IT", 5);
        Government g1 = new Government(4001, "Karnataka", "Party A", p1);
        g1.getGovernmentDetails();
        System.out.println("-------------------------");

        Policy p2 = new Policy("Green City Initiative", "Environment", 10);
        Government g2 = new Government(4002, "Maharashtra", "Party B", p2);
        g2.getGovernmentDetails();
        System.out.println("-------------------------");

        Policy p3 = new Policy("Smart Healthcare", "Healthcare", 8);
        Government g3 = new Government(4003, "Tamil Nadu", "Party C", p3);
        g3.getGovernmentDetails();
        System.out.println("-------------------------");

        Policy p4 = new Policy("Digital Literacy 2.0", "Education", 6);
        Government g4 = new Government(4004, "Kerala", "Party D", p4);
        g4.getGovernmentDetails();
        System.out.println("-------------------------");

        Policy p5 = new Policy("Renewable Energy Grid", "Energy", 15);
        Government g5 = new Government(4005, "Gujarat", "Party A", p5);
        g5.getGovernmentDetails();
        System.out.println("-------------------------");

        Policy p6 = new Policy("Desert Water Management", "Agriculture", 12);
        Government g6 = new Government(4006, "Rajasthan", "Party E", p6);
        g6.getGovernmentDetails();
        System.out.println("-------------------------");

        Policy p7 = new Policy("Bio-Tech Hub", "Healthcare", 7);
        Government g7 = new Government(4007, "Telangana", "Party B", p7);
        g7.getGovernmentDetails();
        System.out.println("-------------------------");

        Policy p8 = new Policy("Mechanized Farming", "Agriculture", 5);
        Government g8 = new Government(4008, "Punjab", "Party F", p8);
        g8.getGovernmentDetails();
        System.out.println("-------------------------");

        Policy p9 = new Policy("MSME Credit Support", "Commerce", 4);
        Government g9 = new Government(4009, "West Bengal", "Party G", p9);
        g9.getGovernmentDetails();
        System.out.println("-------------------------");

        Policy p10 = new Policy("Cyclone Resilience", "Disaster Management", 20);
        Government g10 = new Government(4010, "Odisha", "Party H", p10);
        g10.getGovernmentDetails();
        System.out.println("-------------------------");

        Policy p11 = new Policy("Tea Tourism Policy", "Tourism", 10);
        Government g11 = new Government(4011, "Assam", "Party A", p11);
        g11.getGovernmentDetails();
        System.out.println("-------------------------");

        Policy p12 = new Policy("Zero Plastic Coast", "Environment", 3);
        Government g12 = new Government(4012, "Goa", "Party B", p12);
        g12.getGovernmentDetails();
        System.out.println("-------------------------");

        Policy p13 = new Policy("Olympic Gold Mission", "Sports", 4);
        Government g13 = new Government(4013, "Haryana", "Party A", p13);
        g13.getGovernmentDetails();
        System.out.println("-------------------------");

        Policy p14 = new Policy("Expressway Connectivity", "Infrastructure", 10);
        Government g14 = new Government(4014, "Uttar Pradesh", "Party A", p14);
        g14.getGovernmentDetails();
        System.out.println("-------------------------");

        Policy p15 = new Policy("Village Electrification", "Energy", 6);
        Government g15 = new Government(4015, "Bihar", "Party I", p15);
        g15.getGovernmentDetails();
        System.out.println("-------------------------");

        Policy p16 = new Policy("Tiger Reserve Protection", "Wildlife", 25);
        Government g16 = new Government(4016, "Madhya Pradesh", "Party A", p16);
        g16.getGovernmentDetails();
        System.out.println("-------------------------");

        Policy p17 = new Policy("Organic Farming 3.0", "Agriculture", 15);
        Government g17 = new Government(4017, "Sikkim", "Party J", p17);
        g17.getGovernmentDetails();
        System.out.println("-------------------------");

        Policy p18 = new Policy("Hill Highway Safety", "Infrastructure", 8);
        Government g18 = new Government(4018, "Himachal Pradesh", "Party C", p18);
        g18.getGovernmentDetails();
        System.out.println("-------------------------");

        Policy p19 = new Policy("EV Subsidy Program", "Transport", 5);
        Government g19 = new Government(4019, "Delhi", "Party K", p19);
        g19.getGovernmentDetails();
        System.out.println("-------------------------");

        Policy p20 = new Policy("Port-Led Development", "Shipping", 12);
        Government g20 = new Government(4020, "Andhra Pradesh", "Party L", p20);
        g20.getGovernmentDetails();
        System.out.println("-------------------------");
    }
}