class FlyingMachineExecutor{
	public static void main(String[] flyMachine){
		FlyingMachine flyingMachine = new FlyingMachine();
		
		UserAccount userAccountOne = new UserAccount();
		userAccountOne.setFirstName("Navya");
		userAccountOne.setLastName("L");
		userAccountOne.setEmail("lnavya17@gmail.com");
		userAccountOne.setPassword("N@VY@123");
		userAccountOne.setConfirm("N@VY@123");
		userAccountOne.setContactNo(8431228913L);
		userAccountOne.setDob("17-10-2004");
		userAccountOne.setGender("Female");
		
		boolean fly = flyingMachine.createAccount(userAccountOne);
		System.out.println("Is Account Created : "+fly);
		
		UserAccount userAccountTwo = new UserAccount();
		userAccountTwo.setFirstName("Rahul");
		userAccountTwo.setLastName("Kumar");
		userAccountTwo.setEmail("rahul.kumar@gmail.com");
		userAccountTwo.setPassword("Rahul@123");
		userAccountTwo.setConfirm("Rahul@123");
		userAccountTwo.setContactNo(9876543210L);
		userAccountTwo.setDob("12-05-2000");
		userAccountTwo.setGender("Male");

		fly = flyingMachine.createAccount(userAccountTwo);
		System.out.println("Is Account Created : " + fly);

		UserAccount userAccountThree = new UserAccount();
		userAccountThree.setFirstName("Ananya");
		userAccountThree.setLastName("Reddy");
		userAccountThree.setEmail("ananya.reddy@gmail.com");
		userAccountThree.setPassword("Ananya@123");
		userAccountThree.setConfirm("Ananya@123");
		userAccountThree.setContactNo(9123456780L);
		userAccountThree.setDob("25-08-2001");
		userAccountThree.setGender("Female");

		fly = flyingMachine.createAccount(userAccountThree);
		System.out.println("Is Account Created : " + fly);

		UserAccount userAccountFour = new UserAccount();
		userAccountFour.setFirstName("Arjun");
		userAccountFour.setLastName("Patil");
		userAccountFour.setEmail("arjun.patil@gmail.com");
		userAccountFour.setPassword("Arjun@123");
		userAccountFour.setConfirm("Arjun@123");
		userAccountFour.setContactNo(9988776655L);
		userAccountFour.setDob("03-11-1999");
		userAccountFour.setGender("Male");

		fly = flyingMachine.createAccount(userAccountFour);
		System.out.println("Is Account Created : " + fly);

		UserAccount userAccountFive = new UserAccount();
		userAccountFive.setFirstName("Sneha");
		userAccountFive.setLastName("Sharma");
		userAccountFive.setEmail("sneha.sharma@gmail.com");
		userAccountFive.setPassword("Sneha@123");
		userAccountFive.setConfirm("Sneha@123");
		userAccountFive.setContactNo(9012345678L);
		userAccountFive.setDob("17-02-2002");
		userAccountFive.setGender("Female");

		fly = flyingMachine.createAccount(userAccountFive);
		System.out.println("Is Account Created : " + fly);
		
		UserAccount userAccountSix = new UserAccount();
		userAccountSix.setFirstName("Kiran");
		userAccountSix.setLastName("P");
		userAccountSix.setEmail("kiran6@gmail.com");
		userAccountSix.setPassword("Kiran@123");
		userAccountSix.setConfirm("Kiran@123");
		userAccountSix.setContactNo(9000000006L);
		userAccountSix.setDob("06-06-2002");
		userAccountSix.setGender("Male");

		fly = flyingMachine.createAccount(userAccountSix);
		System.out.println("Is Account Created : " + fly);


		UserAccount userAccountSeven = new UserAccount();
		userAccountSeven.setFirstName("Pooja");
		userAccountSeven.setLastName("D");
		userAccountSeven.setEmail("pooja7@gmail.com");
		userAccountSeven.setPassword("Pooja@123");
		userAccountSeven.setConfirm("Pooja@123");
		userAccountSeven.setContactNo(9000000007L);
		userAccountSeven.setDob("07-07-2000");
		userAccountSeven.setGender("Female");

		fly = flyingMachine.createAccount(userAccountSeven);
		System.out.println("Is Account Created : " + fly);


		UserAccount userAccountEight = new UserAccount();
		userAccountEight.setFirstName("Rohit");
		userAccountEight.setLastName("V");
		userAccountEight.setEmail("rohit8@gmail.com");
		userAccountEight.setPassword("Rohit@123");
		userAccountEight.setConfirm("Rohit@123");
		userAccountEight.setContactNo(9000000008L);
		userAccountEight.setDob("08-08-2001");
		userAccountEight.setGender("Male");

		fly = flyingMachine.createAccount(userAccountEight);
		System.out.println("Is Account Created : " + fly);


		UserAccount userAccountNine = new UserAccount();
		userAccountNine.setFirstName("Divya");
		userAccountNine.setLastName("N");
		userAccountNine.setEmail("divya9@gmail.com");
		userAccountNine.setPassword("Divya@123");
		userAccountNine.setConfirm("Divya@123");
		userAccountNine.setContactNo(9000000009L);
		userAccountNine.setDob("09-09-2002");
		userAccountNine.setGender("Female");

		fly = flyingMachine.createAccount(userAccountNine);
		System.out.println("Is Account Created : " + fly);


		UserAccount userAccountTen = new UserAccount();
		userAccountTen.setFirstName("Vikram");
		userAccountTen.setLastName("T");
		userAccountTen.setEmail("vikram10@gmail.com");
		userAccountTen.setPassword("Vikram@123");
		userAccountTen.setConfirm("Vikram@123");
		userAccountTen.setContactNo(9000000010L);
		userAccountTen.setDob("10-10-2000");
		userAccountTen.setGender("Male");

		fly = flyingMachine.createAccount(userAccountTen);
		System.out.println("Is Account Created : " + fly);


		UserAccount userAccountEleven = new UserAccount();
		userAccountEleven.setFirstName("Meena");
		userAccountEleven.setLastName("G");
		userAccountEleven.setEmail("meena11@gmail.com");
		userAccountEleven.setPassword("Meena@123");
		userAccountEleven.setConfirm("Meena@123");
		userAccountEleven.setContactNo(9000000011L);
		userAccountEleven.setDob("11-11-2001");
		userAccountEleven.setGender("Female");

		fly = flyingMachine.createAccount(userAccountEleven);
		System.out.println("Is Account Created : " + fly);


		UserAccount userAccountTwelve = new UserAccount();
		userAccountTwelve.setFirstName("Suresh");
		userAccountTwelve.setLastName("B");
		userAccountTwelve.setEmail("suresh12@gmail.com");
		userAccountTwelve.setPassword("Suresh@123");
		userAccountTwelve.setConfirm("Suresh@123");
		userAccountTwelve.setContactNo(9000000012L);
		userAccountTwelve.setDob("12-12-2002");
		userAccountTwelve.setGender("Male");

		fly = flyingMachine.createAccount(userAccountTwelve);
		System.out.println("Is Account Created : " + fly);


		UserAccount userAccountThirteen = new UserAccount();
		userAccountThirteen.setFirstName("Lakshmi");
		userAccountThirteen.setLastName("H");
		userAccountThirteen.setEmail("lakshmi13@gmail.com");
		userAccountThirteen.setPassword("Lakshmi@123");
		userAccountThirteen.setConfirm("Lakshmi@123");
		userAccountThirteen.setContactNo(9000000013L);
		userAccountThirteen.setDob("13-01-2000");
		userAccountThirteen.setGender("Female");

		fly = flyingMachine.createAccount(userAccountThirteen);
		System.out.println("Is Account Created : " + fly);


		UserAccount userAccountFourteen = new UserAccount();
		userAccountFourteen.setFirstName("Manoj");
		userAccountFourteen.setLastName("C");
		userAccountFourteen.setEmail("manoj14@gmail.com");
		userAccountFourteen.setPassword("Manoj@123");
		userAccountFourteen.setConfirm("Manoj@123");
		userAccountFourteen.setContactNo(9000000014L);
		userAccountFourteen.setDob("14-02-2001");
		userAccountFourteen.setGender("Male");

		fly = flyingMachine.createAccount(userAccountFourteen);
		System.out.println("Is Account Created : " + fly);


		UserAccount userAccountFifteen = new UserAccount();
		userAccountFifteen.setFirstName("Asha");
		userAccountFifteen.setLastName("R");
		userAccountFifteen.setEmail("asha15@gmail.com");
		userAccountFifteen.setPassword("Asha@123");
		userAccountFifteen.setConfirm("Asha@123");
		userAccountFifteen.setContactNo(9000000015L);
		userAccountFifteen.setDob("15-03-2000");
		userAccountFifteen.setGender("Female");

		fly = flyingMachine.createAccount(userAccountFifteen);
		System.out.println("Is Account Created : " + fly);


		UserAccount userAccountSixteen = new UserAccount();
		userAccountSixteen.setFirstName("Deepak");
		userAccountSixteen.setLastName("S");
		userAccountSixteen.setEmail("deepak16@gmail.com");
		userAccountSixteen.setPassword("Deepak@123");
		userAccountSixteen.setConfirm("Deepak@123");
		userAccountSixteen.setContactNo(9000000016L);
		userAccountSixteen.setDob("16-04-2001");
		userAccountSixteen.setGender("Male");

		fly = flyingMachine.createAccount(userAccountSixteen);
		System.out.println("Is Account Created : " + fly);


		UserAccount userAccountSeventeen = new UserAccount();
		userAccountSeventeen.setFirstName("Nisha");
		userAccountSeventeen.setLastName("K");
		userAccountSeventeen.setEmail("nisha17@gmail.com");
		userAccountSeventeen.setPassword("Nisha@123");
		userAccountSeventeen.setConfirm("Nisha@123");
		userAccountSeventeen.setContactNo(9000000017L);
		userAccountSeventeen.setDob("17-05-2002");
		userAccountSeventeen.setGender("Female");

		fly = flyingMachine.createAccount(userAccountSeventeen);
		System.out.println("Is Account Created : " + fly);


		UserAccount userAccountEighteen = new UserAccount();
		userAccountEighteen.setFirstName("Ramesh");
		userAccountEighteen.setLastName("J");
		userAccountEighteen.setEmail("ramesh18@gmail.com");
		userAccountEighteen.setPassword("Ramesh@123");
		userAccountEighteen.setConfirm("Ramesh@123");
		userAccountEighteen.setContactNo(9000000018L);
		userAccountEighteen.setDob("18-06-2000");
		userAccountEighteen.setGender("Male");

		fly = flyingMachine.createAccount(userAccountEighteen);
		System.out.println("Is Account Created : " + fly);


		UserAccount userAccountNineteen = new UserAccount();
		userAccountNineteen.setFirstName("Kavya");
		userAccountNineteen.setLastName("M");
		userAccountNineteen.setEmail("kavya19@gmail.com");
		userAccountNineteen.setPassword("Kavya@123");
		userAccountNineteen.setConfirm("Kavya@123");
		userAccountNineteen.setContactNo(9000000019L);
		userAccountNineteen.setDob("19-07-2001");
		userAccountNineteen.setGender("Female");

		fly = flyingMachine.createAccount(userAccountNineteen);
		System.out.println("Is Account Created : " + fly);


		flyingMachine.getUserInfo();
	}
}