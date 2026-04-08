class SpotifyExecutor {
    public static void main(String[] args){

        SpotifyPortal portal = new SpotifyPortal();

        SpotifyUserAccount userOne = new SpotifyUserAccount();
        userOne.setName("Aditya");
        userOne.setEmail("aditya@gmail.com");
        userOne.setPassword("Aditya@123");
        userOne.setConfirmPassword("Aditya@123");
        userOne.setPhoneNumber(8700000001L);
        userOne.setPlanType("Premium");
        userOne.setSubscriptionMonths(3);
        userOne.setAmount(399);
        boolean result = portal.createAccount(userOne);
        System.out.println("Is Account Created : " + result);


        SpotifyUserAccount userTwo = new SpotifyUserAccount();
        userTwo.setName("Bhavana");
        userTwo.setEmail("bhavana@gmail.com");
        userTwo.setPassword("Bhavana@123");
        userTwo.setConfirmPassword("Bhavana@123");
        userTwo.setPhoneNumber(8700000002L);
        userTwo.setPlanType("Individual");
        userTwo.setSubscriptionMonths(6);
        userTwo.setAmount(699);
        result = portal.createAccount(userTwo);
        System.out.println("Is Account Created : " + result);


        SpotifyUserAccount userThree = new SpotifyUserAccount();
        userThree.setName("Charan");
        userThree.setEmail("charan@gmail.com");
        userThree.setPassword("Charan@123");
        userThree.setConfirmPassword("Charan@123");
        userThree.setPhoneNumber(8700000003L);
        userThree.setPlanType("Family");
        userThree.setSubscriptionMonths(12);
        userThree.setAmount(1499);
        result = portal.createAccount(userThree);
        System.out.println("Is Account Created : " + result);


        SpotifyUserAccount userFour = new SpotifyUserAccount();
        userFour.setName("Divya");
        userFour.setEmail("divya@gmail.com");
        userFour.setPassword("Divya@123");
        userFour.setConfirmPassword("Divya@123");
        userFour.setPhoneNumber(8700000004L);
        userFour.setPlanType("Premium");
        userFour.setSubscriptionMonths(1);
        userFour.setAmount(199);
        result = portal.createAccount(userFour);
        System.out.println("Is Account Created : " + result);


        SpotifyUserAccount userFive = new SpotifyUserAccount();
        userFive.setName("Eshwar");
        userFive.setEmail("eshwar@gmail.com");
        userFive.setPassword("Eshwar@123");
        userFive.setConfirmPassword("Eshwar@123");
        userFive.setPhoneNumber(8700000005L);
        userFive.setPlanType("Student");
        userFive.setSubscriptionMonths(3);
        userFive.setAmount(299);
        result = portal.createAccount(userFive);
        System.out.println("Is Account Created : " + result);


        SpotifyUserAccount userSix = new SpotifyUserAccount();
        userSix.setName("Sneha");
        userSix.setEmail("sneha@gmail.com");
        userSix.setPassword("Sneha@123");
        userSix.setConfirmPassword("Sneha@123");
        userSix.setPhoneNumber(8700000006L);
        userSix.setPlanType("Family");
        userSix.setSubscriptionMonths(6);
        userSix.setAmount(999);
        result = portal.createAccount(userSix);
        System.out.println("Is Account Created : " + result);


        SpotifyUserAccount userSeven = new SpotifyUserAccount();
        userSeven.setName("Rahul");
        userSeven.setEmail("rahul@gmail.com");
        userSeven.setPassword("Rahul@123");
        userSeven.setConfirmPassword("Rahul@123");
        userSeven.setPhoneNumber(8700000007L);
        userSeven.setPlanType("Premium");
        userSeven.setSubscriptionMonths(2);
        userSeven.setAmount(299);
        result = portal.createAccount(userSeven);
        System.out.println("Is Account Created : " + result);


        SpotifyUserAccount userEight = new SpotifyUserAccount();
        userEight.setName("Anita");
        userEight.setEmail("anita@gmail.com");
        userEight.setPassword("Anita@123");
        userEight.setConfirmPassword("Anita@123");
        userEight.setPhoneNumber(8700000008L);
        userEight.setPlanType("Student");
        userEight.setSubscriptionMonths(4);
        userEight.setAmount(399);
        result = portal.createAccount(userEight);
        System.out.println("Is Account Created : " + result);


        SpotifyUserAccount userNine = new SpotifyUserAccount();
        userNine.setName("Arjun");
        userNine.setEmail("arjun@gmail.com");
        userNine.setPassword("Arjun@123");
        userNine.setConfirmPassword("Arjun@123");
        userNine.setPhoneNumber(8700000009L);
        userNine.setPlanType("Individual");
        userNine.setSubscriptionMonths(5);
        userNine.setAmount(599);
        result = portal.createAccount(userNine);
        System.out.println("Is Account Created : " + result);


        SpotifyUserAccount userTen = new SpotifyUserAccount();
        userTen.setName("Meena");
        userTen.setEmail("meena@gmail.com");
        userTen.setPassword("Meena@123");
        userTen.setConfirmPassword("Meena@123");
        userTen.setPhoneNumber(8700000010L);
        userTen.setPlanType("Premium");
        userTen.setSubscriptionMonths(1);
        userTen.setAmount(199);
        result = portal.createAccount(userTen);
        System.out.println("Is Account Created : " + result);


        SpotifyUserAccount userEleven = new SpotifyUserAccount();
        userEleven.setName("Suresh");
        userEleven.setEmail("suresh@gmail.com");
        userEleven.setPassword("Suresh@123");
        userEleven.setConfirmPassword("Suresh@123");
        userEleven.setPhoneNumber(8700000011L);
        userEleven.setPlanType("Family");
        userEleven.setSubscriptionMonths(12);
        userEleven.setAmount(1499);
        result = portal.createAccount(userEleven);
        System.out.println("Is Account Created : " + result);


        SpotifyUserAccount userTwelve = new SpotifyUserAccount();
        userTwelve.setName("Lakshmi");
        userTwelve.setEmail("lakshmi@gmail.com");
        userTwelve.setPassword("Lakshmi@123");
        userTwelve.setConfirmPassword("Lakshmi@123");
        userTwelve.setPhoneNumber(8700000012L);
        userTwelve.setPlanType("Student");
        userTwelve.setSubscriptionMonths(6);
        userTwelve.setAmount(599);
        result = portal.createAccount(userTwelve);
        System.out.println("Is Account Created : " + result);


        SpotifyUserAccount userThirteen = new SpotifyUserAccount();
        userThirteen.setName("Manoj");
        userThirteen.setEmail("manoj@gmail.com");
        userThirteen.setPassword("Manoj@123");
        userThirteen.setConfirmPassword("Manoj@123");
        userThirteen.setPhoneNumber(8700000013L);
        userThirteen.setPlanType("Premium");
        userThirteen.setSubscriptionMonths(3);
        userThirteen.setAmount(399);
        result = portal.createAccount(userThirteen);
        System.out.println("Is Account Created : " + result);


        SpotifyUserAccount userFourteen = new SpotifyUserAccount();
        userFourteen.setName("Asha");
        userFourteen.setEmail("asha@gmail.com");
        userFourteen.setPassword("Asha@123");
        userFourteen.setConfirmPassword("Asha@123");
        userFourteen.setPhoneNumber(8700000014L);
        userFourteen.setPlanType("Individual");
        userFourteen.setSubscriptionMonths(4);
        userFourteen.setAmount(499);
        result = portal.createAccount(userFourteen);
        System.out.println("Is Account Created : " + result);


        SpotifyUserAccount userFifteen = new SpotifyUserAccount();
        userFifteen.setName("Deepak");
        userFifteen.setEmail("deepak@gmail.com");
        userFifteen.setPassword("Deepak@123");
        userFifteen.setConfirmPassword("Deepak@123");
        userFifteen.setPhoneNumber(8700000015L);
        userFifteen.setPlanType("Family");
        userFifteen.setSubscriptionMonths(8);
        userFifteen.setAmount(1199);
        result = portal.createAccount(userFifteen);
        System.out.println("Is Account Created : " + result);


        SpotifyUserAccount userSixteen = new SpotifyUserAccount();
        userSixteen.setName("Nisha");
        userSixteen.setEmail("nisha@gmail.com");
        userSixteen.setPassword("Nisha@123");
        userSixteen.setConfirmPassword("Nisha@123");
        userSixteen.setPhoneNumber(8700000016L);
        userSixteen.setPlanType("Premium");
        userSixteen.setSubscriptionMonths(2);
        userSixteen.setAmount(299);
        result = portal.createAccount(userSixteen);
        System.out.println("Is Account Created : " + result);


        SpotifyUserAccount userSeventeen = new SpotifyUserAccount();
        userSeventeen.setName("Ramesh");
        userSeventeen.setEmail("ramesh@gmail.com");
        userSeventeen.setPassword("Ramesh@123");
        userSeventeen.setConfirmPassword("Ramesh@123");
        userSeventeen.setPhoneNumber(8700000017L);
        userSeventeen.setPlanType("Student");
        userSeventeen.setSubscriptionMonths(5);
        userSeventeen.setAmount(499);
        result = portal.createAccount(userSeventeen);
        System.out.println("Is Account Created : " + result);


        SpotifyUserAccount userEighteen = new SpotifyUserAccount();
        userEighteen.setName("Kavya");
        userEighteen.setEmail("kavya@gmail.com");
        userEighteen.setPassword("Kavya@123");
        userEighteen.setConfirmPassword("Kavya@123");
        userEighteen.setPhoneNumber(8700000018L);
        userEighteen.setPlanType("Family");
        userEighteen.setSubscriptionMonths(10);
        userEighteen.setAmount(1399);
        result = portal.createAccount(userEighteen);
        System.out.println("Is Account Created : " + result);


        SpotifyUserAccount userNineteen = new SpotifyUserAccount();
        userNineteen.setName("Arvind");
        userNineteen.setEmail("arvind@gmail.com");
        userNineteen.setPassword("Arvind@123");
        userNineteen.setConfirmPassword("Arvind@123");
        userNineteen.setPhoneNumber(8700000019L);
        userNineteen.setPlanType("Premium");
        userNineteen.setSubscriptionMonths(3);
        userNineteen.setAmount(399);
        result = portal.createAccount(userNineteen);
        System.out.println("Is Account Created : " + result);

        portal.getUserInfo();
    }
}