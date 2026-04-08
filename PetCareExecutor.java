class PetCareExecutor {
    public static void main(String[] args){

        PetCareHub petHub = new PetCareHub();

        PetCareUserAccount userOne = new PetCareUserAccount();
        userOne.setName("Rakesh");
        userOne.setEmail("rakesh@gmail.com");
        userOne.setPassword("Rakesh@123");
        userOne.setConfirmPassword("Rakesh@123");
        userOne.setPhoneNumber(9500000001L);
        userOne.setPetType("Dog");
        userOne.setPetName("Bruno");
        userOne.setPetAge(2);

        boolean result = petHub.createAccount(userOne);
        System.out.println("Is Account Created : " + result);


        PetCareUserAccount userTwo = new PetCareUserAccount();
        userTwo.setName("Anitha");
        userTwo.setEmail("anitha@gmail.com");
        userTwo.setPassword("Anitha@123");
        userTwo.setConfirmPassword("Anitha@123");
        userTwo.setPhoneNumber(9500000002L);
        userTwo.setPetType("Cat");
        userTwo.setPetName("Milo");
        userTwo.setPetAge(1);

        result = petHub.createAccount(userTwo);
        System.out.println("Is Account Created : " + result);


        PetCareUserAccount userThree = new PetCareUserAccount();
        userThree.setName("Suresh");
        userThree.setEmail("suresh@gmail.com");
        userThree.setPassword("Suresh@123");
        userThree.setConfirmPassword("Suresh@123");
        userThree.setPhoneNumber(9500000003L);
        userThree.setPetType("Bird");
        userThree.setPetName("Coco");
        userThree.setPetAge(3);

        result = petHub.createAccount(userThree);
        System.out.println("Is Account Created : " + result);


        PetCareUserAccount userFour = new PetCareUserAccount();
        userFour.setName("Deepa");
        userFour.setEmail("deepa@gmail.com");
        userFour.setPassword("Deepa@123");
        userFour.setConfirmPassword("Deepa@123");
        userFour.setPhoneNumber(9500000004L);
        userFour.setPetType("Rabbit");
        userFour.setPetName("Snowy");
        userFour.setPetAge(2);

        result = petHub.createAccount(userFour);
        System.out.println("Is Account Created : " + result);


        PetCareUserAccount userFive = new PetCareUserAccount();
        userFive.setName("Kiran");
        userFive.setEmail("kiran@gmail.com");
        userFive.setPassword("Kiran@123");
        userFive.setConfirmPassword("Kiran@123");
        userFive.setPhoneNumber(9500000005L);
        userFive.setPetType("Dog");
        userFive.setPetName("Rocky");
        userFive.setPetAge(4);

        result = petHub.createAccount(userFive);
        System.out.println("Is Account Created : " + result);
		
		PetCareUserAccount userSix = new PetCareUserAccount();
		userSix.setName("Sneha");
		userSix.setEmail("sneha@gmail.com");
		userSix.setPassword("Sneha@123");
		userSix.setConfirmPassword("Sneha@123");
		userSix.setPhoneNumber(9500000006L);
		userSix.setPetType("Cat");
		userSix.setPetName("Misty");
		userSix.setPetAge(2);

		result = petHub.createAccount(userSix);
		System.out.println("Is Account Created : " + result);


		PetCareUserAccount userSeven = new PetCareUserAccount();
		userSeven.setName("Rahul");
		userSeven.setEmail("rahul@gmail.com");
		userSeven.setPassword("Rahul@123");
		userSeven.setConfirmPassword("Rahul@123");
		userSeven.setPhoneNumber(9500000007L);
		userSeven.setPetType("Dog");
		userSeven.setPetName("Bruno");
		userSeven.setPetAge(3);

		result = petHub.createAccount(userSeven);
		System.out.println("Is Account Created : " + result);


		PetCareUserAccount userEight = new PetCareUserAccount();
		userEight.setName("Divya");
		userEight.setEmail("divya@gmail.com");
		userEight.setPassword("Divya@123");
		userEight.setConfirmPassword("Divya@123");
		userEight.setPhoneNumber(9500000008L);
		userEight.setPetType("Rabbit");
		userEight.setPetName("Snowy");
		userEight.setPetAge(1);

		result = petHub.createAccount(userEight);
		System.out.println("Is Account Created : " + result);


		PetCareUserAccount userNine = new PetCareUserAccount();
		userNine.setName("Arjun");
		userNine.setEmail("arjun@gmail.com");
		userNine.setPassword("Arjun@123");
		userNine.setConfirmPassword("Arjun@123");
		userNine.setPhoneNumber(9500000009L);
		userNine.setPetType("Parrot");
		userNine.setPetName("Chirpy");
		userNine.setPetAge(2);

		result = petHub.createAccount(userNine);
		System.out.println("Is Account Created : " + result);


		PetCareUserAccount userTen = new PetCareUserAccount();
		userTen.setName("Meena");
		userTen.setEmail("meena@gmail.com");
		userTen.setPassword("Meena@123");
		userTen.setConfirmPassword("Meena@123");
		userTen.setPhoneNumber(9500000010L);
		userTen.setPetType("Dog");
		userTen.setPetName("Max");
		userTen.setPetAge(5);

		result = petHub.createAccount(userTen);
		System.out.println("Is Account Created : " + result);


		PetCareUserAccount userEleven = new PetCareUserAccount();
		userEleven.setName("Suresh");
		userEleven.setEmail("suresh@gmail.com");
		userEleven.setPassword("Suresh@123");
		userEleven.setConfirmPassword("Suresh@123");
		userEleven.setPhoneNumber(9500000011L);
		userEleven.setPetType("Cat");
		userEleven.setPetName("Kitty");
		userEleven.setPetAge(3);

		result = petHub.createAccount(userEleven);
		System.out.println("Is Account Created : " + result);


		PetCareUserAccount userTwelve = new PetCareUserAccount();
		userTwelve.setName("Lakshmi");
		userTwelve.setEmail("lakshmi@gmail.com");
		userTwelve.setPassword("Lakshmi@123");
		userTwelve.setConfirmPassword("Lakshmi@123");
		userTwelve.setPhoneNumber(9500000012L);
		userTwelve.setPetType("Dog");
		userTwelve.setPetName("Charlie");
		userTwelve.setPetAge(2);

		result = petHub.createAccount(userTwelve);
		System.out.println("Is Account Created : " + result);


		PetCareUserAccount userThirteen = new PetCareUserAccount();
		userThirteen.setName("Manoj");
		userThirteen.setEmail("manoj@gmail.com");
		userThirteen.setPassword("Manoj@123");
		userThirteen.setConfirmPassword("Manoj@123");
		userThirteen.setPhoneNumber(9500000013L);
		userThirteen.setPetType("Fish");
		userThirteen.setPetName("Goldie");
		userThirteen.setPetAge(1);

		result = petHub.createAccount(userThirteen);
		System.out.println("Is Account Created : " + result);


		PetCareUserAccount userFourteen = new PetCareUserAccount();
		userFourteen.setName("Asha");
		userFourteen.setEmail("asha@gmail.com");
		userFourteen.setPassword("Asha@123");
		userFourteen.setConfirmPassword("Asha@123");
		userFourteen.setPhoneNumber(9500000014L);
		userFourteen.setPetType("Dog");
		userFourteen.setPetName("Buddy");
		userFourteen.setPetAge(4);

		result = petHub.createAccount(userFourteen);
		System.out.println("Is Account Created : " + result);


		PetCareUserAccount userFifteen = new PetCareUserAccount();
		userFifteen.setName("Deepak");
		userFifteen.setEmail("deepak@gmail.com");
		userFifteen.setPassword("Deepak@123");
		userFifteen.setConfirmPassword("Deepak@123");
		userFifteen.setPhoneNumber(9500000015L);
		userFifteen.setPetType("Cat");
		userFifteen.setPetName("Luna");
		userFifteen.setPetAge(2);

		result = petHub.createAccount(userFifteen);
		System.out.println("Is Account Created : " + result);


		PetCareUserAccount userSixteen = new PetCareUserAccount();
		userSixteen.setName("Nisha");
		userSixteen.setEmail("nisha@gmail.com");
		userSixteen.setPassword("Nisha@123");
		userSixteen.setConfirmPassword("Nisha@123");
		userSixteen.setPhoneNumber(9500000016L);
		userSixteen.setPetType("Parrot");
		userSixteen.setPetName("Mithu");
		userSixteen.setPetAge(3);

		result = petHub.createAccount(userSixteen);
		System.out.println("Is Account Created : " + result);


		PetCareUserAccount userSeventeen = new PetCareUserAccount();
		userSeventeen.setName("Ramesh");
		userSeventeen.setEmail("ramesh@gmail.com");
		userSeventeen.setPassword("Ramesh@123");
		userSeventeen.setConfirmPassword("Ramesh@123");
		userSeventeen.setPhoneNumber(9500000017L);
		userSeventeen.setPetType("Dog");
		userSeventeen.setPetName("Tommy");
		userSeventeen.setPetAge(6);

		result = petHub.createAccount(userSeventeen);
		System.out.println("Is Account Created : " + result);


		PetCareUserAccount userEighteen = new PetCareUserAccount();
		userEighteen.setName("Kavya");
		userEighteen.setEmail("kavya@gmail.com");
		userEighteen.setPassword("Kavya@123");
		userEighteen.setConfirmPassword("Kavya@123");
		userEighteen.setPhoneNumber(9500000018L);
		userEighteen.setPetType("Rabbit");
		userEighteen.setPetName("Bunny");
		userEighteen.setPetAge(1);

		result = petHub.createAccount(userEighteen);
		System.out.println("Is Account Created : " + result);


		PetCareUserAccount userNineteen = new PetCareUserAccount();
		userNineteen.setName("Arvind");
		userNineteen.setEmail("arvind@gmail.com");
		userNineteen.setPassword("Arvind@123");
		userNineteen.setConfirmPassword("Arvind@123");
		userNineteen.setPhoneNumber(9500000019L);
		userNineteen.setPetType("Dog");
		userNineteen.setPetName("Leo");
		userNineteen.setPetAge(3);

		result = petHub.createAccount(userNineteen);
		System.out.println("Is Account Created : " + result);
		
        petHub.getUserInfo();
    }
}