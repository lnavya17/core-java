class EduSmartExecutor {
    public static void main(String[] args){

        EduSmart eduSmart = new EduSmart();

        EduSmartUserAccount userOne = new EduSmartUserAccount();
        userOne.setName("Aman");
        userOne.setEmail("aman@gmail.com");
        userOne.setPassword("Aman@123");
        userOne.setConfirmPassword("Aman@123");
        userOne.setPhoneNumber(9000000001L);
        userOne.setCourse("Java");
        userOne.setQualification("BCA");
        userOne.setInstitute("XYZ College");

        boolean result = eduSmart.createAccount(userOne);
        System.out.println("Is Account Created : " + result);


        EduSmartUserAccount userTwo = new EduSmartUserAccount();
        userTwo.setName("Neha");
        userTwo.setEmail("neha@gmail.com");
        userTwo.setPassword("Neha@123");
        userTwo.setConfirmPassword("Neha@123");
        userTwo.setPhoneNumber(9000000002L);
        userTwo.setCourse("Python");
        userTwo.setQualification("BSc");
        userTwo.setInstitute("ABC College");

        result = eduSmart.createAccount(userTwo);
        System.out.println("Is Account Created : " + result);


        EduSmartUserAccount userThree = new EduSmartUserAccount();
        userThree.setName("Ravi");
        userThree.setEmail("ravi@gmail.com");
        userThree.setPassword("Ravi@123");
        userThree.setConfirmPassword("Ravi@123");
        userThree.setPhoneNumber(9000000003L);
        userThree.setCourse("Web Development");
        userThree.setQualification("BE");
        userThree.setInstitute("DEF Institute");

        result = eduSmart.createAccount(userThree);
        System.out.println("Is Account Created : " + result);


        EduSmartUserAccount userFour = new EduSmartUserAccount();
        userFour.setName("Priya");
        userFour.setEmail("priya@gmail.com");
        userFour.setPassword("Priya@123");
        userFour.setConfirmPassword("Priya@123");
        userFour.setPhoneNumber(9000000004L);
        userFour.setCourse("Data Science");
        userFour.setQualification("MSc");
        userFour.setInstitute("GHI University");

        result = eduSmart.createAccount(userFour);
        System.out.println("Is Account Created : " + result);


        EduSmartUserAccount userFive = new EduSmartUserAccount();
        userFive.setName("Karthik");
        userFive.setEmail("karthik@gmail.com");
        userFive.setPassword("Karthik@123");
        userFive.setConfirmPassword("Karthik@123");
        userFive.setPhoneNumber(9000000005L);
        userFive.setCourse("AI/ML");
        userFive.setQualification("BTech");
        userFive.setInstitute("JKL College");

        result = eduSmart.createAccount(userFive);
        System.out.println("Is Account Created : " + result);
		
		EduSmartUserAccount userSix = new EduSmartUserAccount();
		userSix.setName("Sneha");
		userSix.setEmail("sneha@gmail.com");
		userSix.setPassword("Sneha@123");
		userSix.setConfirmPassword("Sneha@123");
		userSix.setPhoneNumber(9000000006L);
		userSix.setCourse("Data Science");
		userSix.setQualification("BSc");
		userSix.setInstitute("ABC College");

		result = eduSmart.createAccount(userSix);
		System.out.println("Is Account Created : " + result);


		EduSmartUserAccount userSeven = new EduSmartUserAccount();
		userSeven.setName("Rahul");
		userSeven.setEmail("rahul@gmail.com");
		userSeven.setPassword("Rahul@123");
		userSeven.setConfirmPassword("Rahul@123");
		userSeven.setPhoneNumber(9000000007L);
		userSeven.setCourse("Cyber Security");
		userSeven.setQualification("BTech");
		userSeven.setInstitute("XYZ Institute");

		result = eduSmart.createAccount(userSeven);
		System.out.println("Is Account Created : " + result);


		EduSmartUserAccount userEight = new EduSmartUserAccount();
		userEight.setName("Divya");
		userEight.setEmail("divya@gmail.com");
		userEight.setPassword("Divya@123");
		userEight.setConfirmPassword("Divya@123");
		userEight.setPhoneNumber(9000000008L);
		userEight.setCourse("Cloud Computing");
		userEight.setQualification("BCA");
		userEight.setInstitute("LMN College");

		result = eduSmart.createAccount(userEight);
		System.out.println("Is Account Created : " + result);


		EduSmartUserAccount userNine = new EduSmartUserAccount();
		userNine.setName("Arjun");
		userNine.setEmail("arjun@gmail.com");
		userNine.setPassword("Arjun@123");
		userNine.setConfirmPassword("Arjun@123");
		userNine.setPhoneNumber(9000000009L);
		userNine.setCourse("Full Stack Development");
		userNine.setQualification("BTech");
		userNine.setInstitute("PQR University");

		result = eduSmart.createAccount(userNine);
		System.out.println("Is Account Created : " + result);


		EduSmartUserAccount userTen = new EduSmartUserAccount();
		userTen.setName("Meena");
		userTen.setEmail("meena@gmail.com");
		userTen.setPassword("Meena@123");
		userTen.setConfirmPassword("Meena@123");
		userTen.setPhoneNumber(9000000010L);
		userTen.setCourse("AI/ML");
		userTen.setQualification("MSc");
		userTen.setInstitute("DEF College");

		result = eduSmart.createAccount(userTen);
		System.out.println("Is Account Created : " + result);


		EduSmartUserAccount userEleven = new EduSmartUserAccount();
		userEleven.setName("Suresh");
		userEleven.setEmail("suresh@gmail.com");
		userEleven.setPassword("Suresh@123");
		userEleven.setConfirmPassword("Suresh@123");
		userEleven.setPhoneNumber(9000000011L);
		userEleven.setCourse("Data Analytics");
		userEleven.setQualification("BCom");
		userEleven.setInstitute("GHI Institute");

		result = eduSmart.createAccount(userEleven);
		System.out.println("Is Account Created : " + result);


		EduSmartUserAccount userTwelve = new EduSmartUserAccount();
		userTwelve.setName("Lakshmi");
		userTwelve.setEmail("lakshmi@gmail.com");
		userTwelve.setPassword("Lakshmi@123");
		userTwelve.setConfirmPassword("Lakshmi@123");
		userTwelve.setPhoneNumber(9000000012L);
		userTwelve.setCourse("UI/UX Design");
		userTwelve.setQualification("BA");
		userTwelve.setInstitute("JKL Arts College");

		result = eduSmart.createAccount(userTwelve);
		System.out.println("Is Account Created : " + result);


		EduSmartUserAccount userThirteen = new EduSmartUserAccount();
		userThirteen.setName("Manoj");
		userThirteen.setEmail("manoj@gmail.com");
		userThirteen.setPassword("Manoj@123");
		userThirteen.setConfirmPassword("Manoj@123");
		userThirteen.setPhoneNumber(9000000013L);
		userThirteen.setCourse("Software Testing");
		userThirteen.setQualification("BTech");
		userThirteen.setInstitute("MNO College");

		result = eduSmart.createAccount(userThirteen);
		System.out.println("Is Account Created : " + result);


		EduSmartUserAccount userFourteen = new EduSmartUserAccount();
		userFourteen.setName("Asha");
		userFourteen.setEmail("asha@gmail.com");
		userFourteen.setPassword("Asha@123");
		userFourteen.setConfirmPassword("Asha@123");
		userFourteen.setPhoneNumber(9000000014L);
		userFourteen.setCourse("DevOps");
		userFourteen.setQualification("BSc");
		userFourteen.setInstitute("PQR Institute");

		result = eduSmart.createAccount(userFourteen);
		System.out.println("Is Account Created : " + result);


		EduSmartUserAccount userFifteen = new EduSmartUserAccount();
		userFifteen.setName("Deepak");
		userFifteen.setEmail("deepak@gmail.com");
		userFifteen.setPassword("Deepak@123");
		userFifteen.setConfirmPassword("Deepak@123");
		userFifteen.setPhoneNumber(9000000015L);
		userFifteen.setCourse("AI/ML");
		userFifteen.setQualification("MTech");
		userFifteen.setInstitute("STU University");

		result = eduSmart.createAccount(userFifteen);
		System.out.println("Is Account Created : " + result);


		EduSmartUserAccount userSixteen = new EduSmartUserAccount();
		userSixteen.setName("Nisha");
		userSixteen.setEmail("nisha@gmail.com");
		userSixteen.setPassword("Nisha@123");
		userSixteen.setConfirmPassword("Nisha@123");
		userSixteen.setPhoneNumber(9000000016L);
		userSixteen.setCourse("Data Science");
		userSixteen.setQualification("BCA");
		userSixteen.setInstitute("VWX College");

		result = eduSmart.createAccount(userSixteen);
		System.out.println("Is Account Created : " + result);


		EduSmartUserAccount userSeventeen = new EduSmartUserAccount();
		userSeventeen.setName("Ramesh");
		userSeventeen.setEmail("ramesh@gmail.com");
		userSeventeen.setPassword("Ramesh@123");
		userSeventeen.setConfirmPassword("Ramesh@123");
		userSeventeen.setPhoneNumber(9000000017L);
		userSeventeen.setCourse("Cloud Computing");
		userSeventeen.setQualification("BTech");
		userSeventeen.setInstitute("YZA Institute");

		result = eduSmart.createAccount(userSeventeen);
		System.out.println("Is Account Created : " + result);


		EduSmartUserAccount userEighteen = new EduSmartUserAccount();
		userEighteen.setName("Kavya");
		userEighteen.setEmail("kavya@gmail.com");
		userEighteen.setPassword("Kavya@123");
		userEighteen.setConfirmPassword("Kavya@123");
		userEighteen.setPhoneNumber(9000000018L);
		userEighteen.setCourse("UI/UX Design");
		userEighteen.setQualification("BDes");
		userEighteen.setInstitute("BCD Design College");

		result = eduSmart.createAccount(userEighteen);
		System.out.println("Is Account Created : " + result);


		EduSmartUserAccount userNineteen = new EduSmartUserAccount();
		userNineteen.setName("Arvind");
		userNineteen.setEmail("arvind@gmail.com");
		userNineteen.setPassword("Arvind@123");
		userNineteen.setConfirmPassword("Arvind@123");
		userNineteen.setPhoneNumber(9000000019L);
		userNineteen.setCourse("Full Stack Development");
		userNineteen.setQualification("BTech");
		userNineteen.setInstitute("EFG University");

		result = eduSmart.createAccount(userNineteen);
		System.out.println("Is Account Created : " + result);
		
        eduSmart.getUserInfo();
    }
}