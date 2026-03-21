public class TrainExecutor {
    public static void main(String[] args) {
		
		Bogey b1 = new Bogey("AC First Class",18);
        Train t1 = new Train(101, "Rajdhani Express",b1 );
        /*t1.trainNum = 101;
        t1.trainName = "Rajdhani Express";
        Bogey b1 = new Bogey();
        b1.bogeyType = "AC First Class";
        b1.capacity = 18;
        t1.bogey = b1;*/
        t1.getTrainDetails();
        System.out.println("-------------------------");
		
		Bogey b2 = new Bogey("AC Chair Car",72);
        Train t2 = new Train(102,"Shatabdi Express",b2);
        t2.getTrainDetails();
        System.out.println("-------------------------");

        Bogey b3 = new Bogey("Sleeper", 80);
		Train t3 = new Train(103, "Duronto Express", b3);
		t3.getTrainDetails();
		System.out.println("-------------------------");

		Bogey b4 = new Bogey("3-Tier AC", 78);
		Train t4 = new Train(104, "Garib Rath", b4);
		t4.getTrainDetails();
		System.out.println("-------------------------");

		Bogey b5 = new Bogey("Executive Class", 52);
		Train t5 = new Train(105, "Vande Bharat", b5);
		t5.getTrainDetails();
		System.out.println("-------------------------");

		Bogey b6 = new Bogey("Smart Coach", 56);
		Train t6 = new Train(106, "Tejas Express", b6);
		t6.getTrainDetails();
		System.out.println("-------------------------");

		Bogey b7 = new Bogey("Hostess Service", 60);
		Train t7 = new Train(107, "Gatiman Express", b7);
		t7.getTrainDetails();
		System.out.println("-------------------------");

		Bogey b8 = new Bogey("AC 3-Tier", 64);
		Train t8 = new Train(108, "Humsafar Express", b8);
		t8.getTrainDetails();
		System.out.println("-------------------------");

		Bogey b9 = new Bogey("General Unreserved", 100);
		Train t9 = new Train(109, "Sampark Kranti", b9);
		t9.getTrainDetails();
		System.out.println("-------------------------");

		Bogey b10 = new Bogey("Dining Car", 32);
		Train t10 = new Train(110, "Deccan Queen", b10);
		t10.getTrainDetails();
		System.out.println("-------------------------");

		Bogey b11 = new Bogey("Upper Deck", 120);
		Train t11 = new Train(111, "Double Decker", b11);
		t11.getTrainDetails();
		System.out.println("-------------------------");

		Bogey b12 = new Bogey("Double AC Chair Car", 104);
		Train t12 = new Train(112, "Uday Express", b12);
		t12.getTrainDetails();
		System.out.println("-------------------------");

		Bogey b13 = new Bogey("Second Seating", 108);
		Train t13 = new Train(113, "Jan Shatabdi", b13);
		t13.getTrainDetails();
		System.out.println("-------------------------");

		Bogey b14 = new Bogey("Long Distance Sleeper", 72);
		Train t14 = new Train(114, "Vivek Express", b14);
		t14.getTrainDetails();
		System.out.println("-------------------------");

		Bogey b15 = new Bogey("General Only", 110);
		Train t15 = new Train(115, "Antyodaya Express", b15);
		t15.getTrainDetails();
		System.out.println("-------------------------");

		Bogey b16 = new Bogey("Modern Sleeper", 72);
		Train t16 = new Train(116, "Mahamana Express", b16);
		t16.getTrainDetails();
		System.out.println("-------------------------");

		Bogey b17 = new Bogey("Sleeper Class", 80);
		Train t17 = new Train(117, "Pawan Express", b17);
		t17.getTrainDetails();
		System.out.println("-------------------------");

		Bogey b18 = new Bogey("Pantry Car", 15);
		Train t18 = new Train(118, "Goa Express", b18);
		t18.getTrainDetails();
		System.out.println("-------------------------");

		Bogey b19 = new Bogey("AC 2-Tier", 48);
		Train t19 = new Train(119, "Island Express", b19);
		t19.getTrainDetails();
		System.out.println("-------------------------");

		Bogey b20 = new Bogey("First Class Sleeper", 24);
		Train t20 = new Train(120, "Tamil Nadu Express", b20);
		t20.getTrainDetails();
		System.out.println("-------------------------");
    }
}