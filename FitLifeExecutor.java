class FitLifeExecutor {
    public static void main(String[] args){

        FitLife fitLife = new FitLife();

        FitLifeUserAccount userOne = new FitLifeUserAccount();
        userOne.setName("Aman");
        userOne.setEmail("aman@gmail.com");
        userOne.setPassword("Aman@123");
        userOne.setConfirmPassword("Aman@123");
        userOne.setPhoneNumber(9000000001L);
        userOne.setAge(22);
        userOne.setWeight(70.5);
        userOne.setFitnessGoal("Weight Loss");

        boolean result = fitLife.createAccount(userOne);
        System.out.println("Is Account Created : " + result);


        FitLifeUserAccount userTwo = new FitLifeUserAccount();
        userTwo.setName("Neha");
        userTwo.setEmail("neha@gmail.com");
        userTwo.setPassword("Neha@123");
        userTwo.setConfirmPassword("Neha@123");
        userTwo.setPhoneNumber(9000000002L);
        userTwo.setAge(21);
        userTwo.setWeight(55.0);
        userTwo.setFitnessGoal("Muscle Gain");

        result = fitLife.createAccount(userTwo);
        System.out.println("Is Account Created : " + result);


        FitLifeUserAccount userThree = new FitLifeUserAccount();
        userThree.setName("Ravi");
        userThree.setEmail("ravi@gmail.com");
        userThree.setPassword("Ravi@123");
        userThree.setConfirmPassword("Ravi@123");
        userThree.setPhoneNumber(9000000003L);
        userThree.setAge(25);
        userThree.setWeight(80.0);
        userThree.setFitnessGoal("Weight Loss");

        result = fitLife.createAccount(userThree);
        System.out.println("Is Account Created : " + result);


        FitLifeUserAccount userFour = new FitLifeUserAccount();
        userFour.setName("Priya");
        userFour.setEmail("priya@gmail.com");
        userFour.setPassword("Priya@123");
        userFour.setConfirmPassword("Priya@123");
        userFour.setPhoneNumber(9000000004L);
        userFour.setAge(23);
        userFour.setWeight(60.0);
        userFour.setFitnessGoal("Fitness Maintenance");

        result = fitLife.createAccount(userFour);
        System.out.println("Is Account Created : " + result);


        FitLifeUserAccount userFive = new FitLifeUserAccount();
        userFive.setName("Karthik");
        userFive.setEmail("karthik@gmail.com");
        userFive.setPassword("Karthik@123");
        userFive.setConfirmPassword("Karthik@123");
        userFive.setPhoneNumber(9000000005L);
        userFive.setAge(26);
        userFive.setWeight(75.0);
        userFive.setFitnessGoal("Muscle Gain");

        result = fitLife.createAccount(userFive);
        System.out.println("Is Account Created : " + result);
		
		FitLifeUserAccount userSix = new FitLifeUserAccount();
		userSix.setName("Sneha");
		userSix.setEmail("sneha@gmail.com");
		userSix.setPassword("Sneha@123");
		userSix.setConfirmPassword("Sneha@123");
		userSix.setPhoneNumber(9000000006L);
		userSix.setAge(24);
		userSix.setWeight(60.5);
		userSix.setFitnessGoal("Weight Loss");

		result = fitLife.createAccount(userSix);
		System.out.println("Is Account Created : " + result);


		FitLifeUserAccount userSeven = new FitLifeUserAccount();
		userSeven.setName("Rahul");
		userSeven.setEmail("rahul@gmail.com");
		userSeven.setPassword("Rahul@123");
		userSeven.setConfirmPassword("Rahul@123");
		userSeven.setPhoneNumber(9000000007L);
		userSeven.setAge(27);
		userSeven.setWeight(78.0);
		userSeven.setFitnessGoal("Muscle Gain");

		result = fitLife.createAccount(userSeven);
		System.out.println("Is Account Created : " + result);


		FitLifeUserAccount userEight = new FitLifeUserAccount();
		userEight.setName("Divya");
		userEight.setEmail("divya@gmail.com");
		userEight.setPassword("Divya@123");
		userEight.setConfirmPassword("Divya@123");
		userEight.setPhoneNumber(9000000008L);
		userEight.setAge(23);
		userEight.setWeight(55.0);
		userEight.setFitnessGoal("Fitness Maintenance");

		result = fitLife.createAccount(userEight);
		System.out.println("Is Account Created : " + result);


		FitLifeUserAccount userNine = new FitLifeUserAccount();
		userNine.setName("Arjun");
		userNine.setEmail("arjun@gmail.com");
		userNine.setPassword("Arjun@123");
		userNine.setConfirmPassword("Arjun@123");
		userNine.setPhoneNumber(9000000009L);
		userNine.setAge(28);
		userNine.setWeight(82.0);
		userNine.setFitnessGoal("Muscle Gain");

		result = fitLife.createAccount(userNine);
		System.out.println("Is Account Created : " + result);


		FitLifeUserAccount userTen = new FitLifeUserAccount();
		userTen.setName("Meena");
		userTen.setEmail("meena@gmail.com");
		userTen.setPassword("Meena@123");
		userTen.setConfirmPassword("Meena@123");
		userTen.setPhoneNumber(9000000010L);
		userTen.setAge(25);
		userTen.setWeight(58.0);
		userTen.setFitnessGoal("Weight Loss");

		result = fitLife.createAccount(userTen);
		System.out.println("Is Account Created : " + result);


		FitLifeUserAccount userEleven = new FitLifeUserAccount();
		userEleven.setName("Suresh");
		userEleven.setEmail("suresh@gmail.com");
		userEleven.setPassword("Suresh@123");
		userEleven.setConfirmPassword("Suresh@123");
		userEleven.setPhoneNumber(9000000011L);
		userEleven.setAge(30);
		userEleven.setWeight(85.0);
		userEleven.setFitnessGoal("Strength Training");

		result = fitLife.createAccount(userEleven);
		System.out.println("Is Account Created : " + result);


		FitLifeUserAccount userTwelve = new FitLifeUserAccount();
		userTwelve.setName("Lakshmi");
		userTwelve.setEmail("lakshmi@gmail.com");
		userTwelve.setPassword("Lakshmi@123");
		userTwelve.setConfirmPassword("Lakshmi@123");
		userTwelve.setPhoneNumber(9000000012L);
		userTwelve.setAge(26);
		userTwelve.setWeight(62.0);
		userTwelve.setFitnessGoal("Yoga & Flexibility");

		result = fitLife.createAccount(userTwelve);
		System.out.println("Is Account Created : " + result);


		FitLifeUserAccount userThirteen = new FitLifeUserAccount();
		userThirteen.setName("Manoj");
		userThirteen.setEmail("manoj@gmail.com");
		userThirteen.setPassword("Manoj@123");
		userThirteen.setConfirmPassword("Manoj@123");
		userThirteen.setPhoneNumber(9000000013L);
		userThirteen.setAge(29);
		userThirteen.setWeight(80.0);
		userThirteen.setFitnessGoal("Muscle Gain");

		result = fitLife.createAccount(userThirteen);
		System.out.println("Is Account Created : " + result);


		FitLifeUserAccount userFourteen = new FitLifeUserAccount();
		userFourteen.setName("Asha");
		userFourteen.setEmail("asha@gmail.com");
		userFourteen.setPassword("Asha@123");
		userFourteen.setConfirmPassword("Asha@123");
		userFourteen.setPhoneNumber(9000000014L);
		userFourteen.setAge(24);
		userFourteen.setWeight(57.0);
		userFourteen.setFitnessGoal("Weight Loss");

		result = fitLife.createAccount(userFourteen);
		System.out.println("Is Account Created : " + result);


		FitLifeUserAccount userFifteen = new FitLifeUserAccount();
		userFifteen.setName("Deepak");
		userFifteen.setEmail("deepak@gmail.com");
		userFifteen.setPassword("Deepak@123");
		userFifteen.setConfirmPassword("Deepak@123");
		userFifteen.setPhoneNumber(9000000015L);
		userFifteen.setAge(28);
		userFifteen.setWeight(83.0);
		userFifteen.setFitnessGoal("Strength Training");

		result = fitLife.createAccount(userFifteen);
		System.out.println("Is Account Created : " + result);


		FitLifeUserAccount userSixteen = new FitLifeUserAccount();
		userSixteen.setName("Nisha");
		userSixteen.setEmail("nisha@gmail.com");
		userSixteen.setPassword("Nisha@123");
		userSixteen.setConfirmPassword("Nisha@123");
		userSixteen.setPhoneNumber(9000000016L);
		userSixteen.setAge(23);
		userSixteen.setWeight(54.0);
		userSixteen.setFitnessGoal("Yoga & Flexibility");

		result = fitLife.createAccount(userSixteen);
		System.out.println("Is Account Created : " + result);


		FitLifeUserAccount userSeventeen = new FitLifeUserAccount();
		userSeventeen.setName("Ramesh");
		userSeventeen.setEmail("ramesh@gmail.com");
		userSeventeen.setPassword("Ramesh@123");
		userSeventeen.setConfirmPassword("Ramesh@123");
		userSeventeen.setPhoneNumber(9000000017L);
		userSeventeen.setAge(31);
		userSeventeen.setWeight(88.0);
		userSeventeen.setFitnessGoal("Weight Loss");

		result = fitLife.createAccount(userSeventeen);
		System.out.println("Is Account Created : " + result);


		FitLifeUserAccount userEighteen = new FitLifeUserAccount();
		userEighteen.setName("Kavya");
		userEighteen.setEmail("kavya@gmail.com");
		userEighteen.setPassword("Kavya@123");
		userEighteen.setConfirmPassword("Kavya@123");
		userEighteen.setPhoneNumber(9000000018L);
		userEighteen.setAge(25);
		userEighteen.setWeight(59.0);
		userEighteen.setFitnessGoal("Fitness Maintenance");

		result = fitLife.createAccount(userEighteen);
		System.out.println("Is Account Created : " + result);


		FitLifeUserAccount userNineteen = new FitLifeUserAccount();
		userNineteen.setName("Arvind");
		userNineteen.setEmail("arvind@gmail.com");
		userNineteen.setPassword("Arvind@123");
		userNineteen.setConfirmPassword("Arvind@123");
		userNineteen.setPhoneNumber(9000000019L);
		userNineteen.setAge(27);
		userNineteen.setWeight(77.0);
		userNineteen.setFitnessGoal("Muscle Gain");

		result = fitLife.createAccount(userNineteen);
		System.out.println("Is Account Created : " + result);
		
        fitLife.getUserInfo();
    }
}