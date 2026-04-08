class FlipkartExecutor {
    public static void main(String[] args){

        FlipkartPortal portal = new FlipkartPortal();

        FlipkartUserAccount userOne = new FlipkartUserAccount();
        userOne.setName("Aditya");
        userOne.setEmail("aditya@gmail.com");
        userOne.setPassword("Aditya@123");
        userOne.setConfirmPassword("Aditya@123");
        userOne.setPhoneNumber(8700000001L);
        userOne.setAddress("Bangalore");
        userOne.setProductName("Laptop");
        userOne.setPrice(80000);
        boolean result = portal.createAccount(userOne);
        System.out.println("Is Account Created : " + result);


        FlipkartUserAccount userTwo = new FlipkartUserAccount();
        userTwo.setName("Bhavana");
        userTwo.setEmail("bhavana@gmail.com");
        userTwo.setPassword("Bhavana@123");
        userTwo.setConfirmPassword("Bhavana@123");
        userTwo.setPhoneNumber(8700000002L);
        userTwo.setAddress("Hyderabad");
        userTwo.setProductName("Mobile");
        userTwo.setPrice(30000);
        result = portal.createAccount(userTwo);
        System.out.println("Is Account Created : " + result);


        FlipkartUserAccount userThree = new FlipkartUserAccount();
        userThree.setName("Charan");
        userThree.setEmail("charan@gmail.com");
        userThree.setPassword("Charan@123");
        userThree.setConfirmPassword("Charan@123");
        userThree.setPhoneNumber(8700000003L);
        userThree.setAddress("Chennai");
        userThree.setProductName("Tablet");
        userThree.setPrice(20000);
        result = portal.createAccount(userThree);
        System.out.println("Is Account Created : " + result);


        FlipkartUserAccount userFour = new FlipkartUserAccount();
        userFour.setName("Divya");
        userFour.setEmail("divya@gmail.com");
        userFour.setPassword("Divya@123");
        userFour.setConfirmPassword("Divya@123");
        userFour.setPhoneNumber(8700000004L);
        userFour.setAddress("Delhi");
        userFour.setProductName("Headphones");
        userFour.setPrice(3000);
        result = portal.createAccount(userFour);
        System.out.println("Is Account Created : " + result);


        FlipkartUserAccount userFive = new FlipkartUserAccount();
        userFive.setName("Eshwar");
        userFive.setEmail("eshwar@gmail.com");
        userFive.setPassword("Eshwar@123");
        userFive.setConfirmPassword("Eshwar@123");
        userFive.setPhoneNumber(8700000005L);
        userFive.setAddress("Mumbai");
        userFive.setProductName("Camera");
        userFive.setPrice(45000);
        result = portal.createAccount(userFive);
        System.out.println("Is Account Created : " + result);


        FlipkartUserAccount userSix = new FlipkartUserAccount();
        userSix.setName("Sneha");
        userSix.setEmail("sneha@gmail.com");
        userSix.setPassword("Sneha@123");
        userSix.setConfirmPassword("Sneha@123");
        userSix.setPhoneNumber(8700000006L);
        userSix.setAddress("Pune");
        userSix.setProductName("Watch");
        userSix.setPrice(7000);
        result = portal.createAccount(userSix);
        System.out.println("Is Account Created : " + result);


        FlipkartUserAccount userSeven = new FlipkartUserAccount();
        userSeven.setName("Rahul");
        userSeven.setEmail("rahul@gmail.com");
        userSeven.setPassword("Rahul@123");
        userSeven.setConfirmPassword("Rahul@123");
        userSeven.setPhoneNumber(8700000007L);
        userSeven.setAddress("Kolkata");
        userSeven.setProductName("Speaker");
        userSeven.setPrice(5000);
        result = portal.createAccount(userSeven);
        System.out.println("Is Account Created : " + result);


        FlipkartUserAccount userEight = new FlipkartUserAccount();
        userEight.setName("Anita");
        userEight.setEmail("anita@gmail.com");
        userEight.setPassword("Anita@123");
        userEight.setConfirmPassword("Anita@123");
        userEight.setPhoneNumber(8700000008L);
        userEight.setAddress("Jaipur");
        userEight.setProductName("Printer");
        userEight.setPrice(15000);
        result = portal.createAccount(userEight);
        System.out.println("Is Account Created : " + result);


        FlipkartUserAccount userNine = new FlipkartUserAccount();
        userNine.setName("Arjun");
        userNine.setEmail("arjun@gmail.com");
        userNine.setPassword("Arjun@123");
        userNine.setConfirmPassword("Arjun@123");
        userNine.setPhoneNumber(8700000009L);
        userNine.setAddress("Lucknow");
        userNine.setProductName("Monitor");
        userNine.setPrice(12000);
        result = portal.createAccount(userNine);
        System.out.println("Is Account Created : " + result);


        FlipkartUserAccount userTen = new FlipkartUserAccount();
        userTen.setName("Meena");
        userTen.setEmail("meena@gmail.com");
        userTen.setPassword("Meena@123");
        userTen.setConfirmPassword("Meena@123");
        userTen.setPhoneNumber(8700000010L);
        userTen.setAddress("Bhopal");
        userTen.setProductName("Keyboard");
        userTen.setPrice(2000);
        result = portal.createAccount(userTen);
        System.out.println("Is Account Created : " + result);


        FlipkartUserAccount userEleven = new FlipkartUserAccount();
        userEleven.setName("Suresh");
        userEleven.setEmail("suresh@gmail.com");
        userEleven.setPassword("Suresh@123");
        userEleven.setConfirmPassword("Suresh@123");
        userEleven.setPhoneNumber(8700000011L);
        userEleven.setAddress("Indore");
        userEleven.setProductName("Mouse");
        userEleven.setPrice(800);
        result = portal.createAccount(userEleven);
        System.out.println("Is Account Created : " + result);


        FlipkartUserAccount userTwelve = new FlipkartUserAccount();
        userTwelve.setName("Lakshmi");
        userTwelve.setEmail("lakshmi@gmail.com");
        userTwelve.setPassword("Lakshmi@123");
        userTwelve.setConfirmPassword("Lakshmi@123");
        userTwelve.setPhoneNumber(8700000012L);
        userTwelve.setAddress("Nagpur");
        userTwelve.setProductName("Charger");
        userTwelve.setPrice(1200);
        result = portal.createAccount(userTwelve);
        System.out.println("Is Account Created : " + result);


        FlipkartUserAccount userThirteen = new FlipkartUserAccount();
        userThirteen.setName("Manoj");
        userThirteen.setEmail("manoj@gmail.com");
        userThirteen.setPassword("Manoj@123");
        userThirteen.setConfirmPassword("Manoj@123");
        userThirteen.setPhoneNumber(8700000013L);
        userThirteen.setAddress("Surat");
        userThirteen.setProductName("Router");
        userThirteen.setPrice(3500);
        result = portal.createAccount(userThirteen);
        System.out.println("Is Account Created : " + result);


        FlipkartUserAccount userFourteen = new FlipkartUserAccount();
        userFourteen.setName("Asha");
        userFourteen.setEmail("asha@gmail.com");
        userFourteen.setPassword("Asha@123");
        userFourteen.setConfirmPassword("Asha@123");
        userFourteen.setPhoneNumber(8700000014L);
        userFourteen.setAddress("Mysore");
        userFourteen.setProductName("Power Bank");
        userFourteen.setPrice(1800);
        result = portal.createAccount(userFourteen);
        System.out.println("Is Account Created : " + result);


        FlipkartUserAccount userFifteen = new FlipkartUserAccount();
        userFifteen.setName("Deepak");
        userFifteen.setEmail("deepak@gmail.com");
        userFifteen.setPassword("Deepak@123");
        userFifteen.setConfirmPassword("Deepak@123");
        userFifteen.setPhoneNumber(8700000015L);
        userFifteen.setAddress("Goa");
        userFifteen.setProductName("Drone");
        userFifteen.setPrice(60000);
        result = portal.createAccount(userFifteen);
        System.out.println("Is Account Created : " + result);


        FlipkartUserAccount userSixteen = new FlipkartUserAccount();
        userSixteen.setName("Nisha");
        userSixteen.setEmail("nisha@gmail.com");
        userSixteen.setPassword("Nisha@123");
        userSixteen.setConfirmPassword("Nisha@123");
        userSixteen.setPhoneNumber(8700000016L);
        userSixteen.setAddress("Patna");
        userSixteen.setProductName("TV");
        userSixteen.setPrice(55000);
        result = portal.createAccount(userSixteen);
        System.out.println("Is Account Created : " + result);


        FlipkartUserAccount userSeventeen = new FlipkartUserAccount();
        userSeventeen.setName("Ramesh");
        userSeventeen.setEmail("ramesh@gmail.com");
        userSeventeen.setPassword("Ramesh@123");
        userSeventeen.setConfirmPassword("Ramesh@123");
        userSeventeen.setPhoneNumber(8700000017L);
        userSeventeen.setAddress("Noida");
        userSeventeen.setProductName("AC");
        userSeventeen.setPrice(40000);
        result = portal.createAccount(userSeventeen);
        System.out.println("Is Account Created : " + result);


        FlipkartUserAccount userEighteen = new FlipkartUserAccount();
        userEighteen.setName("Kavya");
        userEighteen.setEmail("kavya@gmail.com");
        userEighteen.setPassword("Kavya@123");
        userEighteen.setConfirmPassword("Kavya@123");
        userEighteen.setPhoneNumber(8700000018L);
        userEighteen.setAddress("Coimbatore");
        userEighteen.setProductName("Fridge");
        userEighteen.setPrice(35000);
        result = portal.createAccount(userEighteen);
        System.out.println("Is Account Created : " + result);


        FlipkartUserAccount userNineteen = new FlipkartUserAccount();
        userNineteen.setName("Arvind");
        userNineteen.setEmail("arvind@gmail.com");
        userNineteen.setPassword("Arvind@123");
        userNineteen.setConfirmPassword("Arvind@123");
        userNineteen.setPhoneNumber(8700000019L);
        userNineteen.setAddress("Trichy");
        userNineteen.setProductName("Washing Machine");
        userNineteen.setPrice(28000);
        result = portal.createAccount(userNineteen);
        System.out.println("Is Account Created : " + result);

        portal.getUserInfo();
    }
}