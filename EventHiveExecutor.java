class EventHiveExecutor {
    public static void main(String[] args){

        EventHive eventHive = new EventHive();

        EventHiveUserAccount userOne = new EventHiveUserAccount();
        userOne.setName("Aman");
        userOne.setEmail("aman@gmail.com");
        userOne.setPassword("Aman@123");
        userOne.setConfirmPassword("Aman@123");
        userOne.setPhoneNumber(9000000001L);
        userOne.setEventType("Concert");
        userOne.setNumberOfTickets(2);
        userOne.setEventDate("10-05-2026");

        boolean result = eventHive.createAccount(userOne);
        System.out.println("Is Account Created : " + result);


        EventHiveUserAccount userTwo = new EventHiveUserAccount();
        userTwo.setName("Neha");
        userTwo.setEmail("neha@gmail.com");
        userTwo.setPassword("Neha@123");
        userTwo.setConfirmPassword("Neha@123");
        userTwo.setPhoneNumber(9000000002L);
        userTwo.setEventType("Seminar");
        userTwo.setNumberOfTickets(1);
        userTwo.setEventDate("15-05-2026");

        result = eventHive.createAccount(userTwo);
        System.out.println("Is Account Created : " + result);


        EventHiveUserAccount userThree = new EventHiveUserAccount();
        userThree.setName("Ravi");
        userThree.setEmail("ravi@gmail.com");
        userThree.setPassword("Ravi@123");
        userThree.setConfirmPassword("Ravi@123");
        userThree.setPhoneNumber(9000000003L);
        userThree.setEventType("Workshop");
        userThree.setNumberOfTickets(3);
        userThree.setEventDate("20-05-2026");

        result = eventHive.createAccount(userThree);
        System.out.println("Is Account Created : " + result);


        EventHiveUserAccount userFour = new EventHiveUserAccount();
        userFour.setName("Priya");
        userFour.setEmail("priya@gmail.com");
        userFour.setPassword("Priya@123");
        userFour.setConfirmPassword("Priya@123");
        userFour.setPhoneNumber(9000000004L);
        userFour.setEventType("Conference");
        userFour.setNumberOfTickets(2);
        userFour.setEventDate("25-05-2026");

        result = eventHive.createAccount(userFour);
        System.out.println("Is Account Created : " + result);


        EventHiveUserAccount userFive = new EventHiveUserAccount();
        userFive.setName("Karthik");
        userFive.setEmail("karthik@gmail.com");
        userFive.setPassword("Karthik@123");
        userFive.setConfirmPassword("Karthik@123");
        userFive.setPhoneNumber(9000000005L);
        userFive.setEventType("Festival");
        userFive.setNumberOfTickets(4);
        userFive.setEventDate("30-05-2026");

        result = eventHive.createAccount(userFive);
        System.out.println("Is Account Created : " + result);
		
		EventHiveUserAccount userSix = new EventHiveUserAccount();
		userSix.setName("Sneha");
		userSix.setEmail("sneha@gmail.com");
		userSix.setPassword("Sneha@123");
		userSix.setConfirmPassword("Sneha@123");
		userSix.setPhoneNumber(9000000006L);
		userSix.setEventType("Concert");
		userSix.setNumberOfTickets(2);
		userSix.setEventDate("10-06-2026");

		result = eventHive.createAccount(userSix);
		System.out.println("Is Account Created : " + result);


		EventHiveUserAccount userSeven = new EventHiveUserAccount();
		userSeven.setName("Rahul");
		userSeven.setEmail("rahul@gmail.com");
		userSeven.setPassword("Rahul@123");
		userSeven.setConfirmPassword("Rahul@123");
		userSeven.setPhoneNumber(9000000007L);
		userSeven.setEventType("Sports");
		userSeven.setNumberOfTickets(3);
		userSeven.setEventDate("15-06-2026");

		result = eventHive.createAccount(userSeven);
		System.out.println("Is Account Created : " + result);


		EventHiveUserAccount userEight = new EventHiveUserAccount();
		userEight.setName("Divya");
		userEight.setEmail("divya@gmail.com");
		userEight.setPassword("Divya@123");
		userEight.setConfirmPassword("Divya@123");
		userEight.setPhoneNumber(9000000008L);
		userEight.setEventType("Workshop");
		userEight.setNumberOfTickets(1);
		userEight.setEventDate("20-06-2026");

		result = eventHive.createAccount(userEight);
		System.out.println("Is Account Created : " + result);


		EventHiveUserAccount userNine = new EventHiveUserAccount();
		userNine.setName("Arjun");
		userNine.setEmail("arjun@gmail.com");
		userNine.setPassword("Arjun@123");
		userNine.setConfirmPassword("Arjun@123");
		userNine.setPhoneNumber(9000000009L);
		userNine.setEventType("Seminar");
		userNine.setNumberOfTickets(2);
		userNine.setEventDate("25-06-2026");

		result = eventHive.createAccount(userNine);
		System.out.println("Is Account Created : " + result);


		EventHiveUserAccount userTen = new EventHiveUserAccount();
		userTen.setName("Meena");
		userTen.setEmail("meena@gmail.com");
		userTen.setPassword("Meena@123");
		userTen.setConfirmPassword("Meena@123");
		userTen.setPhoneNumber(9000000010L);
		userTen.setEventType("Festival");
		userTen.setNumberOfTickets(5);
		userTen.setEventDate("01-07-2026");

		result = eventHive.createAccount(userTen);
		System.out.println("Is Account Created : " + result);


		EventHiveUserAccount userEleven = new EventHiveUserAccount();
		userEleven.setName("Suresh");
		userEleven.setEmail("suresh@gmail.com");
		userEleven.setPassword("Suresh@123");
		userEleven.setConfirmPassword("Suresh@123");
		userEleven.setPhoneNumber(9000000011L);
		userEleven.setEventType("Concert");
		userEleven.setNumberOfTickets(2);
		userEleven.setEventDate("05-07-2026");

		result = eventHive.createAccount(userEleven);
		System.out.println("Is Account Created : " + result);


		EventHiveUserAccount userTwelve = new EventHiveUserAccount();
		userTwelve.setName("Lakshmi");
		userTwelve.setEmail("lakshmi@gmail.com");
		userTwelve.setPassword("Lakshmi@123");
		userTwelve.setConfirmPassword("Lakshmi@123");
		userTwelve.setPhoneNumber(9000000012L);
		userTwelve.setEventType("Workshop");
		userTwelve.setNumberOfTickets(3);
		userTwelve.setEventDate("10-07-2026");

		result = eventHive.createAccount(userTwelve);
		System.out.println("Is Account Created : " + result);


		EventHiveUserAccount userThirteen = new EventHiveUserAccount();
		userThirteen.setName("Manoj");
		userThirteen.setEmail("manoj@gmail.com");
		userThirteen.setPassword("Manoj@123");
		userThirteen.setConfirmPassword("Manoj@123");
		userThirteen.setPhoneNumber(9000000013L);
		userThirteen.setEventType("Sports");
		userThirteen.setNumberOfTickets(4);
		userThirteen.setEventDate("15-07-2026");

		result = eventHive.createAccount(userThirteen);
		System.out.println("Is Account Created : " + result);


		EventHiveUserAccount userFourteen = new EventHiveUserAccount();
		userFourteen.setName("Asha");
		userFourteen.setEmail("asha@gmail.com");
		userFourteen.setPassword("Asha@123");
		userFourteen.setConfirmPassword("Asha@123");
		userFourteen.setPhoneNumber(9000000014L);
		userFourteen.setEventType("Seminar");
		userFourteen.setNumberOfTickets(2);
		userFourteen.setEventDate("20-07-2026");

		result = eventHive.createAccount(userFourteen);
		System.out.println("Is Account Created : " + result);


		EventHiveUserAccount userFifteen = new EventHiveUserAccount();
		userFifteen.setName("Deepak");
		userFifteen.setEmail("deepak@gmail.com");
		userFifteen.setPassword("Deepak@123");
		userFifteen.setConfirmPassword("Deepak@123");
		userFifteen.setPhoneNumber(9000000015L);
		userFifteen.setEventType("Festival");
		userFifteen.setNumberOfTickets(6);
		userFifteen.setEventDate("25-07-2026");

		result = eventHive.createAccount(userFifteen);
		System.out.println("Is Account Created : " + result);


		EventHiveUserAccount userSixteen = new EventHiveUserAccount();
		userSixteen.setName("Nisha");
		userSixteen.setEmail("nisha@gmail.com");
		userSixteen.setPassword("Nisha@123");
		userSixteen.setConfirmPassword("Nisha@123");
		userSixteen.setPhoneNumber(9000000016L);
		userSixteen.setEventType("Concert");
		userSixteen.setNumberOfTickets(1);
		userSixteen.setEventDate("30-07-2026");

		result = eventHive.createAccount(userSixteen);
		System.out.println("Is Account Created : " + result);


		EventHiveUserAccount userSeventeen = new EventHiveUserAccount();
		userSeventeen.setName("Ramesh");
		userSeventeen.setEmail("ramesh@gmail.com");
		userSeventeen.setPassword("Ramesh@123");
		userSeventeen.setConfirmPassword("Ramesh@123");
		userSeventeen.setPhoneNumber(9000000017L);
		userSeventeen.setEventType("Workshop");
		userSeventeen.setNumberOfTickets(3);
		userSeventeen.setEventDate("05-08-2026");

		result = eventHive.createAccount(userSeventeen);
		System.out.println("Is Account Created : " + result);


		EventHiveUserAccount userEighteen = new EventHiveUserAccount();
		userEighteen.setName("Kavya");
		userEighteen.setEmail("kavya@gmail.com");
		userEighteen.setPassword("Kavya@123");
		userEighteen.setConfirmPassword("Kavya@123");
		userEighteen.setPhoneNumber(9000000018L);
		userEighteen.setEventType("Seminar");
		userEighteen.setNumberOfTickets(2);
		userEighteen.setEventDate("10-08-2026");

		result = eventHive.createAccount(userEighteen);
		System.out.println("Is Account Created : " + result);


		EventHiveUserAccount userNineteen = new EventHiveUserAccount();
		userNineteen.setName("Arvind");
		userNineteen.setEmail("arvind@gmail.com");
		userNineteen.setPassword("Arvind@123");
		userNineteen.setConfirmPassword("Arvind@123");
		userNineteen.setPhoneNumber(9000000019L);
		userNineteen.setEventType("Sports");
		userNineteen.setNumberOfTickets(4);
		userNineteen.setEventDate("15-08-2026");

		result = eventHive.createAccount(userNineteen);
		System.out.println("Is Account Created : " + result);
		
        eventHive.getUserInfo();
    }
}