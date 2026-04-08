class HealthCareExecutor {
    public static void main(String[] args){

        HealthCarePlus health = new HealthCarePlus();

        HealthCareUserAccount userOne = new HealthCareUserAccount();
        userOne.setName("Aman");
        userOne.setEmail("aman@gmail.com");
        userOne.setPassword("Aman@123");
        userOne.setConfirmPassword("Aman@123");
        userOne.setPhoneNumber(9000000001L);
        userOne.setDoctorName("Dr. Rao");
        userOne.setSpecialization("Cardiology");
        userOne.setAppointmentDate("10-06-2026");

        boolean result = health.createAccount(userOne);
        System.out.println("Is Account Created : " + result);


        HealthCareUserAccount userTwo = new HealthCareUserAccount();
        userTwo.setName("Neha");
        userTwo.setEmail("neha@gmail.com");
        userTwo.setPassword("Neha@123");
        userTwo.setConfirmPassword("Neha@123");
        userTwo.setPhoneNumber(9000000002L);
        userTwo.setDoctorName("Dr. Sharma");
        userTwo.setSpecialization("Dermatology");
        userTwo.setAppointmentDate("12-06-2026");

        result = health.createAccount(userTwo);
        System.out.println("Is Account Created : " + result);


        HealthCareUserAccount userThree = new HealthCareUserAccount();
        userThree.setName("Ravi");
        userThree.setEmail("ravi@gmail.com");
        userThree.setPassword("Ravi@123");
        userThree.setConfirmPassword("Ravi@123");
        userThree.setPhoneNumber(9000000003L);
        userThree.setDoctorName("Dr. Mehta");
        userThree.setSpecialization("Orthopedics");
        userThree.setAppointmentDate("15-06-2026");

        result = health.createAccount(userThree);
        System.out.println("Is Account Created : " + result);


        HealthCareUserAccount userFour = new HealthCareUserAccount();
        userFour.setName("Priya");
        userFour.setEmail("priya@gmail.com");
        userFour.setPassword("Priya@123");
        userFour.setConfirmPassword("Priya@123");
        userFour.setPhoneNumber(9000000004L);
        userFour.setDoctorName("Dr. Patel");
        userFour.setSpecialization("Pediatrics");
        userFour.setAppointmentDate("18-06-2026");

        result = health.createAccount(userFour);
        System.out.println("Is Account Created : " + result);


        HealthCareUserAccount userFive = new HealthCareUserAccount();
        userFive.setName("Karthik");
        userFive.setEmail("karthik@gmail.com");
        userFive.setPassword("Karthik@123");
        userFive.setConfirmPassword("Karthik@123");
        userFive.setPhoneNumber(9000000005L);
        userFive.setDoctorName("Dr. Singh");
        userFive.setSpecialization("Neurology");
        userFive.setAppointmentDate("20-06-2026");

        result = health.createAccount(userFive);
        System.out.println("Is Account Created : " + result);
		
		HealthCareUserAccount userSix = new HealthCareUserAccount();
		userSix.setName("Sneha");
		userSix.setEmail("sneha@gmail.com");
		userSix.setPassword("Sneha@123");
		userSix.setConfirmPassword("Sneha@123");
		userSix.setPhoneNumber(9000000006L);
		userSix.setDoctorName("Dr. Reddy");
		userSix.setSpecialization("Cardiology");
		userSix.setAppointmentDate("22-06-2026");

		result = health.createAccount(userSix);
		System.out.println("Is Account Created : " + result);


		HealthCareUserAccount userSeven = new HealthCareUserAccount();
		userSeven.setName("Rahul");
		userSeven.setEmail("rahul@gmail.com");
		userSeven.setPassword("Rahul@123");
		userSeven.setConfirmPassword("Rahul@123");
		userSeven.setPhoneNumber(9000000007L);
		userSeven.setDoctorName("Dr. Mehta");
		userSeven.setSpecialization("Orthopedics");
		userSeven.setAppointmentDate("24-06-2026");

		result = health.createAccount(userSeven);
		System.out.println("Is Account Created : " + result);


		HealthCareUserAccount userEight = new HealthCareUserAccount();
		userEight.setName("Divya");
		userEight.setEmail("divya@gmail.com");
		userEight.setPassword("Divya@123");
		userEight.setConfirmPassword("Divya@123");
		userEight.setPhoneNumber(9000000008L);
		userEight.setDoctorName("Dr. Sharma");
		userEight.setSpecialization("Dermatology");
		userEight.setAppointmentDate("26-06-2026");

		result = health.createAccount(userEight);
		System.out.println("Is Account Created : " + result);


		HealthCareUserAccount userNine = new HealthCareUserAccount();
		userNine.setName("Arjun");
		userNine.setEmail("arjun@gmail.com");
		userNine.setPassword("Arjun@123");
		userNine.setConfirmPassword("Arjun@123");
		userNine.setPhoneNumber(9000000009L);
		userNine.setDoctorName("Dr. Gupta");
		userNine.setSpecialization("ENT");
		userNine.setAppointmentDate("28-06-2026");

		result = health.createAccount(userNine);
		System.out.println("Is Account Created : " + result);


		HealthCareUserAccount userTen = new HealthCareUserAccount();
		userTen.setName("Meena");
		userTen.setEmail("meena@gmail.com");
		userTen.setPassword("Meena@123");
		userTen.setConfirmPassword("Meena@123");
		userTen.setPhoneNumber(9000000010L);
		userTen.setDoctorName("Dr. Iyer");
		userTen.setSpecialization("Gynecology");
		userTen.setAppointmentDate("30-06-2026");

		result = health.createAccount(userTen);
		System.out.println("Is Account Created : " + result);


		HealthCareUserAccount userEleven = new HealthCareUserAccount();
		userEleven.setName("Suresh");
		userEleven.setEmail("suresh@gmail.com");
		userEleven.setPassword("Suresh@123");
		userEleven.setConfirmPassword("Suresh@123");
		userEleven.setPhoneNumber(9000000011L);
		userEleven.setDoctorName("Dr. Khan");
		userEleven.setSpecialization("General Medicine");
		userEleven.setAppointmentDate("02-07-2026");

		result = health.createAccount(userEleven);
		System.out.println("Is Account Created : " + result);


		HealthCareUserAccount userTwelve = new HealthCareUserAccount();
		userTwelve.setName("Lakshmi");
		userTwelve.setEmail("lakshmi@gmail.com");
		userTwelve.setPassword("Lakshmi@123");
		userTwelve.setConfirmPassword("Lakshmi@123");
		userTwelve.setPhoneNumber(9000000012L);
		userTwelve.setDoctorName("Dr. Patel");
		userTwelve.setSpecialization("Pediatrics");
		userTwelve.setAppointmentDate("04-07-2026");

		result = health.createAccount(userTwelve);
		System.out.println("Is Account Created : " + result);


		HealthCareUserAccount userThirteen = new HealthCareUserAccount();
		userThirteen.setName("Manoj");
		userThirteen.setEmail("manoj@gmail.com");
		userThirteen.setPassword("Manoj@123");
		userThirteen.setConfirmPassword("Manoj@123");
		userThirteen.setPhoneNumber(9000000013L);
		userThirteen.setDoctorName("Dr. Das");
		userThirteen.setSpecialization("Neurology");
		userThirteen.setAppointmentDate("06-07-2026");

		result = health.createAccount(userThirteen);
		System.out.println("Is Account Created : " + result);


		HealthCareUserAccount userFourteen = new HealthCareUserAccount();
		userFourteen.setName("Asha");
		userFourteen.setEmail("asha@gmail.com");
		userFourteen.setPassword("Asha@123");
		userFourteen.setConfirmPassword("Asha@123");
		userFourteen.setPhoneNumber(9000000014L);
		userFourteen.setDoctorName("Dr. Nair");
		userFourteen.setSpecialization("Dermatology");
		userFourteen.setAppointmentDate("08-07-2026");

		result = health.createAccount(userFourteen);
		System.out.println("Is Account Created : " + result);


		HealthCareUserAccount userFifteen = new HealthCareUserAccount();
		userFifteen.setName("Deepak");
		userFifteen.setEmail("deepak@gmail.com");
		userFifteen.setPassword("Deepak@123");
		userFifteen.setConfirmPassword("Deepak@123");
		userFifteen.setPhoneNumber(9000000015L);
		userFifteen.setDoctorName("Dr. Verma");
		userFifteen.setSpecialization("Cardiology");
		userFifteen.setAppointmentDate("10-07-2026");

		result = health.createAccount(userFifteen);
		System.out.println("Is Account Created : " + result);


		HealthCareUserAccount userSixteen = new HealthCareUserAccount();
		userSixteen.setName("Nisha");
		userSixteen.setEmail("nisha@gmail.com");
		userSixteen.setPassword("Nisha@123");
		userSixteen.setConfirmPassword("Nisha@123");
		userSixteen.setPhoneNumber(9000000016L);
		userSixteen.setDoctorName("Dr. Roy");
		userSixteen.setSpecialization("Orthopedics");
		userSixteen.setAppointmentDate("12-07-2026");

		result = health.createAccount(userSixteen);
		System.out.println("Is Account Created : " + result);


		HealthCareUserAccount userSeventeen = new HealthCareUserAccount();
		userSeventeen.setName("Ramesh");
		userSeventeen.setEmail("ramesh@gmail.com");
		userSeventeen.setPassword("Ramesh@123");
		userSeventeen.setConfirmPassword("Ramesh@123");
		userSeventeen.setPhoneNumber(9000000017L);
		userSeventeen.setDoctorName("Dr. Joshi");
		userSeventeen.setSpecialization("ENT");
		userSeventeen.setAppointmentDate("14-07-2026");

		result = health.createAccount(userSeventeen);
		System.out.println("Is Account Created : " + result);


		HealthCareUserAccount userEighteen = new HealthCareUserAccount();
		userEighteen.setName("Kavya");
		userEighteen.setEmail("kavya@gmail.com");
		userEighteen.setPassword("Kavya@123");
		userEighteen.setConfirmPassword("Kavya@123");
		userEighteen.setPhoneNumber(9000000018L);
		userEighteen.setDoctorName("Dr. Kulkarni");
		userEighteen.setSpecialization("Gynecology");
		userEighteen.setAppointmentDate("16-07-2026");

		result = health.createAccount(userEighteen);
		System.out.println("Is Account Created : " + result);


		HealthCareUserAccount userNineteen = new HealthCareUserAccount();
		userNineteen.setName("Arvind");
		userNineteen.setEmail("arvind@gmail.com");
		userNineteen.setPassword("Arvind@123");
		userNineteen.setConfirmPassword("Arvind@123");
		userNineteen.setPhoneNumber(9000000019L);
		userNineteen.setDoctorName("Dr. Shetty");
		userNineteen.setSpecialization("General Medicine");
		userNineteen.setAppointmentDate("18-07-2026");

		result = health.createAccount(userNineteen);
		System.out.println("Is Account Created : " + result);
		
        health.getUserInfo();
    }
}