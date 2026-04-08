class SwiggyExecutor {
    public static void main(String[] args) {

        SwiggyPortal portal = new SwiggyPortal();

        SwiggyUserAccount userOne = new SwiggyUserAccount();
        userOne.setName("Aditya");
        userOne.setEmail("aditya@gmail.com");
        userOne.setPassword("Aditya@123");
        userOne.setConfirmPassword("Aditya@123");
        userOne.setPhoneNumber(8700000001L);
        userOne.setAddress("Bangalore");
        userOne.setRestaurantName("Dominos");
        userOne.setOrderAmount(500);
        boolean result = portal.createAccount(userOne);
        System.out.println("Is Account Created : " + result);


        SwiggyUserAccount userTwo = new SwiggyUserAccount();
        userTwo.setName("Bhavana");
        userTwo.setEmail("bhavana@gmail.com");
        userTwo.setPassword("Bhavana@123");
        userTwo.setConfirmPassword("Bhavana@123");
        userTwo.setPhoneNumber(8700000002L);
        userTwo.setAddress("Hyderabad");
        userTwo.setRestaurantName("KFC");
        userTwo.setOrderAmount(400);
        result = portal.createAccount(userTwo);
        System.out.println("Is Account Created : " + result);


        SwiggyUserAccount userThree = new SwiggyUserAccount();
        userThree.setName("Charan");
        userThree.setEmail("charan@gmail.com");
        userThree.setPassword("Charan@123");
        userThree.setConfirmPassword("Charan@123");
        userThree.setPhoneNumber(8700000003L);
        userThree.setAddress("Chennai");
        userThree.setRestaurantName("A2B");
        userThree.setOrderAmount(300);
        result = portal.createAccount(userThree);
        System.out.println("Is Account Created : " + result);


        SwiggyUserAccount userFour = new SwiggyUserAccount();
        userFour.setName("Divya");
        userFour.setEmail("divya@gmail.com");
        userFour.setPassword("Divya@123");
        userFour.setConfirmPassword("Divya@123");
        userFour.setPhoneNumber(8700000004L);
        userFour.setAddress("Delhi");
        userFour.setRestaurantName("McDonalds");
        userFour.setOrderAmount(350);
        result = portal.createAccount(userFour);
        System.out.println("Is Account Created : " + result);


        SwiggyUserAccount userFive = new SwiggyUserAccount();
        userFive.setName("Eshwar");
        userFive.setEmail("eshwar@gmail.com");
        userFive.setPassword("Eshwar@123");
        userFive.setConfirmPassword("Eshwar@123");
        userFive.setPhoneNumber(8700000005L);
        userFive.setAddress("Mumbai");
        userFive.setRestaurantName("Burger King");
        userFive.setOrderAmount(450);
        result = portal.createAccount(userFive);
        System.out.println("Is Account Created : " + result);


        SwiggyUserAccount userSix = new SwiggyUserAccount();
        userSix.setName("Sneha");
        userSix.setEmail("sneha@gmail.com");
        userSix.setPassword("Sneha@123");
        userSix.setConfirmPassword("Sneha@123");
        userSix.setPhoneNumber(8700000006L);
        userSix.setAddress("Pune");
        userSix.setRestaurantName("Subway");
        userSix.setOrderAmount(250);
        result = portal.createAccount(userSix);
        System.out.println("Is Account Created : " + result);


        SwiggyUserAccount userSeven = new SwiggyUserAccount();
        userSeven.setName("Rahul");
        userSeven.setEmail("rahul@gmail.com");
        userSeven.setPassword("Rahul@123");
        userSeven.setConfirmPassword("Rahul@123");
        userSeven.setPhoneNumber(8700000007L);
        userSeven.setAddress("Kolkata");
        userSeven.setRestaurantName("Pizza Hut");
        userSeven.setOrderAmount(600);
        result = portal.createAccount(userSeven);
        System.out.println("Is Account Created : " + result);


        SwiggyUserAccount userEight = new SwiggyUserAccount();
        userEight.setName("Anita");
        userEight.setEmail("anita@gmail.com");
        userEight.setPassword("Anita@123");
        userEight.setConfirmPassword("Anita@123");
        userEight.setPhoneNumber(8700000008L);
        userEight.setAddress("Jaipur");
        userEight.setRestaurantName("Barbeque Nation");
        userEight.setOrderAmount(800);
        result = portal.createAccount(userEight);
        System.out.println("Is Account Created : " + result);


        SwiggyUserAccount userNine = new SwiggyUserAccount();
        userNine.setName("Arjun");
        userNine.setEmail("arjun@gmail.com");
        userNine.setPassword("Arjun@123");
        userNine.setConfirmPassword("Arjun@123");
        userNine.setPhoneNumber(8700000009L);
        userNine.setAddress("Lucknow");
        userNine.setRestaurantName("Biryani House");
        userNine.setOrderAmount(500);
        result = portal.createAccount(userNine);
        System.out.println("Is Account Created : " + result);


        SwiggyUserAccount userTen = new SwiggyUserAccount();
        userTen.setName("Meena");
        userTen.setEmail("meena@gmail.com");
        userTen.setPassword("Meena@123");
        userTen.setConfirmPassword("Meena@123");
        userTen.setPhoneNumber(8700000010L);
        userTen.setAddress("Bhopal");
        userTen.setRestaurantName("Cafe Coffee Day");
        userTen.setOrderAmount(200);
        result = portal.createAccount(userTen);
        System.out.println("Is Account Created : " + result);


        SwiggyUserAccount userEleven = new SwiggyUserAccount();
        userEleven.setName("Suresh");
        userEleven.setEmail("suresh@gmail.com");
        userEleven.setPassword("Suresh@123");
        userEleven.setConfirmPassword("Suresh@123");
        userEleven.setPhoneNumber(8700000011L);
        userEleven.setAddress("Indore");
        userEleven.setRestaurantName("Tea Time");
        userEleven.setOrderAmount(150);
        result = portal.createAccount(userEleven);
        System.out.println("Is Account Created : " + result);


        SwiggyUserAccount userTwelve = new SwiggyUserAccount();
        userTwelve.setName("Lakshmi");
        userTwelve.setEmail("lakshmi@gmail.com");
        userTwelve.setPassword("Lakshmi@123");
        userTwelve.setConfirmPassword("Lakshmi@123");
        userTwelve.setPhoneNumber(8700000012L);
        userTwelve.setAddress("Nagpur");
        userTwelve.setRestaurantName("Saravana Bhavan");
        userTwelve.setOrderAmount(300);
        result = portal.createAccount(userTwelve);
        System.out.println("Is Account Created : " + result);


        SwiggyUserAccount userThirteen = new SwiggyUserAccount();
        userThirteen.setName("Manoj");
        userThirteen.setEmail("manoj@gmail.com");
        userThirteen.setPassword("Manoj@123");
        userThirteen.setConfirmPassword("Manoj@123");
        userThirteen.setPhoneNumber(8700000013L);
        userThirteen.setAddress("Surat");
        userThirteen.setRestaurantName("Haldirams");
        userThirteen.setOrderAmount(350);
        result = portal.createAccount(userThirteen);
        System.out.println("Is Account Created : " + result);


        SwiggyUserAccount userFourteen = new SwiggyUserAccount();
        userFourteen.setName("Asha");
        userFourteen.setEmail("asha@gmail.com");
        userFourteen.setPassword("Asha@123");
        userFourteen.setConfirmPassword("Asha@123");
        userFourteen.setPhoneNumber(8700000014L);
        userFourteen.setAddress("Mysore");
        userFourteen.setRestaurantName("Empire");
        userFourteen.setOrderAmount(500);
        result = portal.createAccount(userFourteen);
        System.out.println("Is Account Created : " + result);


        SwiggyUserAccount userFifteen = new SwiggyUserAccount();
        userFifteen.setName("Deepak");
        userFifteen.setEmail("deepak@gmail.com");
        userFifteen.setPassword("Deepak@123");
        userFifteen.setConfirmPassword("Deepak@123");
        userFifteen.setPhoneNumber(8700000015L);
        userFifteen.setAddress("Goa");
        userFifteen.setRestaurantName("Seafood Hub");
        userFifteen.setOrderAmount(900);
        result = portal.createAccount(userFifteen);
        System.out.println("Is Account Created : " + result);


        SwiggyUserAccount userSixteen = new SwiggyUserAccount();
        userSixteen.setName("Nisha");
        userSixteen.setEmail("nisha@gmail.com");
        userSixteen.setPassword("Nisha@123");
        userSixteen.setConfirmPassword("Nisha@123");
        userSixteen.setPhoneNumber(8700000016L);
        userSixteen.setAddress("Patna");
        userSixteen.setRestaurantName("Thali House");
        userSixteen.setOrderAmount(400);
        result = portal.createAccount(userSixteen);
        System.out.println("Is Account Created : " + result);


        SwiggyUserAccount userSeventeen = new SwiggyUserAccount();
        userSeventeen.setName("Ramesh");
        userSeventeen.setEmail("ramesh@gmail.com");
        userSeventeen.setPassword("Ramesh@123");
        userSeventeen.setConfirmPassword("Ramesh@123");
        userSeventeen.setPhoneNumber(8700000017L);
        userSeventeen.setAddress("Noida");
        userSeventeen.setRestaurantName("Rolls King");
        userSeventeen.setOrderAmount(250);
        result = portal.createAccount(userSeventeen);
        System.out.println("Is Account Created : " + result);


        SwiggyUserAccount userEighteen = new SwiggyUserAccount();
        userEighteen.setName("Kavya");
        userEighteen.setEmail("kavya@gmail.com");
        userEighteen.setPassword("Kavya@123");
        userEighteen.setConfirmPassword("Kavya@123");
        userEighteen.setPhoneNumber(8700000018L);
        userEighteen.setAddress("Coimbatore");
        userEighteen.setRestaurantName("Juice Junction");
        userEighteen.setOrderAmount(180);
        result = portal.createAccount(userEighteen);
        System.out.println("Is Account Created : " + result);


        SwiggyUserAccount userNineteen = new SwiggyUserAccount();
        userNineteen.setName("Arvind");
        userNineteen.setEmail("arvind@gmail.com");
        userNineteen.setPassword("Arvind@123");
        userNineteen.setConfirmPassword("Arvind@123");
        userNineteen.setPhoneNumber(8700000019L);
        userNineteen.setAddress("Trichy");
        userNineteen.setRestaurantName("Biryani Zone");
        userNineteen.setOrderAmount(550);
        result = portal.createAccount(userNineteen);
        System.out.println("Is Account Created : " + result);

        portal.getUserInfo();
    }
}