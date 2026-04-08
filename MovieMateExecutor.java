class MovieMateExecutor {
    public static void main(String[] args){

        MovieMate movieMate = new MovieMate();

        MovieMateUserAccount userOne = new MovieMateUserAccount();
        userOne.setName("Aman");
        userOne.setEmail("aman@gmail.com");
        userOne.setPassword("Aman@123");
        userOne.setConfirmPassword("Aman@123");
        userOne.setPhoneNumber(9000000001L);
        userOne.setMovieName("Leo");
        userOne.setSeatType("Gold");
        userOne.setNumberOfTickets(2);

        boolean result = movieMate.createAccount(userOne);
        System.out.println("Is Account Created : " + result);


        MovieMateUserAccount userTwo = new MovieMateUserAccount();
        userTwo.setName("Neha");
        userTwo.setEmail("neha@gmail.com");
        userTwo.setPassword("Neha@123");
        userTwo.setConfirmPassword("Neha@123");
        userTwo.setPhoneNumber(9000000002L);
        userTwo.setMovieName("Jawan");
        userTwo.setSeatType("Silver");
        userTwo.setNumberOfTickets(1);

        result = movieMate.createAccount(userTwo);
        System.out.println("Is Account Created : " + result);


        MovieMateUserAccount userThree = new MovieMateUserAccount();
        userThree.setName("Ravi");
        userThree.setEmail("ravi@gmail.com");
        userThree.setPassword("Ravi@123");
        userThree.setConfirmPassword("Ravi@123");
        userThree.setPhoneNumber(9000000003L);
        userThree.setMovieName("KGF");
        userThree.setSeatType("Platinum");
        userThree.setNumberOfTickets(3);

        result = movieMate.createAccount(userThree);
        System.out.println("Is Account Created : " + result);

        MovieMateUserAccount userFour = new MovieMateUserAccount();
        userFour.setName("Priya");
        userFour.setEmail("priya@gmail.com");
        userFour.setPassword("Priya@123");
        userFour.setConfirmPassword("Priya@123");
        userFour.setPhoneNumber(9000000004L);
        userFour.setMovieName("Pushpa");
        userFour.setSeatType("Gold");
        userFour.setNumberOfTickets(2);

        result = movieMate.createAccount(userFour);
        System.out.println("Is Account Created : " + result);


        MovieMateUserAccount userFive = new MovieMateUserAccount();
        userFive.setName("Karthik");
        userFive.setEmail("karthik@gmail.com");
        userFive.setPassword("Karthik@123");
        userFive.setConfirmPassword("Karthik@123");
        userFive.setPhoneNumber(9000000005L);
        userFive.setMovieName("RRR");
        userFive.setSeatType("Silver");
        userFive.setNumberOfTickets(4);

        result = movieMate.createAccount(userFive);
        System.out.println("Is Account Created : " + result);
		
		MovieMateUserAccount userSix = new MovieMateUserAccount();
		userSix.setName("Sneha");
		userSix.setEmail("sneha@gmail.com");
		userSix.setPassword("Sneha@123");
		userSix.setConfirmPassword("Sneha@123");
		userSix.setPhoneNumber(9000000006L);
		userSix.setMovieName("KGF");
		userSix.setSeatType("Gold");
		userSix.setNumberOfTickets(2);

		result = movieMate.createAccount(userSix);
		System.out.println("Is Account Created : " + result);


		MovieMateUserAccount userSeven = new MovieMateUserAccount();
		userSeven.setName("Rahul");
		userSeven.setEmail("rahul@gmail.com");
		userSeven.setPassword("Rahul@123");
		userSeven.setConfirmPassword("Rahul@123");
		userSeven.setPhoneNumber(9000000007L);
		userSeven.setMovieName("Pushpa");
		userSeven.setSeatType("Silver");
		userSeven.setNumberOfTickets(3);

		result = movieMate.createAccount(userSeven);
		System.out.println("Is Account Created : " + result);


		MovieMateUserAccount userEight = new MovieMateUserAccount();
		userEight.setName("Divya");
		userEight.setEmail("divya@gmail.com");
		userEight.setPassword("Divya@123");
		userEight.setConfirmPassword("Divya@123");
		userEight.setPhoneNumber(9000000008L);
		userEight.setMovieName("Bahubali");
		userEight.setSeatType("Gold");
		userEight.setNumberOfTickets(1);

		result = movieMate.createAccount(userEight);
		System.out.println("Is Account Created : " + result);


		MovieMateUserAccount userNine = new MovieMateUserAccount();
		userNine.setName("Arjun");
		userNine.setEmail("arjun@gmail.com");
		userNine.setPassword("Arjun@123");
		userNine.setConfirmPassword("Arjun@123");
		userNine.setPhoneNumber(9000000009L);
		userNine.setMovieName("Leo");
		userNine.setSeatType("Platinum");
		userNine.setNumberOfTickets(2);

		result = movieMate.createAccount(userNine);
		System.out.println("Is Account Created : " + result);


		MovieMateUserAccount userTen = new MovieMateUserAccount();
		userTen.setName("Meena");
		userTen.setEmail("meena@gmail.com");
		userTen.setPassword("Meena@123");
		userTen.setConfirmPassword("Meena@123");
		userTen.setPhoneNumber(9000000010L);
		userTen.setMovieName("Jawan");
		userTen.setSeatType("Silver");
		userTen.setNumberOfTickets(4);

		result = movieMate.createAccount(userTen);
		System.out.println("Is Account Created : " + result);


		MovieMateUserAccount userEleven = new MovieMateUserAccount();
		userEleven.setName("Suresh");
		userEleven.setEmail("suresh@gmail.com");
		userEleven.setPassword("Suresh@123");
		userEleven.setConfirmPassword("Suresh@123");
		userEleven.setPhoneNumber(9000000011L);
		userEleven.setMovieName("Pathaan");
		userEleven.setSeatType("Gold");
		userEleven.setNumberOfTickets(2);

		result = movieMate.createAccount(userEleven);
		System.out.println("Is Account Created : " + result);


		MovieMateUserAccount userTwelve = new MovieMateUserAccount();
		userTwelve.setName("Lakshmi");
		userTwelve.setEmail("lakshmi@gmail.com");
		userTwelve.setPassword("Lakshmi@123");
		userTwelve.setConfirmPassword("Lakshmi@123");
		userTwelve.setPhoneNumber(9000000012L);
		userTwelve.setMovieName("Dangal");
		userTwelve.setSeatType("Silver");
		userTwelve.setNumberOfTickets(3);

		result = movieMate.createAccount(userTwelve);
		System.out.println("Is Account Created : " + result);


		MovieMateUserAccount userThirteen = new MovieMateUserAccount();
		userThirteen.setName("Manoj");
		userThirteen.setEmail("manoj@gmail.com");
		userThirteen.setPassword("Manoj@123");
		userThirteen.setConfirmPassword("Manoj@123");
		userThirteen.setPhoneNumber(9000000013L);
		userThirteen.setMovieName("War");
		userThirteen.setSeatType("Platinum");
		userThirteen.setNumberOfTickets(2);

		result = movieMate.createAccount(userThirteen);
		System.out.println("Is Account Created : " + result);


		MovieMateUserAccount userFourteen = new MovieMateUserAccount();
		userFourteen.setName("Asha");
		userFourteen.setEmail("asha@gmail.com");
		userFourteen.setPassword("Asha@123");
		userFourteen.setConfirmPassword("Asha@123");
		userFourteen.setPhoneNumber(9000000014L);
		userFourteen.setMovieName("Tiger 3");
		userFourteen.setSeatType("Gold");
		userFourteen.setNumberOfTickets(1);

		result = movieMate.createAccount(userFourteen);
		System.out.println("Is Account Created : " + result);


		MovieMateUserAccount userFifteen = new MovieMateUserAccount();
		userFifteen.setName("Deepak");
		userFifteen.setEmail("deepak@gmail.com");
		userFifteen.setPassword("Deepak@123");
		userFifteen.setConfirmPassword("Deepak@123");
		userFifteen.setPhoneNumber(9000000015L);
		userFifteen.setMovieName("Avatar");
		userFifteen.setSeatType("Platinum");
		userFifteen.setNumberOfTickets(3);

		result = movieMate.createAccount(userFifteen);
		System.out.println("Is Account Created : " + result);


		MovieMateUserAccount userSixteen = new MovieMateUserAccount();
		userSixteen.setName("Nisha");
		userSixteen.setEmail("nisha@gmail.com");
		userSixteen.setPassword("Nisha@123");
		userSixteen.setConfirmPassword("Nisha@123");
		userSixteen.setPhoneNumber(9000000016L);
		userSixteen.setMovieName("Interstellar");
		userSixteen.setSeatType("Gold");
		userSixteen.setNumberOfTickets(2);

		result = movieMate.createAccount(userSixteen);
		System.out.println("Is Account Created : " + result);


		MovieMateUserAccount userSeventeen = new MovieMateUserAccount();
		userSeventeen.setName("Ramesh");
		userSeventeen.setEmail("ramesh@gmail.com");
		userSeventeen.setPassword("Ramesh@123");
		userSeventeen.setConfirmPassword("Ramesh@123");
		userSeventeen.setPhoneNumber(9000000017L);
		userSeventeen.setMovieName("Inception");
		userSeventeen.setSeatType("Silver");
		userSeventeen.setNumberOfTickets(4);

		result = movieMate.createAccount(userSeventeen);
		System.out.println("Is Account Created : " + result);


		MovieMateUserAccount userEighteen = new MovieMateUserAccount();
		userEighteen.setName("Kavya");
		userEighteen.setEmail("kavya@gmail.com");
		userEighteen.setPassword("Kavya@123");
		userEighteen.setConfirmPassword("Kavya@123");
		userEighteen.setPhoneNumber(9000000018L);
		userEighteen.setMovieName("Frozen");
		userEighteen.setSeatType("Gold");
		userEighteen.setNumberOfTickets(2);

		result = movieMate.createAccount(userEighteen);
		System.out.println("Is Account Created : " + result);


		MovieMateUserAccount userNineteen = new MovieMateUserAccount();
		userNineteen.setName("Arvind");
		userNineteen.setEmail("arvind@gmail.com");
		userNineteen.setPassword("Arvind@123");
		userNineteen.setConfirmPassword("Arvind@123");
		userNineteen.setPhoneNumber(9000000019L);
		userNineteen.setMovieName("Spiderman");
		userNineteen.setSeatType("Platinum");
		userNineteen.setNumberOfTickets(3);

		result = movieMate.createAccount(userNineteen);
		System.out.println("Is Account Created : " + result);
		
        movieMate.getUserInfo();
    }
}