class StyleHubExecutor{
	public static void main(String[] sHub){
		StyleHub styleHub = new StyleHub();
		
		SHUserAccount SHUserAccountOne = new SHUserAccount();
		SHUserAccountOne.setName("Navya");
		SHUserAccountOne.setEmail("lnavya17@gmail.com");
		SHUserAccountOne.setPassword("N@VY@123");
		SHUserAccountOne.setConfirm("N@VY@123");
		SHUserAccountOne.setContactNo(8431228913L);
		SHUserAccountOne.setAddress("Housing Board Chikkamagaluru");
		SHUserAccountOne.setCity("Chikkamagaluru");
		SHUserAccountOne.setPincode(577102);
		
		boolean style = styleHub.createAccount(SHUserAccountOne);
		System.out.println("Is Account Created : "+style);
		
		SHUserAccount SHUserAccountTwo = new SHUserAccount();
		SHUserAccountTwo.setName("Rahul");
		SHUserAccountTwo.setEmail("rahul@gmail.com");
		SHUserAccountTwo.setPassword("Rahul@123");
		SHUserAccountTwo.setConfirm("Rahul@123");
		SHUserAccountTwo.setContactNo(9876543210L);
		SHUserAccountTwo.setAddress("BTM Layout");
		SHUserAccountTwo.setCity("Bangalore");
		SHUserAccountTwo.setPincode(560076);

		style = styleHub.createAccount(SHUserAccountTwo);
		System.out.println("Is Account Created : " + style);

		SHUserAccount SHUserAccountThree = new SHUserAccount();
		SHUserAccountThree.setName("Ananya");
		SHUserAccountThree.setEmail("ananya@gmail.com");
		SHUserAccountThree.setPassword("Ananya@123");
		SHUserAccountThree.setConfirm("Ananya@123");
		SHUserAccountThree.setContactNo(9123456780L);
		SHUserAccountThree.setAddress("Kuvempunagar");
		SHUserAccountThree.setCity("Mysore");
		SHUserAccountThree.setPincode(570023);

		style = styleHub.createAccount(SHUserAccountThree);
		System.out.println("Is Account Created : " + style);

		SHUserAccount SHUserAccountFour = new SHUserAccount();
		SHUserAccountFour.setName("Arjun");
		SHUserAccountFour.setEmail("arjun@gmail.com");
		SHUserAccountFour.setPassword("Arjun@123");
		SHUserAccountFour.setConfirm("Arjun@123");
		SHUserAccountFour.setContactNo(9988776655L);
		SHUserAccountFour.setAddress("Rajajinagar");
		SHUserAccountFour.setCity("Bangalore");
		SHUserAccountFour.setPincode(560010);

		style = styleHub.createAccount(SHUserAccountFour);
		System.out.println("Is Account Created : " + style);

		SHUserAccount SHUserAccountFive = new SHUserAccount();
		SHUserAccountFive.setName("Sneha");
		SHUserAccountFive.setEmail("sneha@gmail.com");
		SHUserAccountFive.setPassword("Sneha@123");
		SHUserAccountFive.setConfirm("Sneha@123");
		SHUserAccountFive.setContactNo(9012345678L);
		SHUserAccountFive.setAddress("Vijayanagar");
		SHUserAccountFive.setCity("Hubli");
		SHUserAccountFive.setPincode(580030);

		style = styleHub.createAccount(SHUserAccountFive);
		System.out.println("Is Account Created : " + style);
		
		SHUserAccount SHUserAccountSix = new SHUserAccount();
		SHUserAccountSix.setName("Kiran");
		SHUserAccountSix.setEmail("kiran@gmail.com");
		SHUserAccountSix.setPassword("Kiran@123");
		SHUserAccountSix.setConfirm("Kiran@123");
		SHUserAccountSix.setContactNo(9012345679L);
		SHUserAccountSix.setAddress("BTM Layout");
		SHUserAccountSix.setCity("Bangalore");
		SHUserAccountSix.setPincode(560076);

		style = styleHub.createAccount(SHUserAccountSix);
		System.out.println("Is Account Created : " + style);


		SHUserAccount SHUserAccountSeven = new SHUserAccount();
		SHUserAccountSeven.setName("Pooja");
		SHUserAccountSeven.setEmail("pooja@gmail.com");
		SHUserAccountSeven.setPassword("Pooja@123");
		SHUserAccountSeven.setConfirm("Pooja@123");
		SHUserAccountSeven.setContactNo(9012345680L);
		SHUserAccountSeven.setAddress("Rajajinagar");
		SHUserAccountSeven.setCity("Bangalore");
		SHUserAccountSeven.setPincode(560010);

		style = styleHub.createAccount(SHUserAccountSeven);
		System.out.println("Is Account Created : " + style);


		SHUserAccount SHUserAccountEight = new SHUserAccount();
		SHUserAccountEight.setName("Rohit");
		SHUserAccountEight.setEmail("rohit@gmail.com");
		SHUserAccountEight.setPassword("Rohit@123");
		SHUserAccountEight.setConfirm("Rohit@123");
		SHUserAccountEight.setContactNo(9012345681L);
		SHUserAccountEight.setAddress("Indiranagar");
		SHUserAccountEight.setCity("Bangalore");
		SHUserAccountEight.setPincode(560038);

		style = styleHub.createAccount(SHUserAccountEight);
		System.out.println("Is Account Created : " + style);


		SHUserAccount SHUserAccountNine = new SHUserAccount();
		SHUserAccountNine.setName("Divya");
		SHUserAccountNine.setEmail("divya@gmail.com");
		SHUserAccountNine.setPassword("Divya@123");
		SHUserAccountNine.setConfirm("Divya@123");
		SHUserAccountNine.setContactNo(9012345682L);
		SHUserAccountNine.setAddress("Whitefield");
		SHUserAccountNine.setCity("Bangalore");
		SHUserAccountNine.setPincode(560066);

		style = styleHub.createAccount(SHUserAccountNine);
		System.out.println("Is Account Created : " + style);


		SHUserAccount SHUserAccountTen = new SHUserAccount();
		SHUserAccountTen.setName("Vikram");
		SHUserAccountTen.setEmail("vikram@gmail.com");
		SHUserAccountTen.setPassword("Vikram@123");
		SHUserAccountTen.setConfirm("Vikram@123");
		SHUserAccountTen.setContactNo(9012345683L);
		SHUserAccountTen.setAddress("Yelahanka");
		SHUserAccountTen.setCity("Bangalore");
		SHUserAccountTen.setPincode(560064);

		style = styleHub.createAccount(SHUserAccountTen);
		System.out.println("Is Account Created : " + style);


		SHUserAccount SHUserAccountEleven = new SHUserAccount();
		SHUserAccountEleven.setName("Meena");
		SHUserAccountEleven.setEmail("meena@gmail.com");
		SHUserAccountEleven.setPassword("Meena@123");
		SHUserAccountEleven.setConfirm("Meena@123");
		SHUserAccountEleven.setContactNo(9012345684L);
		SHUserAccountEleven.setAddress("Kengeri");
		SHUserAccountEleven.setCity("Bangalore");
		SHUserAccountEleven.setPincode(560060);

		style = styleHub.createAccount(SHUserAccountEleven);
		System.out.println("Is Account Created : " + style);


		SHUserAccount SHUserAccountTwelve = new SHUserAccount();
		SHUserAccountTwelve.setName("Suresh");
		SHUserAccountTwelve.setEmail("suresh@gmail.com");
		SHUserAccountTwelve.setPassword("Suresh@123");
		SHUserAccountTwelve.setConfirm("Suresh@123");
		SHUserAccountTwelve.setContactNo(9012345685L);
		SHUserAccountTwelve.setAddress("Hebbal");
		SHUserAccountTwelve.setCity("Bangalore");
		SHUserAccountTwelve.setPincode(560024);

		style = styleHub.createAccount(SHUserAccountTwelve);
		System.out.println("Is Account Created : " + style);


		SHUserAccount SHUserAccountThirteen = new SHUserAccount();
		SHUserAccountThirteen.setName("Lakshmi");
		SHUserAccountThirteen.setEmail("lakshmi@gmail.com");
		SHUserAccountThirteen.setPassword("Lakshmi@123");
		SHUserAccountThirteen.setConfirm("Lakshmi@123");
		SHUserAccountThirteen.setContactNo(9012345686L);
		SHUserAccountThirteen.setAddress("Malleshwaram");
		SHUserAccountThirteen.setCity("Bangalore");
		SHUserAccountThirteen.setPincode(560003);

		style = styleHub.createAccount(SHUserAccountThirteen);
		System.out.println("Is Account Created : " + style);


		SHUserAccount SHUserAccountFourteen = new SHUserAccount();
		SHUserAccountFourteen.setName("Manoj");
		SHUserAccountFourteen.setEmail("manoj@gmail.com");
		SHUserAccountFourteen.setPassword("Manoj@123");
		SHUserAccountFourteen.setConfirm("Manoj@123");
		SHUserAccountFourteen.setContactNo(9012345687L);
		SHUserAccountFourteen.setAddress("Jayanagar");
		SHUserAccountFourteen.setCity("Bangalore");
		SHUserAccountFourteen.setPincode(560041);

		style = styleHub.createAccount(SHUserAccountFourteen);
		System.out.println("Is Account Created : " + style);


		SHUserAccount SHUserAccountFifteen = new SHUserAccount();
		SHUserAccountFifteen.setName("Asha");
		SHUserAccountFifteen.setEmail("asha@gmail.com");
		SHUserAccountFifteen.setPassword("Asha@123");
		SHUserAccountFifteen.setConfirm("Asha@123");
		SHUserAccountFifteen.setContactNo(9012345688L);
		SHUserAccountFifteen.setAddress("Banashankari");
		SHUserAccountFifteen.setCity("Bangalore");
		SHUserAccountFifteen.setPincode(560070);

		style = styleHub.createAccount(SHUserAccountFifteen);
		System.out.println("Is Account Created : " + style);


		SHUserAccount SHUserAccountSixteen = new SHUserAccount();
		SHUserAccountSixteen.setName("Deepak");
		SHUserAccountSixteen.setEmail("deepak@gmail.com");
		SHUserAccountSixteen.setPassword("Deepak@123");
		SHUserAccountSixteen.setConfirm("Deepak@123");
		SHUserAccountSixteen.setContactNo(9012345689L);
		SHUserAccountSixteen.setAddress("Electronic City");
		SHUserAccountSixteen.setCity("Bangalore");
		SHUserAccountSixteen.setPincode(560100);

		style = styleHub.createAccount(SHUserAccountSixteen);
		System.out.println("Is Account Created : " + style);


		SHUserAccount SHUserAccountSeventeen = new SHUserAccount();
		SHUserAccountSeventeen.setName("Nisha");
		SHUserAccountSeventeen.setEmail("nisha@gmail.com");
		SHUserAccountSeventeen.setPassword("Nisha@123");
		SHUserAccountSeventeen.setConfirm("Nisha@123");
		SHUserAccountSeventeen.setContactNo(9012345690L);
		SHUserAccountSeventeen.setAddress("Marathahalli");
		SHUserAccountSeventeen.setCity("Bangalore");
		SHUserAccountSeventeen.setPincode(560037);

		style = styleHub.createAccount(SHUserAccountSeventeen);
		System.out.println("Is Account Created : " + style);


		SHUserAccount SHUserAccountEighteen = new SHUserAccount();
		SHUserAccountEighteen.setName("Ramesh");
		SHUserAccountEighteen.setEmail("ramesh@gmail.com");
		SHUserAccountEighteen.setPassword("Ramesh@123");
		SHUserAccountEighteen.setConfirm("Ramesh@123");
		SHUserAccountEighteen.setContactNo(9012345691L);
		SHUserAccountEighteen.setAddress("HSR Layout");
		SHUserAccountEighteen.setCity("Bangalore");
		SHUserAccountEighteen.setPincode(560102);

		style = styleHub.createAccount(SHUserAccountEighteen);
		System.out.println("Is Account Created : " + style);


		SHUserAccount SHUserAccountNineteen = new SHUserAccount();
		SHUserAccountNineteen.setName("Kavya");
		SHUserAccountNineteen.setEmail("kavya@gmail.com");
		SHUserAccountNineteen.setPassword("Kavya@123");
		SHUserAccountNineteen.setConfirm("Kavya@123");
		SHUserAccountNineteen.setContactNo(9012345692L);
		SHUserAccountNineteen.setAddress("Koramangala");
		SHUserAccountNineteen.setCity("Bangalore");
		SHUserAccountNineteen.setPincode(560034);

		style = styleHub.createAccount(SHUserAccountNineteen);
		System.out.println("Is Account Created : " + style);


		styleHub.getUserInfo();
	}
}