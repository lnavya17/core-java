class HotelBookingExecutor {
    public static void main(String[] args){

        HotelBooking hotel = new HotelBooking();

        HotelBookingUserAccount userOne = new HotelBookingUserAccount();
        userOne.setName("Aditya");
        userOne.setEmail("aditya@gmail.com");
        userOne.setPassword("Aditya@123");
        userOne.setConfirmPassword("Aditya@123");
        userOne.setPhoneNumber(8800000001L);
        userOne.setHotelName("Taj Hotel");
        userOne.setRoomType("Deluxe");
        userOne.setNumberOfDays(2);
        boolean result = hotel.createAccount(userOne);
        System.out.println("Is Account Created : " + result);


        HotelBookingUserAccount userTwo = new HotelBookingUserAccount();
        userTwo.setName("Bhavana");
        userTwo.setEmail("bhavana@gmail.com");
        userTwo.setPassword("Bhavana@123");
        userTwo.setConfirmPassword("Bhavana@123");
        userTwo.setPhoneNumber(8800000002L);
        userTwo.setHotelName("Oberoi");
        userTwo.setRoomType("Suite");
        userTwo.setNumberOfDays(3);
        result = hotel.createAccount(userTwo);
        System.out.println("Is Account Created : " + result);


        HotelBookingUserAccount userThree = new HotelBookingUserAccount();
        userThree.setName("Charan");
        userThree.setEmail("charan@gmail.com");
        userThree.setPassword("Charan@123");
        userThree.setConfirmPassword("Charan@123");
        userThree.setPhoneNumber(8800000003L);
        userThree.setHotelName("ITC");
        userThree.setRoomType("Standard");
        userThree.setNumberOfDays(1);
        result = hotel.createAccount(userThree);
        System.out.println("Is Account Created : " + result);


        HotelBookingUserAccount userFour = new HotelBookingUserAccount();
        userFour.setName("Divya");
        userFour.setEmail("divya@gmail.com");
        userFour.setPassword("Divya@123");
        userFour.setConfirmPassword("Divya@123");
        userFour.setPhoneNumber(8800000004L);
        userFour.setHotelName("Leela Palace");
        userFour.setRoomType("Deluxe");
        userFour.setNumberOfDays(2);
        result = hotel.createAccount(userFour);
        System.out.println("Is Account Created : " + result);


        HotelBookingUserAccount userFive = new HotelBookingUserAccount();
        userFive.setName("Eshwar");
        userFive.setEmail("eshwar@gmail.com");
        userFive.setPassword("Eshwar@123");
        userFive.setConfirmPassword("Eshwar@123");
        userFive.setPhoneNumber(8800000005L);
        userFive.setHotelName("Radisson");
        userFive.setRoomType("Suite");
        userFive.setNumberOfDays(4);
        result = hotel.createAccount(userFive);
        System.out.println("Is Account Created : " + result);


        HotelBookingUserAccount userSix = new HotelBookingUserAccount();
        userSix.setName("Sneha");
        userSix.setEmail("sneha@gmail.com");
        userSix.setPassword("Sneha@123");
        userSix.setConfirmPassword("Sneha@123");
        userSix.setPhoneNumber(8800000006L);
        userSix.setHotelName("Marriott");
        userSix.setRoomType("Standard");
        userSix.setNumberOfDays(2);
        result = hotel.createAccount(userSix);
        System.out.println("Is Account Created : " + result);


        HotelBookingUserAccount userSeven = new HotelBookingUserAccount();
        userSeven.setName("Rahul");
        userSeven.setEmail("rahul@gmail.com");
        userSeven.setPassword("Rahul@123");
        userSeven.setConfirmPassword("Rahul@123");
        userSeven.setPhoneNumber(8800000007L);
        userSeven.setHotelName("Hyatt");
        userSeven.setRoomType("Deluxe");
        userSeven.setNumberOfDays(3);
        result = hotel.createAccount(userSeven);
        System.out.println("Is Account Created : " + result);


        HotelBookingUserAccount userEight = new HotelBookingUserAccount();
        userEight.setName("Anita");
        userEight.setEmail("anita@gmail.com");
        userEight.setPassword("Anita@123");
        userEight.setConfirmPassword("Anita@123");
        userEight.setPhoneNumber(8800000008L);
        userEight.setHotelName("Holiday Inn");
        userEight.setRoomType("Suite");
        userEight.setNumberOfDays(1);
        result = hotel.createAccount(userEight);
        System.out.println("Is Account Created : " + result);


        HotelBookingUserAccount userNine = new HotelBookingUserAccount();
        userNine.setName("Arjun");
        userNine.setEmail("arjun@gmail.com");
        userNine.setPassword("Arjun@123");
        userNine.setConfirmPassword("Arjun@123");
        userNine.setPhoneNumber(8800000009L);
        userNine.setHotelName("Sheraton");
        userNine.setRoomType("Standard");
        userNine.setNumberOfDays(2);
        result = hotel.createAccount(userNine);
        System.out.println("Is Account Created : " + result);


        HotelBookingUserAccount userTen = new HotelBookingUserAccount();
        userTen.setName("Meena");
        userTen.setEmail("meena@gmail.com");
        userTen.setPassword("Meena@123");
        userTen.setConfirmPassword("Meena@123");
        userTen.setPhoneNumber(8800000010L);
        userTen.setHotelName("Novotel");
        userTen.setRoomType("Deluxe");
        userTen.setNumberOfDays(3);
        result = hotel.createAccount(userTen);
        System.out.println("Is Account Created : " + result);


        HotelBookingUserAccount userEleven = new HotelBookingUserAccount();
        userEleven.setName("Suresh");
        userEleven.setEmail("suresh@gmail.com");
        userEleven.setPassword("Suresh@123");
        userEleven.setConfirmPassword("Suresh@123");
        userEleven.setPhoneNumber(8800000011L);
        userEleven.setHotelName("Lemon Tree");
        userEleven.setRoomType("Suite");
        userEleven.setNumberOfDays(2);
        result = hotel.createAccount(userEleven);
        System.out.println("Is Account Created : " + result);


        HotelBookingUserAccount userTwelve = new HotelBookingUserAccount();
        userTwelve.setName("Lakshmi");
        userTwelve.setEmail("lakshmi@gmail.com");
        userTwelve.setPassword("Lakshmi@123");
        userTwelve.setConfirmPassword("Lakshmi@123");
        userTwelve.setPhoneNumber(8800000012L);
        userTwelve.setHotelName("Vivanta");
        userTwelve.setRoomType("Standard");
        userTwelve.setNumberOfDays(1);
        result = hotel.createAccount(userTwelve);
        System.out.println("Is Account Created : " + result);


        HotelBookingUserAccount userThirteen = new HotelBookingUserAccount();
        userThirteen.setName("Manoj");
        userThirteen.setEmail("manoj@gmail.com");
        userThirteen.setPassword("Manoj@123");
        userThirteen.setConfirmPassword("Manoj@123");
        userThirteen.setPhoneNumber(8800000013L);
        userThirteen.setHotelName("Park Plaza");
        userThirteen.setRoomType("Deluxe");
        userThirteen.setNumberOfDays(2);
        result = hotel.createAccount(userThirteen);
        System.out.println("Is Account Created : " + result);


        HotelBookingUserAccount userFourteen = new HotelBookingUserAccount();
        userFourteen.setName("Asha");
        userFourteen.setEmail("asha@gmail.com");
        userFourteen.setPassword("Asha@123");
        userFourteen.setConfirmPassword("Asha@123");
        userFourteen.setPhoneNumber(8800000014L);
        userFourteen.setHotelName("The Lalit");
        userFourteen.setRoomType("Suite");
        userFourteen.setNumberOfDays(3);
        result = hotel.createAccount(userFourteen);
        System.out.println("Is Account Created : " + result);


        HotelBookingUserAccount userFifteen = new HotelBookingUserAccount();
        userFifteen.setName("Deepak");
        userFifteen.setEmail("deepak@gmail.com");
        userFifteen.setPassword("Deepak@123");
        userFifteen.setConfirmPassword("Deepak@123");
        userFifteen.setPhoneNumber(8800000015L);
        userFifteen.setHotelName("Fortune");
        userFifteen.setRoomType("Standard");
        userFifteen.setNumberOfDays(2);
        result = hotel.createAccount(userFifteen);
        System.out.println("Is Account Created : " + result);


        HotelBookingUserAccount userSixteen = new HotelBookingUserAccount();
        userSixteen.setName("Nisha");
        userSixteen.setEmail("nisha@gmail.com");
        userSixteen.setPassword("Nisha@123");
        userSixteen.setConfirmPassword("Nisha@123");
        userSixteen.setPhoneNumber(8800000016L);
        userSixteen.setHotelName("Royal Orchid");
        userSixteen.setRoomType("Deluxe");
        userSixteen.setNumberOfDays(1);
        result = hotel.createAccount(userSixteen);
        System.out.println("Is Account Created : " + result);


        HotelBookingUserAccount userSeventeen = new HotelBookingUserAccount();
        userSeventeen.setName("Ramesh");
        userSeventeen.setEmail("ramesh@gmail.com");
        userSeventeen.setPassword("Ramesh@123");
        userSeventeen.setConfirmPassword("Ramesh@123");
        userSeventeen.setPhoneNumber(8800000017L);
        userSeventeen.setHotelName("Keys Select");
        userSeventeen.setRoomType("Suite");
        userSeventeen.setNumberOfDays(2);
        result = hotel.createAccount(userSeventeen);
        System.out.println("Is Account Created : " + result);


        HotelBookingUserAccount userEighteen = new HotelBookingUserAccount();
        userEighteen.setName("Kavya");
        userEighteen.setEmail("kavya@gmail.com");
        userEighteen.setPassword("Kavya@123");
        userEighteen.setConfirmPassword("Kavya@123");
        userEighteen.setPhoneNumber(8800000018L);
        userEighteen.setHotelName("Treebo");
        userEighteen.setRoomType("Standard");
        userEighteen.setNumberOfDays(1);
        result = hotel.createAccount(userEighteen);
        System.out.println("Is Account Created : " + result);


        HotelBookingUserAccount userNineteen = new HotelBookingUserAccount();
        userNineteen.setName("Arvind");
        userNineteen.setEmail("arvind@gmail.com");
        userNineteen.setPassword("Arvind@123");
        userNineteen.setConfirmPassword("Arvind@123");
        userNineteen.setPhoneNumber(8800000019L);
        userNineteen.setHotelName("FabHotel");
        userNineteen.setRoomType("Deluxe");
        userNineteen.setNumberOfDays(2);
        result = hotel.createAccount(userNineteen);
        System.out.println("Is Account Created : " + result);


        hotel.getUserInfo();
    }
}