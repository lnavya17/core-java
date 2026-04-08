class ZomatoExecutor {
    public static void main(String[] args){

        ZomatoPortal portal = new ZomatoPortal();

        ZomatoUserAccount userOne = new ZomatoUserAccount();
        userOne.setName("Aditya");
        userOne.setEmail("aditya@gmail.com");
        userOne.setPassword("Aditya@123");
        userOne.setConfirmPassword("Aditya@123");
        userOne.setPhoneNumber(8700000001L);
        userOne.setAddress("Bangalore");
        userOne.setFoodItem("Pizza");
        userOne.setPrice(350);
        boolean result = portal.createAccount(userOne);
        System.out.println("Is Account Created : " + result);


        ZomatoUserAccount userTwo = new ZomatoUserAccount();
        userTwo.setName("Bhavana");
        userTwo.setEmail("bhavana@gmail.com");
        userTwo.setPassword("Bhavana@123");
        userTwo.setConfirmPassword("Bhavana@123");
        userTwo.setPhoneNumber(8700000002L);
        userTwo.setAddress("Hyderabad");
        userTwo.setFoodItem("Burger");
        userTwo.setPrice(200);
        result = portal.createAccount(userTwo);
        System.out.println("Is Account Created : " + result);


        ZomatoUserAccount userThree = new ZomatoUserAccount();
        userThree.setName("Charan");
        userThree.setEmail("charan@gmail.com");
        userThree.setPassword("Charan@123");
        userThree.setConfirmPassword("Charan@123");
        userThree.setPhoneNumber(8700000003L);
        userThree.setAddress("Chennai");
        userThree.setFoodItem("Biryani");
        userThree.setPrice(250);
        result = portal.createAccount(userThree);
        System.out.println("Is Account Created : " + result);


        ZomatoUserAccount userFour = new ZomatoUserAccount();
        userFour.setName("Divya");
        userFour.setEmail("divya@gmail.com");
        userFour.setPassword("Divya@123");
        userFour.setConfirmPassword("Divya@123");
        userFour.setPhoneNumber(8700000004L);
        userFour.setAddress("Delhi");
        userFour.setFoodItem("Pasta");
        userFour.setPrice(300);
        result = portal.createAccount(userFour);
        System.out.println("Is Account Created : " + result);


        ZomatoUserAccount userFive = new ZomatoUserAccount();
        userFive.setName("Eshwar");
        userFive.setEmail("eshwar@gmail.com");
        userFive.setPassword("Eshwar@123");
        userFive.setConfirmPassword("Eshwar@123");
        userFive.setPhoneNumber(8700000005L);
        userFive.setAddress("Mumbai");
        userFive.setFoodItem("Sandwich");
        userFive.setPrice(150);
        result = portal.createAccount(userFive);
        System.out.println("Is Account Created : " + result);


        ZomatoUserAccount userSix = new ZomatoUserAccount();
        userSix.setName("Sneha");
        userSix.setEmail("sneha@gmail.com");
        userSix.setPassword("Sneha@123");
        userSix.setConfirmPassword("Sneha@123");
        userSix.setPhoneNumber(8700000006L);
        userSix.setAddress("Pune");
        userSix.setFoodItem("Dosa");
        userSix.setPrice(120);
        result = portal.createAccount(userSix);
        System.out.println("Is Account Created : " + result);


        ZomatoUserAccount userSeven = new ZomatoUserAccount();
        userSeven.setName("Rahul");
        userSeven.setEmail("rahul@gmail.com");
        userSeven.setPassword("Rahul@123");
        userSeven.setConfirmPassword("Rahul@123");
        userSeven.setPhoneNumber(8700000007L);
        userSeven.setAddress("Kolkata");
        userSeven.setFoodItem("Noodles");
        userSeven.setPrice(180);
        result = portal.createAccount(userSeven);
        System.out.println("Is Account Created : " + result);


        ZomatoUserAccount userEight = new ZomatoUserAccount();
        userEight.setName("Anita");
        userEight.setEmail("anita@gmail.com");
        userEight.setPassword("Anita@123");
        userEight.setConfirmPassword("Anita@123");
        userEight.setPhoneNumber(8700000008L);
        userEight.setAddress("Jaipur");
        userEight.setFoodItem("Fried Rice");
        userEight.setPrice(170);
        result = portal.createAccount(userEight);
        System.out.println("Is Account Created : " + result);


        ZomatoUserAccount userNine = new ZomatoUserAccount();
        userNine.setName("Arjun");
        userNine.setEmail("arjun@gmail.com");
        userNine.setPassword("Arjun@123");
        userNine.setConfirmPassword("Arjun@123");
        userNine.setPhoneNumber(8700000009L);
        userNine.setAddress("Lucknow");
        userNine.setFoodItem("Paneer Curry");
        userNine.setPrice(220);
        result = portal.createAccount(userNine);
        System.out.println("Is Account Created : " + result);


        ZomatoUserAccount userTen = new ZomatoUserAccount();
        userTen.setName("Meena");
        userTen.setEmail("meena@gmail.com");
        userTen.setPassword("Meena@123");
        userTen.setConfirmPassword("Meena@123");
        userTen.setPhoneNumber(8700000010L);
        userTen.setAddress("Bhopal");
        userTen.setFoodItem("Ice Cream");
        userTen.setPrice(100);
        result = portal.createAccount(userTen);
        System.out.println("Is Account Created : " + result);


        ZomatoUserAccount userEleven = new ZomatoUserAccount();
        userEleven.setName("Suresh");
        userEleven.setEmail("suresh@gmail.com");
        userEleven.setPassword("Suresh@123");
        userEleven.setConfirmPassword("Suresh@123");
        userEleven.setPhoneNumber(8700000011L);
        userEleven.setAddress("Indore");
        userEleven.setFoodItem("Milkshake");
        userEleven.setPrice(120);
        result = portal.createAccount(userEleven);
        System.out.println("Is Account Created : " + result);


        ZomatoUserAccount userTwelve = new ZomatoUserAccount();
        userTwelve.setName("Lakshmi");
        userTwelve.setEmail("lakshmi@gmail.com");
        userTwelve.setPassword("Lakshmi@123");
        userTwelve.setConfirmPassword("Lakshmi@123");
        userTwelve.setPhoneNumber(8700000012L);
        userTwelve.setAddress("Nagpur");
        userTwelve.setFoodItem("Coffee");
        userTwelve.setPrice(80);
        result = portal.createAccount(userTwelve);
        System.out.println("Is Account Created : " + result);


        ZomatoUserAccount userThirteen = new ZomatoUserAccount();
        userThirteen.setName("Manoj");
        userThirteen.setEmail("manoj@gmail.com");
        userThirteen.setPassword("Manoj@123");
        userThirteen.setConfirmPassword("Manoj@123");
        userThirteen.setPhoneNumber(8700000013L);
        userThirteen.setAddress("Surat");
        userThirteen.setFoodItem("Tea");
        userThirteen.setPrice(50);
        result = portal.createAccount(userThirteen);
        System.out.println("Is Account Created : " + result);


        ZomatoUserAccount userFourteen = new ZomatoUserAccount();
        userFourteen.setName("Asha");
        userFourteen.setEmail("asha@gmail.com");
        userFourteen.setPassword("Asha@123");
        userFourteen.setConfirmPassword("Asha@123");
        userFourteen.setPhoneNumber(8700000014L);
        userFourteen.setAddress("Mysore");
        userFourteen.setFoodItem("Cake");
        userFourteen.setPrice(400);
        result = portal.createAccount(userFourteen);
        System.out.println("Is Account Created : " + result);


        ZomatoUserAccount userFifteen = new ZomatoUserAccount();
        userFifteen.setName("Deepak");
        userFifteen.setEmail("deepak@gmail.com");
        userFifteen.setPassword("Deepak@123");
        userFifteen.setConfirmPassword("Deepak@123");
        userFifteen.setPhoneNumber(8700000015L);
        userFifteen.setAddress("Goa");
        userFifteen.setFoodItem("Seafood");
        userFifteen.setPrice(600);
        result = portal.createAccount(userFifteen);
        System.out.println("Is Account Created : " + result);


        ZomatoUserAccount userSixteen = new ZomatoUserAccount();
        userSixteen.setName("Nisha");
        userSixteen.setEmail("nisha@gmail.com");
        userSixteen.setPassword("Nisha@123");
        userSixteen.setConfirmPassword("Nisha@123");
        userSixteen.setPhoneNumber(8700000016L);
        userSixteen.setAddress("Patna");
        userSixteen.setFoodItem("Thali");
        userSixteen.setPrice(250);
        result = portal.createAccount(userSixteen);
        System.out.println("Is Account Created : " + result);


        ZomatoUserAccount userSeventeen = new ZomatoUserAccount();
        userSeventeen.setName("Ramesh");
        userSeventeen.setEmail("ramesh@gmail.com");
        userSeventeen.setPassword("Ramesh@123");
        userSeventeen.setConfirmPassword("Ramesh@123");
        userSeventeen.setPhoneNumber(8700000017L);
        userSeventeen.setAddress("Noida");
        userSeventeen.setFoodItem("Rolls");
        userSeventeen.setPrice(150);
        result = portal.createAccount(userSeventeen);
        System.out.println("Is Account Created : " + result);


        ZomatoUserAccount userEighteen = new ZomatoUserAccount();
        userEighteen.setName("Kavya");
        userEighteen.setEmail("kavya@gmail.com");
        userEighteen.setPassword("Kavya@123");
        userEighteen.setConfirmPassword("Kavya@123");
        userEighteen.setPhoneNumber(8700000018L);
        userEighteen.setAddress("Coimbatore");
        userEighteen.setFoodItem("Juice");
        userEighteen.setPrice(90);
        result = portal.createAccount(userEighteen);
        System.out.println("Is Account Created : " + result);


        ZomatoUserAccount userNineteen = new ZomatoUserAccount();
        userNineteen.setName("Arvind");
        userNineteen.setEmail("arvind@gmail.com");
        userNineteen.setPassword("Arvind@123");
        userNineteen.setConfirmPassword("Arvind@123");
        userNineteen.setPhoneNumber(8700000019L);
        userNineteen.setAddress("Trichy");
        userNineteen.setFoodItem("Biryani");
        userNineteen.setPrice(300);
        result = portal.createAccount(userNineteen);
        System.out.println("Is Account Created : " + result);

        portal.getUserInfo();
    }
}