class CabBookingExecutor {
    public static void main(String[] args){

        CabBooking cab = new CabBooking();

        CabBookingUserAccount userOne = new CabBookingUserAccount();
        userOne.setName("Aditya");
        userOne.setEmail("aditya@gmail.com");
        userOne.setPassword("Aditya@123");
        userOne.setConfirmPassword("Aditya@123");
        userOne.setPhoneNumber(9900000001L);
        userOne.setPickupLocation("BTM");
        userOne.setDropLocation("Whitefield");
        userOne.setCabType("Mini");
        boolean result = cab.createAccount(userOne);
        System.out.println("Is Account Created : " + result);


        CabBookingUserAccount userTwo = new CabBookingUserAccount();
        userTwo.setName("Bhavana");
        userTwo.setEmail("bhavana@gmail.com");
        userTwo.setPassword("Bhavana@123");
        userTwo.setConfirmPassword("Bhavana@123");
        userTwo.setPhoneNumber(9900000002L);
        userTwo.setPickupLocation("Indiranagar");
        userTwo.setDropLocation("Electronic City");
        userTwo.setCabType("Sedan");
        result = cab.createAccount(userTwo);
        System.out.println("Is Account Created : " + result);


        CabBookingUserAccount userThree = new CabBookingUserAccount();
        userThree.setName("Charan");
        userThree.setEmail("charan@gmail.com");
        userThree.setPassword("Charan@123");
        userThree.setConfirmPassword("Charan@123");
        userThree.setPhoneNumber(9900000003L);
        userThree.setPickupLocation("Jayanagar");
        userThree.setDropLocation("Hebbal");
        userThree.setCabType("SUV");
        result = cab.createAccount(userThree);
        System.out.println("Is Account Created : " + result);


        CabBookingUserAccount userFour = new CabBookingUserAccount();
        userFour.setName("Divya");
        userFour.setEmail("divya@gmail.com");
        userFour.setPassword("Divya@123");
        userFour.setConfirmPassword("Divya@123");
        userFour.setPhoneNumber(9900000004L);
        userFour.setPickupLocation("HSR Layout");
        userFour.setDropLocation("Marathahalli");
        userFour.setCabType("Mini");
        result = cab.createAccount(userFour);
        System.out.println("Is Account Created : " + result);


        CabBookingUserAccount userFive = new CabBookingUserAccount();
        userFive.setName("Eshwar");
        userFive.setEmail("eshwar@gmail.com");
        userFive.setPassword("Eshwar@123");
        userFive.setConfirmPassword("Eshwar@123");
        userFive.setPhoneNumber(9900000005L);
        userFive.setPickupLocation("Koramangala");
        userFive.setDropLocation("Yelahanka");
        userFive.setCabType("Sedan");
        result = cab.createAccount(userFive);
        System.out.println("Is Account Created : " + result);


        CabBookingUserAccount userSix = new CabBookingUserAccount();
        userSix.setName("Sneha");
        userSix.setEmail("sneha@gmail.com");
        userSix.setPassword("Sneha@123");
        userSix.setConfirmPassword("Sneha@123");
        userSix.setPhoneNumber(9900000006L);
        userSix.setPickupLocation("Banashankari");
        userSix.setDropLocation("BTM");
        userSix.setCabType("Mini");
        result = cab.createAccount(userSix);
        System.out.println("Is Account Created : " + result);


        CabBookingUserAccount userSeven = new CabBookingUserAccount();
        userSeven.setName("Rahul");
        userSeven.setEmail("rahul@gmail.com");
        userSeven.setPassword("Rahul@123");
        userSeven.setConfirmPassword("Rahul@123");
        userSeven.setPhoneNumber(9900000007L);
        userSeven.setPickupLocation("Malleshwaram");
        userSeven.setDropLocation("Indiranagar");
        userSeven.setCabType("SUV");
        result = cab.createAccount(userSeven);
        System.out.println("Is Account Created : " + result);


        CabBookingUserAccount userEight = new CabBookingUserAccount();
        userEight.setName("Anita");
        userEight.setEmail("anita@gmail.com");
        userEight.setPassword("Anita@123");
        userEight.setConfirmPassword("Anita@123");
        userEight.setPhoneNumber(9900000008L);
        userEight.setPickupLocation("Rajajinagar");
        userEight.setDropLocation("Hebbal");
        userEight.setCabType("Sedan");
        result = cab.createAccount(userEight);
        System.out.println("Is Account Created : " + result);


        CabBookingUserAccount userNine = new CabBookingUserAccount();
        userNine.setName("Arjun");
        userNine.setEmail("arjun@gmail.com");
        userNine.setPassword("Arjun@123");
        userNine.setConfirmPassword("Arjun@123");
        userNine.setPhoneNumber(9900000009L);
        userNine.setPickupLocation("Yeshwanthpur");
        userNine.setDropLocation("Whitefield");
        userNine.setCabType("Mini");
        result = cab.createAccount(userNine);
        System.out.println("Is Account Created : " + result);


        CabBookingUserAccount userTen = new CabBookingUserAccount();
        userTen.setName("Meena");
        userTen.setEmail("meena@gmail.com");
        userTen.setPassword("Meena@123");
        userTen.setConfirmPassword("Meena@123");
        userTen.setPhoneNumber(9900000010L);
        userTen.setPickupLocation("Jayanagar");
        userTen.setDropLocation("Electronic City");
        userTen.setCabType("SUV");
        result = cab.createAccount(userTen);
        System.out.println("Is Account Created : " + result);


        CabBookingUserAccount userEleven = new CabBookingUserAccount();
        userEleven.setName("Suresh");
        userEleven.setEmail("suresh@gmail.com");
        userEleven.setPassword("Suresh@123");
        userEleven.setConfirmPassword("Suresh@123");
        userEleven.setPhoneNumber(9900000011L);
        userEleven.setPickupLocation("Hebbal");
        userEleven.setDropLocation("BTM");
        userEleven.setCabType("Sedan");
        result = cab.createAccount(userEleven);
        System.out.println("Is Account Created : " + result);


        CabBookingUserAccount userTwelve = new CabBookingUserAccount();
        userTwelve.setName("Lakshmi");
        userTwelve.setEmail("lakshmi@gmail.com");
        userTwelve.setPassword("Lakshmi@123");
        userTwelve.setConfirmPassword("Lakshmi@123");
        userTwelve.setPhoneNumber(9900000012L);
        userTwelve.setPickupLocation("Whitefield");
        userTwelve.setDropLocation("Indiranagar");
        userTwelve.setCabType("Mini");
        result = cab.createAccount(userTwelve);
        System.out.println("Is Account Created : " + result);


        CabBookingUserAccount userThirteen = new CabBookingUserAccount();
        userThirteen.setName("Manoj");
        userThirteen.setEmail("manoj@gmail.com");
        userThirteen.setPassword("Manoj@123");
        userThirteen.setConfirmPassword("Manoj@123");
        userThirteen.setPhoneNumber(9900000013L);
        userThirteen.setPickupLocation("HSR Layout");
        userThirteen.setDropLocation("Koramangala");
        userThirteen.setCabType("SUV");
        result = cab.createAccount(userThirteen);
        System.out.println("Is Account Created : " + result);


        CabBookingUserAccount userFourteen = new CabBookingUserAccount();
        userFourteen.setName("Asha");
        userFourteen.setEmail("asha@gmail.com");
        userFourteen.setPassword("Asha@123");
        userFourteen.setConfirmPassword("Asha@123");
        userFourteen.setPhoneNumber(9900000014L);
        userFourteen.setPickupLocation("BTM");
        userFourteen.setDropLocation("Malleshwaram");
        userFourteen.setCabType("Mini");
        result = cab.createAccount(userFourteen);
        System.out.println("Is Account Created : " + result);


        CabBookingUserAccount userFifteen = new CabBookingUserAccount();
        userFifteen.setName("Deepak");
        userFifteen.setEmail("deepak@gmail.com");
        userFifteen.setPassword("Deepak@123");
        userFifteen.setConfirmPassword("Deepak@123");
        userFifteen.setPhoneNumber(9900000015L);
        userFifteen.setPickupLocation("Indiranagar");
        userFifteen.setDropLocation("Yelahanka");
        userFifteen.setCabType("Sedan");
        result = cab.createAccount(userFifteen);
        System.out.println("Is Account Created : " + result);


        CabBookingUserAccount userSixteen = new CabBookingUserAccount();
        userSixteen.setName("Nisha");
        userSixteen.setEmail("nisha@gmail.com");
        userSixteen.setPassword("Nisha@123");
        userSixteen.setConfirmPassword("Nisha@123");
        userSixteen.setPhoneNumber(9900000016L);
        userSixteen.setPickupLocation("Rajajinagar");
        userSixteen.setDropLocation("HSR Layout");
        userSixteen.setCabType("SUV");
        result = cab.createAccount(userSixteen);
        System.out.println("Is Account Created : " + result);


        CabBookingUserAccount userSeventeen = new CabBookingUserAccount();
        userSeventeen.setName("Ramesh");
        userSeventeen.setEmail("ramesh@gmail.com");
        userSeventeen.setPassword("Ramesh@123");
        userSeventeen.setConfirmPassword("Ramesh@123");
        userSeventeen.setPhoneNumber(9900000017L);
        userSeventeen.setPickupLocation("Yelahanka");
        userSeventeen.setDropLocation("BTM");
        userSeventeen.setCabType("Mini");
        result = cab.createAccount(userSeventeen);
        System.out.println("Is Account Created : " + result);


        CabBookingUserAccount userEighteen = new CabBookingUserAccount();
        userEighteen.setName("Kavya");
        userEighteen.setEmail("kavya@gmail.com");
        userEighteen.setPassword("Kavya@123");
        userEighteen.setConfirmPassword("Kavya@123");
        userEighteen.setPhoneNumber(9900000018L);
        userEighteen.setPickupLocation("Hebbal");
        userEighteen.setDropLocation("Whitefield");
        userEighteen.setCabType("Sedan");
        result = cab.createAccount(userEighteen);
        System.out.println("Is Account Created : " + result);


        CabBookingUserAccount userNineteen = new CabBookingUserAccount();
        userNineteen.setName("Arvind");
        userNineteen.setEmail("arvind@gmail.com");
        userNineteen.setPassword("Arvind@123");
        userNineteen.setConfirmPassword("Arvind@123");
        userNineteen.setPhoneNumber(9900000019L);
        userNineteen.setPickupLocation("Koramangala");
        userNineteen.setDropLocation("Electronic City");
        userNineteen.setCabType("SUV");
        result = cab.createAccount(userNineteen);
        System.out.println("Is Account Created : " + result);


        cab.getUserInfo();
    }
}