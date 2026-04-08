class ShopNestExecutor {
    public static void main(String[] args){

        ShopNest shopNest = new ShopNest();

        ShopNestUserAccount userOne = new ShopNestUserAccount();
        userOne.setUsername("KiranK");
        userOne.setEmail("kiran@gmail.com");
        userOne.setPassword("Kiran@123");
        userOne.setConfirmPassword("Kiran@123");
        userOne.setPhoneNumber(8123456789L);
        userOne.setAddress("Indiranagar");
        userOne.setCity("Bangalore");
        userOne.setPincode(560038);

        boolean result = shopNest.createAccount(userOne);
        System.out.println("Is Account Created : " + result);


        ShopNestUserAccount userTwo = new ShopNestUserAccount();
        userTwo.setUsername("MeghaS");
        userTwo.setEmail("megha@gmail.com");
        userTwo.setPassword("Megha@123");
        userTwo.setConfirmPassword("Megha@123");
        userTwo.setPhoneNumber(8234567890L);
        userTwo.setAddress("Jayanagar");
        userTwo.setCity("Bangalore");
        userTwo.setPincode(560041);

        result = shopNest.createAccount(userTwo);
        System.out.println("Is Account Created : " + result);


        ShopNestUserAccount userThree = new ShopNestUserAccount();
        userThree.setUsername("VikramR");
        userThree.setEmail("vikram@gmail.com");
        userThree.setPassword("Vikram@123");
        userThree.setConfirmPassword("Vikram@123");
        userThree.setPhoneNumber(8345678901L);
        userThree.setAddress("Gokulam");
        userThree.setCity("Mysore");
        userThree.setPincode(570002);

        result = shopNest.createAccount(userThree);
        System.out.println("Is Account Created : " + result);


        ShopNestUserAccount userFour = new ShopNestUserAccount();
        userFour.setUsername("PoojaP");
        userFour.setEmail("pooja@gmail.com");
        userFour.setPassword("Pooja@123");
        userFour.setConfirmPassword("Pooja@123");
        userFour.setPhoneNumber(8456789012L);
        userFour.setAddress("Keshwapur");
        userFour.setCity("Hubli");
        userFour.setPincode(580023);

        result = shopNest.createAccount(userFour);
        System.out.println("Is Account Created : " + result);


        ShopNestUserAccount userFive = new ShopNestUserAccount();
        userFive.setUsername("RohitS");
        userFive.setEmail("rohit@gmail.com");
        userFive.setPassword("Rohit@123");
        userFive.setConfirmPassword("Rohit@123");
        userFive.setPhoneNumber(8567890123L);
        userFive.setAddress("Ashok Nagar");
        userFive.setCity("Mangalore");
        userFive.setPincode(575001);

        result = shopNest.createAccount(userFive);
        System.out.println("Is Account Created : " + result);
		
		ShopNestUserAccount userSix = new ShopNestUserAccount();
		userSix.setUsername("SnehaR");
		userSix.setEmail("sneha@gmail.com");
		userSix.setPassword("Sneha@123");
		userSix.setConfirmPassword("Sneha@123");
		userSix.setPhoneNumber(8567890124L);
		userSix.setAddress("BTM Layout");
		userSix.setCity("Bangalore");
		userSix.setPincode(560076);

		result = shopNest.createAccount(userSix);
		System.out.println("Is Account Created : " + result);


		ShopNestUserAccount userSeven = new ShopNestUserAccount();
		userSeven.setUsername("KiranK");
		userSeven.setEmail("kiran@gmail.com");
		userSeven.setPassword("Kiran@123");
		userSeven.setConfirmPassword("Kiran@123");
		userSeven.setPhoneNumber(8567890125L);
		userSeven.setAddress("Indiranagar");
		userSeven.setCity("Bangalore");
		userSeven.setPincode(560038);

		result = shopNest.createAccount(userSeven);
		System.out.println("Is Account Created : " + result);


		ShopNestUserAccount userEight = new ShopNestUserAccount();
		userEight.setUsername("DivyaN");
		userEight.setEmail("divya@gmail.com");
		userEight.setPassword("Divya@123");
		userEight.setConfirmPassword("Divya@123");
		userEight.setPhoneNumber(8567890126L);
		userEight.setAddress("Whitefield");
		userEight.setCity("Bangalore");
		userEight.setPincode(560066);

		result = shopNest.createAccount(userEight);
		System.out.println("Is Account Created : " + result);


		ShopNestUserAccount userNine = new ShopNestUserAccount();
		userNine.setUsername("VikramT");
		userNine.setEmail("vikram@gmail.com");
		userNine.setPassword("Vikram@123");
		userNine.setConfirmPassword("Vikram@123");
		userNine.setPhoneNumber(8567890127L);
		userNine.setAddress("Yelahanka");
		userNine.setCity("Bangalore");
		userNine.setPincode(560064);

		result = shopNest.createAccount(userNine);
		System.out.println("Is Account Created : " + result);


		ShopNestUserAccount userTen = new ShopNestUserAccount();
		userTen.setUsername("MeenaG");
		userTen.setEmail("meena@gmail.com");
		userTen.setPassword("Meena@123");
		userTen.setConfirmPassword("Meena@123");
		userTen.setPhoneNumber(8567890128L);
		userTen.setAddress("Rajajinagar");
		userTen.setCity("Bangalore");
		userTen.setPincode(560010);

		result = shopNest.createAccount(userTen);
		System.out.println("Is Account Created : " + result);


		ShopNestUserAccount userEleven = new ShopNestUserAccount();
		userEleven.setUsername("SureshB");
		userEleven.setEmail("suresh@gmail.com");
		userEleven.setPassword("Suresh@123");
		userEleven.setConfirmPassword("Suresh@123");
		userEleven.setPhoneNumber(8567890129L);
		userEleven.setAddress("Hebbal");
		userEleven.setCity("Bangalore");
		userEleven.setPincode(560024);

		result = shopNest.createAccount(userEleven);
		System.out.println("Is Account Created : " + result);


		ShopNestUserAccount userTwelve = new ShopNestUserAccount();
		userTwelve.setUsername("LakshmiH");
		userTwelve.setEmail("lakshmi@gmail.com");
		userTwelve.setPassword("Lakshmi@123");
		userTwelve.setConfirmPassword("Lakshmi@123");
		userTwelve.setPhoneNumber(8567890130L);
		userTwelve.setAddress("Malleshwaram");
		userTwelve.setCity("Bangalore");
		userTwelve.setPincode(560003);

		result = shopNest.createAccount(userTwelve);
		System.out.println("Is Account Created : " + result);


		ShopNestUserAccount userThirteen = new ShopNestUserAccount();
		userThirteen.setUsername("ManojC");
		userThirteen.setEmail("manoj@gmail.com");
		userThirteen.setPassword("Manoj@123");
		userThirteen.setConfirmPassword("Manoj@123");
		userThirteen.setPhoneNumber(8567890131L);
		userThirteen.setAddress("Jayanagar");
		userThirteen.setCity("Bangalore");
		userThirteen.setPincode(560041);

		result = shopNest.createAccount(userThirteen);
		System.out.println("Is Account Created : " + result);


		ShopNestUserAccount userFourteen = new ShopNestUserAccount();
		userFourteen.setUsername("AshaR");
		userFourteen.setEmail("asha@gmail.com");
		userFourteen.setPassword("Asha@123");
		userFourteen.setConfirmPassword("Asha@123");
		userFourteen.setPhoneNumber(8567890132L);
		userFourteen.setAddress("Banashankari");
		userFourteen.setCity("Bangalore");
		userFourteen.setPincode(560070);

		result = shopNest.createAccount(userFourteen);
		System.out.println("Is Account Created : " + result);


		ShopNestUserAccount userFifteen = new ShopNestUserAccount();
		userFifteen.setUsername("DeepakS");
		userFifteen.setEmail("deepak@gmail.com");
		userFifteen.setPassword("Deepak@123");
		userFifteen.setConfirmPassword("Deepak@123");
		userFifteen.setPhoneNumber(8567890133L);
		userFifteen.setAddress("Electronic City");
		userFifteen.setCity("Bangalore");
		userFifteen.setPincode(560100);

		result = shopNest.createAccount(userFifteen);
		System.out.println("Is Account Created : " + result);


		ShopNestUserAccount userSixteen = new ShopNestUserAccount();
		userSixteen.setUsername("NishaK");
		userSixteen.setEmail("nisha@gmail.com");
		userSixteen.setPassword("Nisha@123");
		userSixteen.setConfirmPassword("Nisha@123");
		userSixteen.setPhoneNumber(8567890134L);
		userSixteen.setAddress("Marathahalli");
		userSixteen.setCity("Bangalore");
		userSixteen.setPincode(560037);

		result = shopNest.createAccount(userSixteen);
		System.out.println("Is Account Created : " + result);


		ShopNestUserAccount userSeventeen = new ShopNestUserAccount();
		userSeventeen.setUsername("RameshJ");
		userSeventeen.setEmail("ramesh@gmail.com");
		userSeventeen.setPassword("Ramesh@123");
		userSeventeen.setConfirmPassword("Ramesh@123");
		userSeventeen.setPhoneNumber(8567890135L);
		userSeventeen.setAddress("HSR Layout");
		userSeventeen.setCity("Bangalore");
		userSeventeen.setPincode(560102);

		result = shopNest.createAccount(userSeventeen);
		System.out.println("Is Account Created : " + result);


		ShopNestUserAccount userEighteen = new ShopNestUserAccount();
		userEighteen.setUsername("KavyaM");
		userEighteen.setEmail("kavya@gmail.com");
		userEighteen.setPassword("Kavya@123");
		userEighteen.setConfirmPassword("Kavya@123");
		userEighteen.setPhoneNumber(8567890136L);
		userEighteen.setAddress("Koramangala");
		userEighteen.setCity("Bangalore");
		userEighteen.setPincode(560034);

		result = shopNest.createAccount(userEighteen);
		System.out.println("Is Account Created : " + result);


		ShopNestUserAccount userNineteen = new ShopNestUserAccount();
		userNineteen.setUsername("ArjunR");
		userNineteen.setEmail("arjun@gmail.com");
		userNineteen.setPassword("Arjun@123");
		userNineteen.setConfirmPassword("Arjun@123");
		userNineteen.setPhoneNumber(8567890137L);
		userNineteen.setAddress("JP Nagar");
		userNineteen.setCity("Bangalore");
		userNineteen.setPincode(560078);

		result = shopNest.createAccount(userNineteen);
		System.out.println("Is Account Created : " + result);
		
		
        shopNest.getUserInfo();
    }
}