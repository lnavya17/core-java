class BookWorldExecutor {
    public static void main(String[] args){

        BookWorld bookWorld = new BookWorld();

        BookWorldUserAccount userOne = new BookWorldUserAccount();
        userOne.setName("Aditya");
        userOne.setEmail("aditya@gmail.com");
        userOne.setPassword("Aditya@123");
        userOne.setConfirmPassword("Aditya@123");
        userOne.setPhoneNumber(9700000001L);
        userOne.setBookName("Java Basics");
        userOne.setAuthor("James Gosling");
        userOne.setQuantity(1);

        boolean result = bookWorld.createAccount(userOne);
        System.out.println("Is Account Created : " + result);


        BookWorldUserAccount userTwo = new BookWorldUserAccount();
        userTwo.setName("Bhavana");
        userTwo.setEmail("bhavana@gmail.com");
        userTwo.setPassword("Bhavana@123");
        userTwo.setConfirmPassword("Bhavana@123");
        userTwo.setPhoneNumber(9700000002L);
        userTwo.setBookName("Python Guide");
        userTwo.setAuthor("Guido Van Rossum");
        userTwo.setQuantity(2);

        result = bookWorld.createAccount(userTwo);
        System.out.println("Is Account Created : " + result);


        BookWorldUserAccount userThree = new BookWorldUserAccount();
        userThree.setName("Charan");
        userThree.setEmail("charan@gmail.com");
        userThree.setPassword("Charan@123");
        userThree.setConfirmPassword("Charan@123");
        userThree.setPhoneNumber(9700000003L);
        userThree.setBookName("Data Structures");
        userThree.setAuthor("Mark Allen Weiss");
        userThree.setQuantity(1);

        result = bookWorld.createAccount(userThree);
        System.out.println("Is Account Created : " + result);


        BookWorldUserAccount userFour = new BookWorldUserAccount();
        userFour.setName("Divya");
        userFour.setEmail("divya@gmail.com");
        userFour.setPassword("Divya@123");
        userFour.setConfirmPassword("Divya@123");
        userFour.setPhoneNumber(9700000004L);
        userFour.setBookName("Web Development");
        userFour.setAuthor("Jon Duckett");
        userFour.setQuantity(3);

        result = bookWorld.createAccount(userFour);
        System.out.println("Is Account Created : " + result);
		

        BookWorldUserAccount userFive = new BookWorldUserAccount();
        userFive.setName("Eshwar");
        userFive.setEmail("eshwar@gmail.com");
        userFive.setPassword("Eshwar@123");
        userFive.setConfirmPassword("Eshwar@123");
        userFive.setPhoneNumber(9700000005L);
        userFive.setBookName("Machine Learning");
        userFive.setAuthor("Andrew Ng");
        userFive.setQuantity(2);

        result = bookWorld.createAccount(userFive);
        System.out.println("Is Account Created : " + result);
		
		BookWorldUserAccount userSix = new BookWorldUserAccount();
		userSix.setName("Sneha");
		userSix.setEmail("sneha@gmail.com");
		userSix.setPassword("Sneha@123");
		userSix.setConfirmPassword("Sneha@123");
		userSix.setPhoneNumber(9700000006L);
		userSix.setBookName("Data Structures");
		userSix.setAuthor("Mark Allen Weiss");
		userSix.setQuantity(1);

		result = bookWorld.createAccount(userSix);
		System.out.println("Is Account Created : " + result);


		BookWorldUserAccount userSeven = new BookWorldUserAccount();
		userSeven.setName("Rahul");
		userSeven.setEmail("rahul@gmail.com");
		userSeven.setPassword("Rahul@123");
		userSeven.setConfirmPassword("Rahul@123");
		userSeven.setPhoneNumber(9700000007L);
		userSeven.setBookName("Clean Code");
		userSeven.setAuthor("Robert C. Martin");
		userSeven.setQuantity(2);

		result = bookWorld.createAccount(userSeven);
		System.out.println("Is Account Created : " + result);


		BookWorldUserAccount userEight = new BookWorldUserAccount();
		userEight.setName("Divya");
		userEight.setEmail("divya@gmail.com");
		userEight.setPassword("Divya@123");
		userEight.setConfirmPassword("Divya@123");
		userEight.setPhoneNumber(9700000008L);
		userEight.setBookName("Deep Learning");
		userEight.setAuthor("Ian Goodfellow");
		userEight.setQuantity(1);

		result = bookWorld.createAccount(userEight);
		System.out.println("Is Account Created : " + result);


		BookWorldUserAccount userNine = new BookWorldUserAccount();
		userNine.setName("Arjun");
		userNine.setEmail("arjun@gmail.com");
		userNine.setPassword("Arjun@123");
		userNine.setConfirmPassword("Arjun@123");
		userNine.setPhoneNumber(9700000009L);
		userNine.setBookName("Operating System Concepts");
		userNine.setAuthor("Galvin");
		userNine.setQuantity(1);

		result = bookWorld.createAccount(userNine);
		System.out.println("Is Account Created : " + result);


		BookWorldUserAccount userTen = new BookWorldUserAccount();
		userTen.setName("Meena");
		userTen.setEmail("meena@gmail.com");
		userTen.setPassword("Meena@123");
		userTen.setConfirmPassword("Meena@123");
		userTen.setPhoneNumber(9700000010L);
		userTen.setBookName("Computer Networks");
		userTen.setAuthor("Andrew S. Tanenbaum");
		userTen.setQuantity(2);

		result = bookWorld.createAccount(userTen);
		System.out.println("Is Account Created : " + result);


		BookWorldUserAccount userEleven = new BookWorldUserAccount();
		userEleven.setName("Suresh");
		userEleven.setEmail("suresh@gmail.com");
		userEleven.setPassword("Suresh@123");
		userEleven.setConfirmPassword("Suresh@123");
		userEleven.setPhoneNumber(9700000011L);
		userEleven.setBookName("Artificial Intelligence");
		userEleven.setAuthor("Stuart Russell");
		userEleven.setQuantity(1);

		result = bookWorld.createAccount(userEleven);
		System.out.println("Is Account Created : " + result);


		BookWorldUserAccount userTwelve = new BookWorldUserAccount();
		userTwelve.setName("Lakshmi");
		userTwelve.setEmail("lakshmi@gmail.com");
		userTwelve.setPassword("Lakshmi@123");
		userTwelve.setConfirmPassword("Lakshmi@123");
		userTwelve.setPhoneNumber(9700000012L);
		userTwelve.setBookName("Python Programming");
		userTwelve.setAuthor("Guido van Rossum");
		userTwelve.setQuantity(2);

		result = bookWorld.createAccount(userTwelve);
		System.out.println("Is Account Created : " + result);


		BookWorldUserAccount userThirteen = new BookWorldUserAccount();
		userThirteen.setName("Manoj");
		userThirteen.setEmail("manoj@gmail.com");
		userThirteen.setPassword("Manoj@123");
		userThirteen.setConfirmPassword("Manoj@123");
		userThirteen.setPhoneNumber(9700000013L);
		userThirteen.setBookName("Java Programming");
		userThirteen.setAuthor("James Gosling");
		userThirteen.setQuantity(1);

		result = bookWorld.createAccount(userThirteen);
		System.out.println("Is Account Created : " + result);


		BookWorldUserAccount userFourteen = new BookWorldUserAccount();
		userFourteen.setName("Asha");
		userFourteen.setEmail("asha@gmail.com");
		userFourteen.setPassword("Asha@123");
		userFourteen.setConfirmPassword("Asha@123");
		userFourteen.setPhoneNumber(9700000014L);
		userFourteen.setBookName("C Programming");
		userFourteen.setAuthor("Dennis Ritchie");
		userFourteen.setQuantity(2);

		result = bookWorld.createAccount(userFourteen);
		System.out.println("Is Account Created : " + result);


		BookWorldUserAccount userFifteen = new BookWorldUserAccount();
		userFifteen.setName("Deepak");
		userFifteen.setEmail("deepak@gmail.com");
		userFifteen.setPassword("Deepak@123");
		userFifteen.setConfirmPassword("Deepak@123");
		userFifteen.setPhoneNumber(9700000015L);
		userFifteen.setBookName("Spring Boot");
		userFifteen.setAuthor("Craig Walls");
		userFifteen.setQuantity(1);

		result = bookWorld.createAccount(userFifteen);
		System.out.println("Is Account Created : " + result);


		BookWorldUserAccount userSixteen = new BookWorldUserAccount();
		userSixteen.setName("Nisha");
		userSixteen.setEmail("nisha@gmail.com");
		userSixteen.setPassword("Nisha@123");
		userSixteen.setConfirmPassword("Nisha@123");
		userSixteen.setPhoneNumber(9700000016L);
		userSixteen.setBookName("ReactJS Guide");
		userSixteen.setAuthor("Jordan Walke");
		userSixteen.setQuantity(2);

		result = bookWorld.createAccount(userSixteen);
		System.out.println("Is Account Created : " + result);


		BookWorldUserAccount userSeventeen = new BookWorldUserAccount();
		userSeventeen.setName("Ramesh");
		userSeventeen.setEmail("ramesh@gmail.com");
		userSeventeen.setPassword("Ramesh@123");
		userSeventeen.setConfirmPassword("Ramesh@123");
		userSeventeen.setPhoneNumber(9700000017L);
		userSeventeen.setBookName("Database Systems");
		userSeventeen.setAuthor("Elmasri");
		userSeventeen.setQuantity(1);

		result = bookWorld.createAccount(userSeventeen);
		System.out.println("Is Account Created : " + result);


		BookWorldUserAccount userEighteen = new BookWorldUserAccount();
		userEighteen.setName("Kavya");
		userEighteen.setEmail("kavya@gmail.com");
		userEighteen.setPassword("Kavya@123");
		userEighteen.setConfirmPassword("Kavya@123");
		userEighteen.setPhoneNumber(9700000018L);
		userEighteen.setBookName("Cyber Security");
		userEighteen.setAuthor("Charles P. Pfleeger");
		userEighteen.setQuantity(2);

		result = bookWorld.createAccount(userEighteen);
		System.out.println("Is Account Created : " + result);


		BookWorldUserAccount userNineteen = new BookWorldUserAccount();
		userNineteen.setName("Arvind");
		userNineteen.setEmail("arvind@gmail.com");
		userNineteen.setPassword("Arvind@123");
		userNineteen.setConfirmPassword("Arvind@123");
		userNineteen.setPhoneNumber(9700000019L);
		userNineteen.setBookName("Cloud Computing");
		userNineteen.setAuthor("Rajkumar Buyya");
		userNineteen.setQuantity(1);

		result = bookWorld.createAccount(userNineteen);
		System.out.println("Is Account Created : " + result);
		
        bookWorld.getUserInfo();
    }
}