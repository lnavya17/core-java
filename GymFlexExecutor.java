class GymFlexExecutor {
    public static void main(String[] args){

        GymFlex gym = new GymFlex();

        GymFlexUserAccount userOne = new GymFlexUserAccount();
        userOne.setName("Arun");
        userOne.setEmail("arun@gmail.com");
        userOne.setPassword("Arun@123");
        userOne.setConfirmPassword("Arun@123");
        userOne.setPhoneNumber(9100000001L);
        userOne.setMembershipPlan("Gold");
        userOne.setDurationInMonths(6);
        userOne.setTrainerName("Mahesh");

        boolean result = gym.createAccount(userOne);
        System.out.println("Is Account Created : " + result);


        GymFlexUserAccount userTwo = new GymFlexUserAccount();
        userTwo.setName("Divya");
        userTwo.setEmail("divya@gmail.com");
        userTwo.setPassword("Divya@123");
        userTwo.setConfirmPassword("Divya@123");
        userTwo.setPhoneNumber(9100000002L);
        userTwo.setMembershipPlan("Silver");
        userTwo.setDurationInMonths(3);
        userTwo.setTrainerName("Rohit");

        result = gym.createAccount(userTwo);
        System.out.println("Is Account Created : " + result);


        GymFlexUserAccount userThree = new GymFlexUserAccount();
        userThree.setName("Sandeep");
        userThree.setEmail("sandeep@gmail.com");
        userThree.setPassword("Sandeep@123");
        userThree.setConfirmPassword("Sandeep@123");
        userThree.setPhoneNumber(9100000003L);
        userThree.setMembershipPlan("Platinum");
        userThree.setDurationInMonths(12);
        userThree.setTrainerName("Ajay");

        result = gym.createAccount(userThree);
        System.out.println("Is Account Created : " + result);


        GymFlexUserAccount userFour = new GymFlexUserAccount();
        userFour.setName("Kavya");
        userFour.setEmail("kavya@gmail.com");
        userFour.setPassword("Kavya@123");
        userFour.setConfirmPassword("Kavya@123");
        userFour.setPhoneNumber(9100000004L);
        userFour.setMembershipPlan("Gold");
        userFour.setDurationInMonths(6);
        userFour.setTrainerName("Sunil");

        result = gym.createAccount(userFour);
        System.out.println("Is Account Created : " + result);


        GymFlexUserAccount userFive = new GymFlexUserAccount();
        userFive.setName("Nikhil");
        userFive.setEmail("nikhil@gmail.com");
        userFive.setPassword("Nikhil@123");
        userFive.setConfirmPassword("Nikhil@123");
        userFive.setPhoneNumber(9100000005L);
        userFive.setMembershipPlan("Silver");
        userFive.setDurationInMonths(3);
        userFive.setTrainerName("Deepak");

        result = gym.createAccount(userFive);
        System.out.println("Is Account Created : " + result);
		
		GymFlexUserAccount userSix = new GymFlexUserAccount();
		userSix.setName("Sneha");
		userSix.setEmail("sneha@gmail.com");
		userSix.setPassword("Sneha@123");
		userSix.setConfirmPassword("Sneha@123");
		userSix.setPhoneNumber(9100000006L);
		userSix.setMembershipPlan("Gold");
		userSix.setDurationInMonths(6);
		userSix.setTrainerName("Ravi");

		result = gym.createAccount(userSix);
		System.out.println("Is Account Created : " + result);


		GymFlexUserAccount userSeven = new GymFlexUserAccount();
		userSeven.setName("Rahul");
		userSeven.setEmail("rahul@gmail.com");
		userSeven.setPassword("Rahul@123");
		userSeven.setConfirmPassword("Rahul@123");
		userSeven.setPhoneNumber(9100000007L);
		userSeven.setMembershipPlan("Silver");
		userSeven.setDurationInMonths(3);
		userSeven.setTrainerName("Arjun");

		result = gym.createAccount(userSeven);
		System.out.println("Is Account Created : " + result);


		GymFlexUserAccount userEight = new GymFlexUserAccount();
		userEight.setName("Divya");
		userEight.setEmail("divya@gmail.com");
		userEight.setPassword("Divya@123");
		userEight.setConfirmPassword("Divya@123");
		userEight.setPhoneNumber(9100000008L);
		userEight.setMembershipPlan("Platinum");
		userEight.setDurationInMonths(12);
		userEight.setTrainerName("Kiran");

		result = gym.createAccount(userEight);
		System.out.println("Is Account Created : " + result);


		GymFlexUserAccount userNine = new GymFlexUserAccount();
		userNine.setName("Arjun");
		userNine.setEmail("arjun@gmail.com");
		userNine.setPassword("Arjun@123");
		userNine.setConfirmPassword("Arjun@123");
		userNine.setPhoneNumber(9100000009L);
		userNine.setMembershipPlan("Gold");
		userNine.setDurationInMonths(6);
		userNine.setTrainerName("Manoj");

		result = gym.createAccount(userNine);
		System.out.println("Is Account Created : " + result);


		GymFlexUserAccount userTen = new GymFlexUserAccount();
		userTen.setName("Meena");
		userTen.setEmail("meena@gmail.com");
		userTen.setPassword("Meena@123");
		userTen.setConfirmPassword("Meena@123");
		userTen.setPhoneNumber(9100000010L);
		userTen.setMembershipPlan("Silver");
		userTen.setDurationInMonths(3);
		userTen.setTrainerName("Suresh");

		result = gym.createAccount(userTen);
		System.out.println("Is Account Created : " + result);


		GymFlexUserAccount userEleven = new GymFlexUserAccount();
		userEleven.setName("Suresh");
		userEleven.setEmail("suresh@gmail.com");
		userEleven.setPassword("Suresh@123");
		userEleven.setConfirmPassword("Suresh@123");
		userEleven.setPhoneNumber(9100000011L);
		userEleven.setMembershipPlan("Gold");
		userEleven.setDurationInMonths(6);
		userEleven.setTrainerName("Ramesh");

		result = gym.createAccount(userEleven);
		System.out.println("Is Account Created : " + result);


		GymFlexUserAccount userTwelve = new GymFlexUserAccount();
		userTwelve.setName("Lakshmi");
		userTwelve.setEmail("lakshmi@gmail.com");
		userTwelve.setPassword("Lakshmi@123");
		userTwelve.setConfirmPassword("Lakshmi@123");
		userTwelve.setPhoneNumber(9100000012L);
		userTwelve.setMembershipPlan("Platinum");
		userTwelve.setDurationInMonths(12);
		userTwelve.setTrainerName("Vikram");

		result = gym.createAccount(userTwelve);
		System.out.println("Is Account Created : " + result);


		GymFlexUserAccount userThirteen = new GymFlexUserAccount();
		userThirteen.setName("Manoj");
		userThirteen.setEmail("manoj@gmail.com");
		userThirteen.setPassword("Manoj@123");
		userThirteen.setConfirmPassword("Manoj@123");
		userThirteen.setPhoneNumber(9100000013L);
		userThirteen.setMembershipPlan("Gold");
		userThirteen.setDurationInMonths(6);
		userThirteen.setTrainerName("Karthik");

		result = gym.createAccount(userThirteen);
		System.out.println("Is Account Created : " + result);


		GymFlexUserAccount userFourteen = new GymFlexUserAccount();
		userFourteen.setName("Asha");
		userFourteen.setEmail("asha@gmail.com");
		userFourteen.setPassword("Asha@123");
		userFourteen.setConfirmPassword("Asha@123");
		userFourteen.setPhoneNumber(9100000014L);
		userFourteen.setMembershipPlan("Silver");
		userFourteen.setDurationInMonths(3);
		userFourteen.setTrainerName("Naveen");

		result = gym.createAccount(userFourteen);
		System.out.println("Is Account Created : " + result);


		GymFlexUserAccount userFifteen = new GymFlexUserAccount();
		userFifteen.setName("Deepak");
		userFifteen.setEmail("deepak@gmail.com");
		userFifteen.setPassword("Deepak@123");
		userFifteen.setConfirmPassword("Deepak@123");
		userFifteen.setPhoneNumber(9100000015L);
		userFifteen.setMembershipPlan("Platinum");
		userFifteen.setDurationInMonths(12);
		userFifteen.setTrainerName("Ravi");

		result = gym.createAccount(userFifteen);
		System.out.println("Is Account Created : " + result);


		GymFlexUserAccount userSixteen = new GymFlexUserAccount();
		userSixteen.setName("Nisha");
		userSixteen.setEmail("nisha@gmail.com");
		userSixteen.setPassword("Nisha@123");
		userSixteen.setConfirmPassword("Nisha@123");
		userSixteen.setPhoneNumber(9100000016L);
		userSixteen.setMembershipPlan("Gold");
		userSixteen.setDurationInMonths(6);
		userSixteen.setTrainerName("Arjun");

		result = gym.createAccount(userSixteen);
		System.out.println("Is Account Created : " + result);


		GymFlexUserAccount userSeventeen = new GymFlexUserAccount();
		userSeventeen.setName("Ramesh");
		userSeventeen.setEmail("ramesh@gmail.com");
		userSeventeen.setPassword("Ramesh@123");
		userSeventeen.setConfirmPassword("Ramesh@123");
		userSeventeen.setPhoneNumber(9100000017L);
		userSeventeen.setMembershipPlan("Silver");
		userSeventeen.setDurationInMonths(3);
		userSeventeen.setTrainerName("Kiran");

		result = gym.createAccount(userSeventeen);
		System.out.println("Is Account Created : " + result);


		GymFlexUserAccount userEighteen = new GymFlexUserAccount();
		userEighteen.setName("Kavya");
		userEighteen.setEmail("kavya@gmail.com");
		userEighteen.setPassword("Kavya@123");
		userEighteen.setConfirmPassword("Kavya@123");
		userEighteen.setPhoneNumber(9100000018L);
		userEighteen.setMembershipPlan("Gold");
		userEighteen.setDurationInMonths(6);
		userEighteen.setTrainerName("Vikram");

		result = gym.createAccount(userEighteen);
		System.out.println("Is Account Created : " + result);


		GymFlexUserAccount userNineteen = new GymFlexUserAccount();
		userNineteen.setName("Arvind");
		userNineteen.setEmail("arvind@gmail.com");
		userNineteen.setPassword("Arvind@123");
		userNineteen.setConfirmPassword("Arvind@123");
		userNineteen.setPhoneNumber(9100000019L);
		userNineteen.setMembershipPlan("Platinum");
		userNineteen.setDurationInMonths(12);
		userNineteen.setTrainerName("Manoj");

		result = gym.createAccount(userNineteen);
		System.out.println("Is Account Created : " + result);
		
        gym.getUserInfo();
    }
}