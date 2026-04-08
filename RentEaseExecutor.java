class RentEaseExecutor {
    public static void main(String[] args){

        RentEase rent = new RentEase();

        RentEaseUserAccount userOne = new RentEaseUserAccount();
        userOne.setName("Sanjay");
        userOne.setEmail("sanjay@gmail.com");
        userOne.setPassword("Sanjay@123");
        userOne.setConfirmPassword("Sanjay@123");
        userOne.setPhoneNumber(9600000001L);
        userOne.setHouseType("2BHK");
        userOne.setLocation("BTM Layout");
        userOne.setRentAmount(15000);

        boolean result = rent.createAccount(userOne);
        System.out.println("Is Account Created : " + result);


        RentEaseUserAccount userTwo = new RentEaseUserAccount();
        userTwo.setName("Lavanya");
        userTwo.setEmail("lavanya@gmail.com");
        userTwo.setPassword("Lavanya@123");
        userTwo.setConfirmPassword("Lavanya@123");
        userTwo.setPhoneNumber(9600000002L);
        userTwo.setHouseType("1BHK");
        userTwo.setLocation("Indiranagar");
        userTwo.setRentAmount(12000);

        result = rent.createAccount(userTwo);
        System.out.println("Is Account Created : " + result);


        RentEaseUserAccount userThree = new RentEaseUserAccount();
        userThree.setName("Praveen");
        userThree.setEmail("praveen@gmail.com");
        userThree.setPassword("Praveen@123");
        userThree.setConfirmPassword("Praveen@123");
        userThree.setPhoneNumber(9600000003L);
        userThree.setHouseType("3BHK");
        userThree.setLocation("Whitefield");
        userThree.setRentAmount(25000);

        result = rent.createAccount(userThree);
        System.out.println("Is Account Created : " + result);


        RentEaseUserAccount userFour = new RentEaseUserAccount();
        userFour.setName("Shilpa");
        userFour.setEmail("shilpa@gmail.com");
        userFour.setPassword("Shilpa@123");
        userFour.setConfirmPassword("Shilpa@123");
        userFour.setPhoneNumber(9600000004L);
        userFour.setHouseType("2BHK");
        userFour.setLocation("Yelahanka");
        userFour.setRentAmount(18000);

        result = rent.createAccount(userFour);
        System.out.println("Is Account Created : " + result);


        RentEaseUserAccount userFive = new RentEaseUserAccount();
        userFive.setName("Manasa");
        userFive.setEmail("manasa@gmail.com");
        userFive.setPassword("Manasa@123");
        userFive.setConfirmPassword("Manasa@123");
        userFive.setPhoneNumber(9600000005L);
        userFive.setHouseType("1RK");
        userFive.setLocation("Electronic City");
        userFive.setRentAmount(8000);

        result = rent.createAccount(userFive);
        System.out.println("Is Account Created : " + result);
		
		RentEaseUserAccount userSix = new RentEaseUserAccount();
		userSix.setName("Sneha");
		userSix.setEmail("sneha@gmail.com");
		userSix.setPassword("Sneha@123");
		userSix.setConfirmPassword("Sneha@123");
		userSix.setPhoneNumber(9600000006L);
		userSix.setHouseType("1BHK");
		userSix.setLocation("BTM Layout");
		userSix.setRentAmount(12000);

		result = rent.createAccount(userSix);
		System.out.println("Is Account Created : " + result);


		RentEaseUserAccount userSeven = new RentEaseUserAccount();
		userSeven.setName("Rahul");
		userSeven.setEmail("rahul@gmail.com");
		userSeven.setPassword("Rahul@123");
		userSeven.setConfirmPassword("Rahul@123");
		userSeven.setPhoneNumber(9600000007L);
		userSeven.setHouseType("2BHK");
		userSeven.setLocation("Whitefield");
		userSeven.setRentAmount(18000);

		result = rent.createAccount(userSeven);
		System.out.println("Is Account Created : " + result);


		RentEaseUserAccount userEight = new RentEaseUserAccount();
		userEight.setName("Divya");
		userEight.setEmail("divya@gmail.com");
		userEight.setPassword("Divya@123");
		userEight.setConfirmPassword("Divya@123");
		userEight.setPhoneNumber(9600000008L);
		userEight.setHouseType("1RK");
		userEight.setLocation("Indiranagar");
		userEight.setRentAmount(10000);

		result = rent.createAccount(userEight);
		System.out.println("Is Account Created : " + result);


		RentEaseUserAccount userNine = new RentEaseUserAccount();
		userNine.setName("Arjun");
		userNine.setEmail("arjun@gmail.com");
		userNine.setPassword("Arjun@123");
		userNine.setConfirmPassword("Arjun@123");
		userNine.setPhoneNumber(9600000009L);
		userNine.setHouseType("3BHK");
		userNine.setLocation("Koramangala");
		userNine.setRentAmount(25000);

		result = rent.createAccount(userNine);
		System.out.println("Is Account Created : " + result);


		RentEaseUserAccount userTen = new RentEaseUserAccount();
		userTen.setName("Meena");
		userTen.setEmail("meena@gmail.com");
		userTen.setPassword("Meena@123");
		userTen.setConfirmPassword("Meena@123");
		userTen.setPhoneNumber(9600000010L);
		userTen.setHouseType("2BHK");
		userTen.setLocation("Jayanagar");
		userTen.setRentAmount(20000);

		result = rent.createAccount(userTen);
		System.out.println("Is Account Created : " + result);


		RentEaseUserAccount userEleven = new RentEaseUserAccount();
		userEleven.setName("Suresh");
		userEleven.setEmail("suresh@gmail.com");
		userEleven.setPassword("Suresh@123");
		userEleven.setConfirmPassword("Suresh@123");
		userEleven.setPhoneNumber(9600000011L);
		userEleven.setHouseType("1BHK");
		userEleven.setLocation("Hebbal");
		userEleven.setRentAmount(14000);

		result = rent.createAccount(userEleven);
		System.out.println("Is Account Created : " + result);


		RentEaseUserAccount userTwelve = new RentEaseUserAccount();
		userTwelve.setName("Lakshmi");
		userTwelve.setEmail("lakshmi@gmail.com");
		userTwelve.setPassword("Lakshmi@123");
		userTwelve.setConfirmPassword("Lakshmi@123");
		userTwelve.setPhoneNumber(9600000012L);
		userTwelve.setHouseType("2BHK");
		userTwelve.setLocation("Malleshwaram");
		userTwelve.setRentAmount(19000);

		result = rent.createAccount(userTwelve);
		System.out.println("Is Account Created : " + result);


		RentEaseUserAccount userThirteen = new RentEaseUserAccount();
		userThirteen.setName("Manoj");
		userThirteen.setEmail("manoj@gmail.com");
		userThirteen.setPassword("Manoj@123");
		userThirteen.setConfirmPassword("Manoj@123");
		userThirteen.setPhoneNumber(9600000013L);
		userThirteen.setHouseType("1RK");
		userThirteen.setLocation("Banashankari");
		userThirteen.setRentAmount(9000);

		result = rent.createAccount(userThirteen);
		System.out.println("Is Account Created : " + result);


		RentEaseUserAccount userFourteen = new RentEaseUserAccount();
		userFourteen.setName("Asha");
		userFourteen.setEmail("asha@gmail.com");
		userFourteen.setPassword("Asha@123");
		userFourteen.setConfirmPassword("Asha@123");
		userFourteen.setPhoneNumber(9600000014L);
		userFourteen.setHouseType("3BHK");
		userFourteen.setLocation("Yelahanka");
		userFourteen.setRentAmount(22000);

		result = rent.createAccount(userFourteen);
		System.out.println("Is Account Created : " + result);


		RentEaseUserAccount userFifteen = new RentEaseUserAccount();
		userFifteen.setName("Deepak");
		userFifteen.setEmail("deepak@gmail.com");
		userFifteen.setPassword("Deepak@123");
		userFifteen.setConfirmPassword("Deepak@123");
		userFifteen.setPhoneNumber(9600000015L);
		userFifteen.setHouseType("2BHK");
		userFifteen.setLocation("Marathahalli");
		userFifteen.setRentAmount(21000);

		result = rent.createAccount(userFifteen);
		System.out.println("Is Account Created : " + result);


		RentEaseUserAccount userSixteen = new RentEaseUserAccount();
		userSixteen.setName("Nisha");
		userSixteen.setEmail("nisha@gmail.com");
		userSixteen.setPassword("Nisha@123");
		userSixteen.setConfirmPassword("Nisha@123");
		userSixteen.setPhoneNumber(9600000016L);
		userSixteen.setHouseType("1BHK");
		userSixteen.setLocation("HSR Layout");
		userSixteen.setRentAmount(15000);

		result = rent.createAccount(userSixteen);
		System.out.println("Is Account Created : " + result);


		RentEaseUserAccount userSeventeen = new RentEaseUserAccount();
		userSeventeen.setName("Ramesh");
		userSeventeen.setEmail("ramesh@gmail.com");
		userSeventeen.setPassword("Ramesh@123");
		userSeventeen.setConfirmPassword("Ramesh@123");
		userSeventeen.setPhoneNumber(9600000017L);
		userSeventeen.setHouseType("2BHK");
		userSeventeen.setLocation("JP Nagar");
		userSeventeen.setRentAmount(18000);

		result = rent.createAccount(userSeventeen);
		System.out.println("Is Account Created : " + result);


		RentEaseUserAccount userEighteen = new RentEaseUserAccount();
		userEighteen.setName("Kavya");
		userEighteen.setEmail("kavya@gmail.com");
		userEighteen.setPassword("Kavya@123");
		userEighteen.setConfirmPassword("Kavya@123");
		userEighteen.setPhoneNumber(9600000018L);
		userEighteen.setHouseType("1RK");
		userEighteen.setLocation("Yeshwanthpur");
		userEighteen.setRentAmount(9500);

		result = rent.createAccount(userEighteen);
		System.out.println("Is Account Created : " + result);


		RentEaseUserAccount userNineteen = new RentEaseUserAccount();
		userNineteen.setName("Arvind");
		userNineteen.setEmail("arvind@gmail.com");
		userNineteen.setPassword("Arvind@123");
		userNineteen.setConfirmPassword("Arvind@123");
		userNineteen.setPhoneNumber(9600000019L);
		userNineteen.setHouseType("3BHK");
		userNineteen.setLocation("Rajajinagar");
		userNineteen.setRentAmount(26000);

		result = rent.createAccount(userNineteen);
		System.out.println("Is Account Created : " + result);
		
        rent.getUserInfo();
    }
}