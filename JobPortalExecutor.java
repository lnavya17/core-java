class JobPortalExecutor {
    public static void main(String[] args){

        JobPortalX portal = new JobPortalX();

        JobPortalUserAccount userOne = new JobPortalUserAccount();
        userOne.setName("Aman");
        userOne.setEmail("aman@gmail.com");
        userOne.setPassword("Aman@123");
        userOne.setConfirmPassword("Aman@123");
        userOne.setPhoneNumber(9000000001L);
        userOne.setQualification("BTech");
        userOne.setSkills("Java, SQL");
        userOne.setExperience(1);

        boolean result = portal.createAccount(userOne);
        System.out.println("Is Account Created : " + result);


        JobPortalUserAccount userTwo = new JobPortalUserAccount();
        userTwo.setName("Neha");
        userTwo.setEmail("neha@gmail.com");
        userTwo.setPassword("Neha@123");
        userTwo.setConfirmPassword("Neha@123");
        userTwo.setPhoneNumber(9000000002L);
        userTwo.setQualification("MCA");
        userTwo.setSkills("Python, ML");
        userTwo.setExperience(2);

        result = portal.createAccount(userTwo);
        System.out.println("Is Account Created : " + result);


        JobPortalUserAccount userThree = new JobPortalUserAccount();
        userThree.setName("Ravi");
        userThree.setEmail("ravi@gmail.com");
        userThree.setPassword("Ravi@123");
        userThree.setConfirmPassword("Ravi@123");
        userThree.setPhoneNumber(9000000003L);
        userThree.setQualification("BSc");
        userThree.setSkills("Web Dev");
        userThree.setExperience(0);

        result = portal.createAccount(userThree);
        System.out.println("Is Account Created : " + result);


        JobPortalUserAccount userFour = new JobPortalUserAccount();
        userFour.setName("Priya");
        userFour.setEmail("priya@gmail.com");
        userFour.setPassword("Priya@123");
        userFour.setConfirmPassword("Priya@123");
        userFour.setPhoneNumber(9000000004L);
        userFour.setQualification("MBA");
        userFour.setSkills("Management");
        userFour.setExperience(3);

        result = portal.createAccount(userFour);
        System.out.println("Is Account Created : " + result);


        JobPortalUserAccount userFive = new JobPortalUserAccount();
        userFive.setName("Karthik");
        userFive.setEmail("karthik@gmail.com");
        userFive.setPassword("Karthik@123");
        userFive.setConfirmPassword("Karthik@123");
        userFive.setPhoneNumber(9000000005L);
        userFive.setQualification("BCA");
        userFive.setSkills("Java, React");
        userFive.setExperience(1);

        result = portal.createAccount(userFive);
        System.out.println("Is Account Created : " + result);
		
		JobPortalUserAccount userSix = new JobPortalUserAccount();
		userSix.setName("Sneha");
		userSix.setEmail("sneha@gmail.com");
		userSix.setPassword("Sneha@123");
		userSix.setConfirmPassword("Sneha@123");
		userSix.setPhoneNumber(9000000006L);
		userSix.setQualification("BTech");
		userSix.setSkills("Python, ML");
		userSix.setExperience(2);

		result = portal.createAccount(userSix);
		System.out.println("Is Account Created : " + result);


		JobPortalUserAccount userSeven = new JobPortalUserAccount();
		userSeven.setName("Rahul");
		userSeven.setEmail("rahul@gmail.com");
		userSeven.setPassword("Rahul@123");
		userSeven.setConfirmPassword("Rahul@123");
		userSeven.setPhoneNumber(9000000007L);
		userSeven.setQualification("BSc");
		userSeven.setSkills("Data Analysis, SQL");
		userSeven.setExperience(1);

		result = portal.createAccount(userSeven);
		System.out.println("Is Account Created : " + result);


		JobPortalUserAccount userEight = new JobPortalUserAccount();
		userEight.setName("Divya");
		userEight.setEmail("divya@gmail.com");
		userEight.setPassword("Divya@123");
		userEight.setConfirmPassword("Divya@123");
		userEight.setPhoneNumber(9000000008L);
		userEight.setQualification("MCA");
		userEight.setSkills("Java, Spring Boot");
		userEight.setExperience(3);

		result = portal.createAccount(userEight);
		System.out.println("Is Account Created : " + result);


		JobPortalUserAccount userNine = new JobPortalUserAccount();
		userNine.setName("Arjun");
		userNine.setEmail("arjun@gmail.com");
		userNine.setPassword("Arjun@123");
		userNine.setConfirmPassword("Arjun@123");
		userNine.setPhoneNumber(9000000009L);
		userNine.setQualification("BTech");
		userNine.setSkills("C++, Embedded Systems");
		userNine.setExperience(2);

		result = portal.createAccount(userNine);
		System.out.println("Is Account Created : " + result);


		JobPortalUserAccount userTen = new JobPortalUserAccount();
		userTen.setName("Meena");
		userTen.setEmail("meena@gmail.com");
		userTen.setPassword("Meena@123");
		userTen.setConfirmPassword("Meena@123");
		userTen.setPhoneNumber(9000000010L);
		userTen.setQualification("BCom");
		userTen.setSkills("Accounting, Excel");
		userTen.setExperience(4);

		result = portal.createAccount(userTen);
		System.out.println("Is Account Created : " + result);


		JobPortalUserAccount userEleven = new JobPortalUserAccount();
		userEleven.setName("Suresh");
		userEleven.setEmail("suresh@gmail.com");
		userEleven.setPassword("Suresh@123");
		userEleven.setConfirmPassword("Suresh@123");
		userEleven.setPhoneNumber(9000000011L);
		userEleven.setQualification("MBA");
		userEleven.setSkills("Management, Marketing");
		userEleven.setExperience(5);

		result = portal.createAccount(userEleven);
		System.out.println("Is Account Created : " + result);


		JobPortalUserAccount userTwelve = new JobPortalUserAccount();
		userTwelve.setName("Lakshmi");
		userTwelve.setEmail("lakshmi@gmail.com");
		userTwelve.setPassword("Lakshmi@123");
		userTwelve.setConfirmPassword("Lakshmi@123");
		userTwelve.setPhoneNumber(9000000012L);
		userTwelve.setQualification("BA");
		userTwelve.setSkills("Content Writing, SEO");
		userTwelve.setExperience(2);

		result = portal.createAccount(userTwelve);
		System.out.println("Is Account Created : " + result);


		JobPortalUserAccount userThirteen = new JobPortalUserAccount();
		userThirteen.setName("Manoj");
		userThirteen.setEmail("manoj@gmail.com");
		userThirteen.setPassword("Manoj@123");
		userThirteen.setConfirmPassword("Manoj@123");
		userThirteen.setPhoneNumber(9000000013L);
		userThirteen.setQualification("BTech");
		userThirteen.setSkills("DevOps, AWS");
		userThirteen.setExperience(3);

		result = portal.createAccount(userThirteen);
		System.out.println("Is Account Created : " + result);


		JobPortalUserAccount userFourteen = new JobPortalUserAccount();
		userFourteen.setName("Asha");
		userFourteen.setEmail("asha@gmail.com");
		userFourteen.setPassword("Asha@123");
		userFourteen.setConfirmPassword("Asha@123");
		userFourteen.setPhoneNumber(9000000014L);
		userFourteen.setQualification("BSc");
		userFourteen.setSkills("Testing, Selenium");
		userFourteen.setExperience(1);

		result = portal.createAccount(userFourteen);
		System.out.println("Is Account Created : " + result);


		JobPortalUserAccount userFifteen = new JobPortalUserAccount();
		userFifteen.setName("Deepak");
		userFifteen.setEmail("deepak@gmail.com");
		userFifteen.setPassword("Deepak@123");
		userFifteen.setConfirmPassword("Deepak@123");
		userFifteen.setPhoneNumber(9000000015L);
		userFifteen.setQualification("MTech");
		userFifteen.setSkills("AI, Deep Learning");
		userFifteen.setExperience(4);

		result = portal.createAccount(userFifteen);
		System.out.println("Is Account Created : " + result);


		JobPortalUserAccount userSixteen = new JobPortalUserAccount();
		userSixteen.setName("Nisha");
		userSixteen.setEmail("nisha@gmail.com");
		userSixteen.setPassword("Nisha@123");
		userSixteen.setConfirmPassword("Nisha@123");
		userSixteen.setPhoneNumber(9000000016L);
		userSixteen.setQualification("BCA");
		userSixteen.setSkills("Web Development, JS");
		userSixteen.setExperience(2);

		result = portal.createAccount(userSixteen);
		System.out.println("Is Account Created : " + result);


		JobPortalUserAccount userSeventeen = new JobPortalUserAccount();
		userSeventeen.setName("Ramesh");
		userSeventeen.setEmail("ramesh@gmail.com");
		userSeventeen.setPassword("Ramesh@123");
		userSeventeen.setConfirmPassword("Ramesh@123");
		userSeventeen.setPhoneNumber(9000000017L);
		userSeventeen.setQualification("Diploma");
		userSeventeen.setSkills("Networking, Hardware");
		userSeventeen.setExperience(5);

		result = portal.createAccount(userSeventeen);
		System.out.println("Is Account Created : " + result);


		JobPortalUserAccount userEighteen = new JobPortalUserAccount();
		userEighteen.setName("Kavya");
		userEighteen.setEmail("kavya@gmail.com");
		userEighteen.setPassword("Kavya@123");
		userEighteen.setConfirmPassword("Kavya@123");
		userEighteen.setPhoneNumber(9000000018L);
		userEighteen.setQualification("BTech");
		userEighteen.setSkills("UI/UX, Figma");
		userEighteen.setExperience(1);

		result = portal.createAccount(userEighteen);
		System.out.println("Is Account Created : " + result);


		JobPortalUserAccount userNineteen = new JobPortalUserAccount();
		userNineteen.setName("Arvind");
		userNineteen.setEmail("arvind@gmail.com");
		userNineteen.setPassword("Arvind@123");
		userNineteen.setConfirmPassword("Arvind@123");
		userNineteen.setPhoneNumber(9000000019L);
		userNineteen.setQualification("BTech");
		userNineteen.setSkills("Java, Microservices");
		userNineteen.setExperience(3);

		result = portal.createAccount(userNineteen);
		System.out.println("Is Account Created : " + result);
				
        portal.getUserInfo();
    }
}