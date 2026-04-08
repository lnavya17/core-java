class TravelNestExecutor {
    public static void main(String[] args){

        TravelNest travelNest = new TravelNest();

        TravelNestUserAccount userOne = new TravelNestUserAccount();
        userOne.setFullName("Kiran Kumar");
        userOne.setEmail("kiran@gmail.com");
        userOne.setPassword("Kiran@123");
        userOne.setConfirmPassword("Kiran@123");
        userOne.setPhoneNumber(8123456789L);
        userOne.setPassportNumber("A1234567");
        userOne.setNationality("Indian");
        userOne.setDateOfBirth("12-05-2000");

        boolean result = travelNest.createAccount(userOne);
        System.out.println("Is Account Created : " + result);

        TravelNestUserAccount userTwo = new TravelNestUserAccount();
        userTwo.setFullName("Megha Sharma");
        userTwo.setEmail("megha@gmail.com");
        userTwo.setPassword("Megha@123");
        userTwo.setConfirmPassword("Megha@123");
        userTwo.setPhoneNumber(8234567890L);
        userTwo.setPassportNumber("B7654321");
        userTwo.setNationality("Indian");
        userTwo.setDateOfBirth("25-08-2001");

        result = travelNest.createAccount(userTwo);
        System.out.println("Is Account Created : " + result);


        TravelNestUserAccount userThree = new TravelNestUserAccount();
        userThree.setFullName("Vikram Reddy");
        userThree.setEmail("vikram@gmail.com");
        userThree.setPassword("Vikram@123");
        userThree.setConfirmPassword("Vikram@123");
        userThree.setPhoneNumber(8345678901L);
        userThree.setPassportNumber("C9876543");
        userThree.setNationality("Indian");
        userThree.setDateOfBirth("03-11-1999");

        result = travelNest.createAccount(userThree);
        System.out.println("Is Account Created : " + result);


        TravelNestUserAccount userFour = new TravelNestUserAccount();
        userFour.setFullName("Pooja Patel");
        userFour.setEmail("pooja@gmail.com");
        userFour.setPassword("Pooja@123");
        userFour.setConfirmPassword("Pooja@123");
        userFour.setPhoneNumber(8456789012L);
        userFour.setPassportNumber("D4567890");
        userFour.setNationality("Indian");
        userFour.setDateOfBirth("17-02-2002");

        result = travelNest.createAccount(userFour);
        System.out.println("Is Account Created : " + result);


        TravelNestUserAccount userFive = new TravelNestUserAccount();
        userFive.setFullName("Rohit Singh");
        userFive.setEmail("rohit@gmail.com");
        userFive.setPassword("Rohit@123");
        userFive.setConfirmPassword("Rohit@123");
        userFive.setPhoneNumber(8567890123L);
        userFive.setPassportNumber("E1122334");
        userFive.setNationality("Indian");
        userFive.setDateOfBirth("09-07-1998");

        result = travelNest.createAccount(userFive);
        System.out.println("Is Account Created : " + result);
		
		TravelNestUserAccount userSix = new TravelNestUserAccount();
		userSix.setFullName("Pooja Nair");
		userSix.setEmail("pooja@gmail.com");
		userSix.setPassword("Pooja@123");
		userSix.setConfirmPassword("Pooja@123");
		userSix.setPhoneNumber(8123456794L);
		userSix.setPassportNumber("F6789012");
		userSix.setNationality("Indian");
		userSix.setDateOfBirth("05-09-2001");

		result = travelNest.createAccount(userSix);
		System.out.println("Is Account Created : " + result);

		TravelNestUserAccount userSeven = new TravelNestUserAccount();
		userSeven.setFullName("Rohit Verma");
		userSeven.setEmail("rohit@gmail.com");
		userSeven.setPassword("Rohit@123");
		userSeven.setConfirmPassword("Rohit@123");
		userSeven.setPhoneNumber(8123456795L);
		userSeven.setPassportNumber("G7890123");
		userSeven.setNationality("Indian");
		userSeven.setDateOfBirth("19-04-1998");

		result = travelNest.createAccount(userSeven);
		System.out.println("Is Account Created : " + result);


		TravelNestUserAccount userEight = new TravelNestUserAccount();
		userEight.setFullName("Divya Shetty");
		userEight.setEmail("divya@gmail.com");
		userEight.setPassword("Divya@123");
		userEight.setConfirmPassword("Divya@123");
		userEight.setPhoneNumber(8123456796L);
		userEight.setPassportNumber("H8901234");
		userEight.setNationality("Indian");
		userEight.setDateOfBirth("30-06-2002");

		result = travelNest.createAccount(userEight);
		System.out.println("Is Account Created : " + result);


		TravelNestUserAccount userNine = new TravelNestUserAccount();
		userNine.setFullName("Vikram Singh");
		userNine.setEmail("vikram@gmail.com");
		userNine.setPassword("Vikram@123");
		userNine.setConfirmPassword("Vikram@123");
		userNine.setPhoneNumber(8123456797L);
		userNine.setPassportNumber("I9012345");
		userNine.setNationality("Indian");
		userNine.setDateOfBirth("11-12-1999");

		result = travelNest.createAccount(userNine);
		System.out.println("Is Account Created : " + result);


		TravelNestUserAccount userTen = new TravelNestUserAccount();
		userTen.setFullName("Meena Iyer");
		userTen.setEmail("meena@gmail.com");
		userTen.setPassword("Meena@123");
		userTen.setConfirmPassword("Meena@123");
		userTen.setPhoneNumber(8123456798L);
		userTen.setPassportNumber("J0123456");
		userTen.setNationality("Indian");
		userTen.setDateOfBirth("25-08-2000");

		result = travelNest.createAccount(userTen);
		System.out.println("Is Account Created : " + result);


		TravelNestUserAccount userEleven = new TravelNestUserAccount();
		userEleven.setFullName("Suresh Babu");
		userEleven.setEmail("suresh@gmail.com");
		userEleven.setPassword("Suresh@123");
		userEleven.setConfirmPassword("Suresh@123");
		userEleven.setPhoneNumber(8123456799L);
		userEleven.setPassportNumber("K1234567");
		userEleven.setNationality("Indian");
		userEleven.setDateOfBirth("02-02-2001");

		result = travelNest.createAccount(userEleven);
		System.out.println("Is Account Created : " + result);


		TravelNestUserAccount userTwelve = new TravelNestUserAccount();
		userTwelve.setFullName("Lakshmi Devi");
		userTwelve.setEmail("lakshmi@gmail.com");
		userTwelve.setPassword("Lakshmi@123");
		userTwelve.setConfirmPassword("Lakshmi@123");
		userTwelve.setPhoneNumber(8123456800L);
		userTwelve.setPassportNumber("L2345678");
		userTwelve.setNationality("Indian");
		userTwelve.setDateOfBirth("14-10-2002");

		result = travelNest.createAccount(userTwelve);
		System.out.println("Is Account Created : " + result);


		TravelNestUserAccount userThirteen = new TravelNestUserAccount();
		userThirteen.setFullName("Manoj Kumar");
		userThirteen.setEmail("manoj@gmail.com");
		userThirteen.setPassword("Manoj@123");
		userThirteen.setConfirmPassword("Manoj@123");
		userThirteen.setPhoneNumber(8123456801L);
		userThirteen.setPassportNumber("M3456789");
		userThirteen.setNationality("Indian");
		userThirteen.setDateOfBirth("09-09-1999");

		result = travelNest.createAccount(userThirteen);
		System.out.println("Is Account Created : " + result);


		TravelNestUserAccount userFourteen = new TravelNestUserAccount();
		userFourteen.setFullName("Asha Gupta");
		userFourteen.setEmail("asha@gmail.com");
		userFourteen.setPassword("Asha@123");
		userFourteen.setConfirmPassword("Asha@123");
		userFourteen.setPhoneNumber(8123456802L);
		userFourteen.setPassportNumber("N4567890");
		userFourteen.setNationality("Indian");
		userFourteen.setDateOfBirth("18-03-2000");

		result = travelNest.createAccount(userFourteen);
		System.out.println("Is Account Created : " + result);


		TravelNestUserAccount userFifteen = new TravelNestUserAccount();
		userFifteen.setFullName("Deepak Raj");
		userFifteen.setEmail("deepak@gmail.com");
		userFifteen.setPassword("Deepak@123");
		userFifteen.setConfirmPassword("Deepak@123");
		userFifteen.setPhoneNumber(8123456803L);
		userFifteen.setPassportNumber("O5678901");
		userFifteen.setNationality("Indian");
		userFifteen.setDateOfBirth("27-07-2001");

		result = travelNest.createAccount(userFifteen);
		System.out.println("Is Account Created : " + result);


		TravelNestUserAccount userSixteen = new TravelNestUserAccount();
		userSixteen.setFullName("Nisha Kapoor");
		userSixteen.setEmail("nisha@gmail.com");
		userSixteen.setPassword("Nisha@123");
		userSixteen.setConfirmPassword("Nisha@123");
		userSixteen.setPhoneNumber(8123456804L);
		userSixteen.setPassportNumber("P6789012");
		userSixteen.setNationality("Indian");
		userSixteen.setDateOfBirth("05-05-2002");

		result = travelNest.createAccount(userSixteen);
		System.out.println("Is Account Created : " + result);


		TravelNestUserAccount userSeventeen = new TravelNestUserAccount();
		userSeventeen.setFullName("Ramesh Gowda");
		userSeventeen.setEmail("ramesh@gmail.com");
		userSeventeen.setPassword("Ramesh@123");
		userSeventeen.setConfirmPassword("Ramesh@123");
		userSeventeen.setPhoneNumber(8123456805L);
		userSeventeen.setPassportNumber("Q7890123");
		userSeventeen.setNationality("Indian");
		userSeventeen.setDateOfBirth("21-06-2000");

		result = travelNest.createAccount(userSeventeen);
		System.out.println("Is Account Created : " + result);


		TravelNestUserAccount userEighteen = new TravelNestUserAccount();
		userEighteen.setFullName("Kavya Nair");
		userEighteen.setEmail("kavya@gmail.com");
		userEighteen.setPassword("Kavya@123");
		userEighteen.setConfirmPassword("Kavya@123");
		userEighteen.setPhoneNumber(8123456806L);
		userEighteen.setPassportNumber("R8901234");
		userEighteen.setNationality("Indian");
		userEighteen.setDateOfBirth("13-08-2001");

		result = travelNest.createAccount(userEighteen);
		System.out.println("Is Account Created : " + result);


		TravelNestUserAccount userNineteen = new TravelNestUserAccount();
		userNineteen.setFullName("Arjun Reddy");
		userNineteen.setEmail("arjun@gmail.com");
		userNineteen.setPassword("Arjun@123");
		userNineteen.setConfirmPassword("Arjun@123");
		userNineteen.setPhoneNumber(8123456807L);
		userNineteen.setPassportNumber("S9012345");
		userNineteen.setNationality("Indian");
		userNineteen.setDateOfBirth("17-12-1999");

		result = travelNest.createAccount(userNineteen);
		System.out.println("Is Account Created : " + result);
		
        travelNest.getUserInfo();
    }
}