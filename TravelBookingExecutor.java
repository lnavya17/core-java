class TravelBookingExecutor {
    public static void main(String[] args){

        TravelBooking travel = new TravelBooking();

        TravelBookingUserAccount userOne = new TravelBookingUserAccount();
        userOne.setName("Aditya");
        userOne.setEmail("aditya@gmail.com");
        userOne.setPassword("Aditya@123");
        userOne.setConfirmPassword("Aditya@123");
        userOne.setPhoneNumber(9800000001L);
        userOne.setDestination("Goa");
        userOne.setTravelDate("10-06-2026");
        userOne.setNumberOfPassengers(2);

        boolean result = travel.createAccount(userOne);
        System.out.println("Is Account Created : " + result);


        TravelBookingUserAccount userTwo = new TravelBookingUserAccount();
        userTwo.setName("Bhavana");
        userTwo.setEmail("bhavana@gmail.com");
        userTwo.setPassword("Bhavana@123");
        userTwo.setConfirmPassword("Bhavana@123");
        userTwo.setPhoneNumber(9800000002L);
        userTwo.setDestination("Kerala");
        userTwo.setTravelDate("12-06-2026");
        userTwo.setNumberOfPassengers(3);

        result = travel.createAccount(userTwo);
        System.out.println("Is Account Created : " + result);


        TravelBookingUserAccount userThree = new TravelBookingUserAccount();
        userThree.setName("Charan");
        userThree.setEmail("charan@gmail.com");
        userThree.setPassword("Charan@123");
        userThree.setConfirmPassword("Charan@123");
        userThree.setPhoneNumber(9800000003L);
        userThree.setDestination("Delhi");
        userThree.setTravelDate("15-06-2026");
        userThree.setNumberOfPassengers(1);

        result = travel.createAccount(userThree);
        System.out.println("Is Account Created : " + result);


        TravelBookingUserAccount userFour = new TravelBookingUserAccount();
        userFour.setName("Divya");
        userFour.setEmail("divya@gmail.com");
        userFour.setPassword("Divya@123");
        userFour.setConfirmPassword("Divya@123");
        userFour.setPhoneNumber(9800000004L);
        userFour.setDestination("Manali");
        userFour.setTravelDate("18-06-2026");
        userFour.setNumberOfPassengers(4);

        result = travel.createAccount(userFour);
        System.out.println("Is Account Created : " + result);


        TravelBookingUserAccount userFive = new TravelBookingUserAccount();
        userFive.setName("Eshwar");
        userFive.setEmail("eshwar@gmail.com");
        userFive.setPassword("Eshwar@123");
        userFive.setConfirmPassword("Eshwar@123");
        userFive.setPhoneNumber(9800000005L);
        userFive.setDestination("Ooty");
        userFive.setTravelDate("20-06-2026");
        userFive.setNumberOfPassengers(2);

        result = travel.createAccount(userFive);
        System.out.println("Is Account Created : " + result);


        TravelBookingUserAccount userSix = new TravelBookingUserAccount();
        userSix.setName("Sneha");
        userSix.setEmail("sneha@gmail.com");
        userSix.setPassword("Sneha@123");
        userSix.setConfirmPassword("Sneha@123");
        userSix.setPhoneNumber(9800000006L);
        userSix.setDestination("Mysore");
        userSix.setTravelDate("22-06-2026");
        userSix.setNumberOfPassengers(2);

        result = travel.createAccount(userSix);
        System.out.println("Is Account Created : " + result);


        TravelBookingUserAccount userSeven = new TravelBookingUserAccount();
        userSeven.setName("Rahul");
        userSeven.setEmail("rahul@gmail.com");
        userSeven.setPassword("Rahul@123");
        userSeven.setConfirmPassword("Rahul@123");
        userSeven.setPhoneNumber(9800000007L);
        userSeven.setDestination("Hyderabad");
        userSeven.setTravelDate("24-06-2026");
        userSeven.setNumberOfPassengers(3);

        result = travel.createAccount(userSeven);
        System.out.println("Is Account Created : " + result);


        TravelBookingUserAccount userEight = new TravelBookingUserAccount();
        userEight.setName("Divya");
        userEight.setEmail("divya@gmail.com");
        userEight.setPassword("Divya@123");
        userEight.setConfirmPassword("Divya@123");
        userEight.setPhoneNumber(9800000008L);
        userEight.setDestination("Chennai");
        userEight.setTravelDate("26-06-2026");
        userEight.setNumberOfPassengers(1);

        result = travel.createAccount(userEight);
        System.out.println("Is Account Created : " + result);


        TravelBookingUserAccount userNine = new TravelBookingUserAccount();
        userNine.setName("Arjun");
        userNine.setEmail("arjun@gmail.com");
        userNine.setPassword("Arjun@123");
        userNine.setConfirmPassword("Arjun@123");
        userNine.setPhoneNumber(9800000009L);
        userNine.setDestination("Pune");
        userNine.setTravelDate("28-06-2026");
        userNine.setNumberOfPassengers(2);

        result = travel.createAccount(userNine);
        System.out.println("Is Account Created : " + result);


        TravelBookingUserAccount userTen = new TravelBookingUserAccount();
        userTen.setName("Meena");
        userTen.setEmail("meena@gmail.com");
        userTen.setPassword("Meena@123");
        userTen.setConfirmPassword("Meena@123");
        userTen.setPhoneNumber(9800000010L);
        userTen.setDestination("Mumbai");
        userTen.setTravelDate("30-06-2026");
        userTen.setNumberOfPassengers(4);

        result = travel.createAccount(userTen);
        System.out.println("Is Account Created : " + result);


        TravelBookingUserAccount userEleven = new TravelBookingUserAccount();
        userEleven.setName("Suresh");
        userEleven.setEmail("suresh@gmail.com");
        userEleven.setPassword("Suresh@123");
        userEleven.setConfirmPassword("Suresh@123");
        userEleven.setPhoneNumber(9800000011L);
        userEleven.setDestination("Kolkata");
        userEleven.setTravelDate("02-07-2026");
        userEleven.setNumberOfPassengers(2);

        result = travel.createAccount(userEleven);
        System.out.println("Is Account Created : " + result);


        TravelBookingUserAccount userTwelve = new TravelBookingUserAccount();
        userTwelve.setName("Lakshmi");
        userTwelve.setEmail("lakshmi@gmail.com");
        userTwelve.setPassword("Lakshmi@123");
        userTwelve.setConfirmPassword("Lakshmi@123");
        userTwelve.setPhoneNumber(9800000012L);
        userTwelve.setDestination("Jaipur");
        userTwelve.setTravelDate("04-07-2026");
        userTwelve.setNumberOfPassengers(3);

        result = travel.createAccount(userTwelve);
        System.out.println("Is Account Created : " + result);


        TravelBookingUserAccount userThirteen = new TravelBookingUserAccount();
        userThirteen.setName("Manoj");
        userThirteen.setEmail("manoj@gmail.com");
        userThirteen.setPassword("Manoj@123");
        userThirteen.setConfirmPassword("Manoj@123");
        userThirteen.setPhoneNumber(9800000013L);
        userThirteen.setDestination("Agra");
        userThirteen.setTravelDate("06-07-2026");
        userThirteen.setNumberOfPassengers(1);

        result = travel.createAccount(userThirteen);
        System.out.println("Is Account Created : " + result);


        TravelBookingUserAccount userFourteen = new TravelBookingUserAccount();
        userFourteen.setName("Asha");
        userFourteen.setEmail("asha@gmail.com");
        userFourteen.setPassword("Asha@123");
        userFourteen.setConfirmPassword("Asha@123");
        userFourteen.setPhoneNumber(9800000014L);
        userFourteen.setDestination("Shimla");
        userFourteen.setTravelDate("08-07-2026");
        userFourteen.setNumberOfPassengers(2);

        result = travel.createAccount(userFourteen);
        System.out.println("Is Account Created : " + result);


        TravelBookingUserAccount userFifteen = new TravelBookingUserAccount();
        userFifteen.setName("Deepak");
        userFifteen.setEmail("deepak@gmail.com");
        userFifteen.setPassword("Deepak@123");
        userFifteen.setConfirmPassword("Deepak@123");
        userFifteen.setPhoneNumber(9800000015L);
        userFifteen.setDestination("Darjeeling");
        userFifteen.setTravelDate("10-07-2026");
        userFifteen.setNumberOfPassengers(3);

        result = travel.createAccount(userFifteen);
        System.out.println("Is Account Created : " + result);


        TravelBookingUserAccount userSixteen = new TravelBookingUserAccount();
        userSixteen.setName("Nisha");
        userSixteen.setEmail("nisha@gmail.com");
        userSixteen.setPassword("Nisha@123");
        userSixteen.setConfirmPassword("Nisha@123");
        userSixteen.setPhoneNumber(9800000016L);
        userSixteen.setDestination("Coorg");
        userSixteen.setTravelDate("12-07-2026");
        userSixteen.setNumberOfPassengers(2);

        result = travel.createAccount(userSixteen);
        System.out.println("Is Account Created : " + result);


        TravelBookingUserAccount userSeventeen = new TravelBookingUserAccount();
        userSeventeen.setName("Ramesh");
        userSeventeen.setEmail("ramesh@gmail.com");
        userSeventeen.setPassword("Ramesh@123");
        userSeventeen.setConfirmPassword("Ramesh@123");
        userSeventeen.setPhoneNumber(9800000017L);
        userSeventeen.setDestination("Udaipur");
        userSeventeen.setTravelDate("14-07-2026");
        userSeventeen.setNumberOfPassengers(2);

        result = travel.createAccount(userSeventeen);
        System.out.println("Is Account Created : " + result);


        TravelBookingUserAccount userEighteen = new TravelBookingUserAccount();
        userEighteen.setName("Kavya");
        userEighteen.setEmail("kavya@gmail.com");
        userEighteen.setPassword("Kavya@123");
        userEighteen.setConfirmPassword("Kavya@123");
        userEighteen.setPhoneNumber(9800000018L);
        userEighteen.setDestination("Varanasi");
        userEighteen.setTravelDate("16-07-2026");
        userEighteen.setNumberOfPassengers(1);

        result = travel.createAccount(userEighteen);
        System.out.println("Is Account Created : " + result);


        TravelBookingUserAccount userNineteen = new TravelBookingUserAccount();
        userNineteen.setName("Arvind");
        userNineteen.setEmail("arvind@gmail.com");
        userNineteen.setPassword("Arvind@123");
        userNineteen.setConfirmPassword("Arvind@123");
        userNineteen.setPhoneNumber(9800000019L);
        userNineteen.setDestination("Amritsar");
        userNineteen.setTravelDate("18-07-2026");
        userNineteen.setNumberOfPassengers(2);

        result = travel.createAccount(userNineteen);
        System.out.println("Is Account Created : " + result);

        travel.getUserInfo();
    }
}