class FoodieZoneExecutor {
    public static void main(String[] args){

        FoodieZone foodieZone = new FoodieZone();

        FoodieZoneUserAccount userOne = new FoodieZoneUserAccount();
        userOne.setName("Aman");
        userOne.setEmail("aman@gmail.com");
        userOne.setPassword("Aman@123");
        userOne.setConfirmPassword("Aman@123");
        userOne.setPhoneNumber(9000000001L);
        userOne.setDeliveryAddress("BTM Layout");
        userOne.setPreferredCuisine("Indian");
        userOne.setMembershipType("Gold");

        boolean result = foodieZone.createAccount(userOne);
        System.out.println("Is Account Created : " + result);


        FoodieZoneUserAccount userTwo = new FoodieZoneUserAccount();
        userTwo.setName("Neha");
        userTwo.setEmail("neha@gmail.com");
        userTwo.setPassword("Neha@123");
        userTwo.setConfirmPassword("Neha@123");
        userTwo.setPhoneNumber(9000000002L);
        userTwo.setDeliveryAddress("Jayanagar");
        userTwo.setPreferredCuisine("Chinese");
        userTwo.setMembershipType("Silver");

        result = foodieZone.createAccount(userTwo);
        System.out.println("Is Account Created : " + result);


        FoodieZoneUserAccount userThree = new FoodieZoneUserAccount();
        userThree.setName("Ravi");
        userThree.setEmail("ravi@gmail.com");
        userThree.setPassword("Ravi@123");
        userThree.setConfirmPassword("Ravi@123");
        userThree.setPhoneNumber(9000000003L);
        userThree.setDeliveryAddress("Indiranagar");
        userThree.setPreferredCuisine("Italian");
        userThree.setMembershipType("Gold");

        result = foodieZone.createAccount(userThree);
        System.out.println("Is Account Created : " + result);


        FoodieZoneUserAccount userFour = new FoodieZoneUserAccount();
        userFour.setName("Priya");
        userFour.setEmail("priya@gmail.com");
        userFour.setPassword("Priya@123");
        userFour.setConfirmPassword("Priya@123");
        userFour.setPhoneNumber(9000000004L);
        userFour.setDeliveryAddress("Whitefield");
        userFour.setPreferredCuisine("Mexican");
        userFour.setMembershipType("Platinum");

        result = foodieZone.createAccount(userFour);
        System.out.println("Is Account Created : " + result);


        FoodieZoneUserAccount userFive = new FoodieZoneUserAccount();
        userFive.setName("Karthik");
        userFive.setEmail("karthik@gmail.com");
        userFive.setPassword("Karthik@123");
        userFive.setConfirmPassword("Karthik@123");
        userFive.setPhoneNumber(9000000005L);
        userFive.setDeliveryAddress("Rajajinagar");
        userFive.setPreferredCuisine("South Indian");
        userFive.setMembershipType("Silver");

        result = foodieZone.createAccount(userFive);
        System.out.println("Is Account Created : " + result);
		
		FoodieZoneUserAccount userSix = new FoodieZoneUserAccount();
		userSix.setName("Sneha");
		userSix.setEmail("sneha@gmail.com");
		userSix.setPassword("Sneha@123");
		userSix.setConfirmPassword("Sneha@123");
		userSix.setPhoneNumber(9000000006L);
		userSix.setDeliveryAddress("BTM Layout");
		userSix.setPreferredCuisine("North Indian");
		userSix.setMembershipType("Gold");

		result = foodieZone.createAccount(userSix);
		System.out.println("Is Account Created : " + result);


		FoodieZoneUserAccount userSeven = new FoodieZoneUserAccount();
		userSeven.setName("Rahul");
		userSeven.setEmail("rahul@gmail.com");
		userSeven.setPassword("Rahul@123");
		userSeven.setConfirmPassword("Rahul@123");
		userSeven.setPhoneNumber(9000000007L);
		userSeven.setDeliveryAddress("Indiranagar");
		userSeven.setPreferredCuisine("Chinese");
		userSeven.setMembershipType("Silver");

		result = foodieZone.createAccount(userSeven);
		System.out.println("Is Account Created : " + result);


		FoodieZoneUserAccount userEight = new FoodieZoneUserAccount();
		userEight.setName("Divya");
		userEight.setEmail("divya@gmail.com");
		userEight.setPassword("Divya@123");
		userEight.setConfirmPassword("Divya@123");
		userEight.setPhoneNumber(9000000008L);
		userEight.setDeliveryAddress("Whitefield");
		userEight.setPreferredCuisine("Italian");
		userEight.setMembershipType("Gold");

		result = foodieZone.createAccount(userEight);
		System.out.println("Is Account Created : " + result);


		FoodieZoneUserAccount userNine = new FoodieZoneUserAccount();
		userNine.setName("Arjun");
		userNine.setEmail("arjun@gmail.com");
		userNine.setPassword("Arjun@123");
		userNine.setConfirmPassword("Arjun@123");
		userNine.setPhoneNumber(9000000009L);
		userNine.setDeliveryAddress("Yelahanka");
		userNine.setPreferredCuisine("Mexican");
		userNine.setMembershipType("Silver");

		result = foodieZone.createAccount(userNine);
		System.out.println("Is Account Created : " + result);


		FoodieZoneUserAccount userTen = new FoodieZoneUserAccount();
		userTen.setName("Meena");
		userTen.setEmail("meena@gmail.com");
		userTen.setPassword("Meena@123");
		userTen.setConfirmPassword("Meena@123");
		userTen.setPhoneNumber(9000000010L);
		userTen.setDeliveryAddress("Jayanagar");
		userTen.setPreferredCuisine("South Indian");
		userTen.setMembershipType("Gold");

		result = foodieZone.createAccount(userTen);
		System.out.println("Is Account Created : " + result);


		FoodieZoneUserAccount userEleven = new FoodieZoneUserAccount();
		userEleven.setName("Suresh");
		userEleven.setEmail("suresh@gmail.com");
		userEleven.setPassword("Suresh@123");
		userEleven.setConfirmPassword("Suresh@123");
		userEleven.setPhoneNumber(9000000011L);
		userEleven.setDeliveryAddress("Hebbal");
		userEleven.setPreferredCuisine("Punjabi");
		userEleven.setMembershipType("Silver");

		result = foodieZone.createAccount(userEleven);
		System.out.println("Is Account Created : " + result);


		FoodieZoneUserAccount userTwelve = new FoodieZoneUserAccount();
		userTwelve.setName("Lakshmi");
		userTwelve.setEmail("lakshmi@gmail.com");
		userTwelve.setPassword("Lakshmi@123");
		userTwelve.setConfirmPassword("Lakshmi@123");
		userTwelve.setPhoneNumber(9000000012L);
		userTwelve.setDeliveryAddress("Malleshwaram");
		userTwelve.setPreferredCuisine("South Indian");
		userTwelve.setMembershipType("Gold");

		result = foodieZone.createAccount(userTwelve);
		System.out.println("Is Account Created : " + result);


		FoodieZoneUserAccount userThirteen = new FoodieZoneUserAccount();
		userThirteen.setName("Manoj");
		userThirteen.setEmail("manoj@gmail.com");
		userThirteen.setPassword("Manoj@123");
		userThirteen.setConfirmPassword("Manoj@123");
		userThirteen.setPhoneNumber(9000000013L);
		userThirteen.setDeliveryAddress("Banashankari");
		userThirteen.setPreferredCuisine("Fast Food");
		userThirteen.setMembershipType("Silver");

		result = foodieZone.createAccount(userThirteen);
		System.out.println("Is Account Created : " + result);


		FoodieZoneUserAccount userFourteen = new FoodieZoneUserAccount();
		userFourteen.setName("Asha");
		userFourteen.setEmail("asha@gmail.com");
		userFourteen.setPassword("Asha@123");
		userFourteen.setConfirmPassword("Asha@123");
		userFourteen.setPhoneNumber(9000000014L);
		userFourteen.setDeliveryAddress("Electronic City");
		userFourteen.setPreferredCuisine("Italian");
		userFourteen.setMembershipType("Gold");

		result = foodieZone.createAccount(userFourteen);
		System.out.println("Is Account Created : " + result);


		FoodieZoneUserAccount userFifteen = new FoodieZoneUserAccount();
		userFifteen.setName("Deepak");
		userFifteen.setEmail("deepak@gmail.com");
		userFifteen.setPassword("Deepak@123");
		userFifteen.setConfirmPassword("Deepak@123");
		userFifteen.setPhoneNumber(9000000015L);
		userFifteen.setDeliveryAddress("Marathahalli");
		userFifteen.setPreferredCuisine("Chinese");
		userFifteen.setMembershipType("Silver");

		result = foodieZone.createAccount(userFifteen);
		System.out.println("Is Account Created : " + result);


		FoodieZoneUserAccount userSixteen = new FoodieZoneUserAccount();
		userSixteen.setName("Nisha");
		userSixteen.setEmail("nisha@gmail.com");
		userSixteen.setPassword("Nisha@123");
		userSixteen.setConfirmPassword("Nisha@123");
		userSixteen.setPhoneNumber(9000000016L);
		userSixteen.setDeliveryAddress("HSR Layout");
		userSixteen.setPreferredCuisine("Thai");
		userSixteen.setMembershipType("Gold");

		result = foodieZone.createAccount(userSixteen);
		System.out.println("Is Account Created : " + result);


		FoodieZoneUserAccount userSeventeen = new FoodieZoneUserAccount();
		userSeventeen.setName("Ramesh");
		userSeventeen.setEmail("ramesh@gmail.com");
		userSeventeen.setPassword("Ramesh@123");
		userSeventeen.setConfirmPassword("Ramesh@123");
		userSeventeen.setPhoneNumber(9000000017L);
		userSeventeen.setDeliveryAddress("Koramangala");
		userSeventeen.setPreferredCuisine("North Indian");
		userSeventeen.setMembershipType("Silver");

		result = foodieZone.createAccount(userSeventeen);
		System.out.println("Is Account Created : " + result);


		FoodieZoneUserAccount userEighteen = new FoodieZoneUserAccount();
		userEighteen.setName("Kavya");
		userEighteen.setEmail("kavya@gmail.com");
		userEighteen.setPassword("Kavya@123");
		userEighteen.setConfirmPassword("Kavya@123");
		userEighteen.setPhoneNumber(9000000018L);
		userEighteen.setDeliveryAddress("JP Nagar");
		userEighteen.setPreferredCuisine("Mexican");
		userEighteen.setMembershipType("Gold");

		result = foodieZone.createAccount(userEighteen);
		System.out.println("Is Account Created : " + result);


		FoodieZoneUserAccount userNineteen = new FoodieZoneUserAccount();
		userNineteen.setName("Arvind");
		userNineteen.setEmail("arvind@gmail.com");
		userNineteen.setPassword("Arvind@123");
		userNineteen.setConfirmPassword("Arvind@123");
		userNineteen.setPhoneNumber(9000000019L);
		userNineteen.setDeliveryAddress("Yeshwanthpur");
		userNineteen.setPreferredCuisine("South Indian");
		userNineteen.setMembershipType("Silver");

		result = foodieZone.createAccount(userNineteen);
		System.out.println("Is Account Created : " + result);
		
        foodieZone.getUserInfo();
    }
}