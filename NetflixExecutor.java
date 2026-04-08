class NetflixExecutor {
    public static void main(String[] args) {

        NetflixPortal portal = new NetflixPortal();

        NetflixUserAccount userOne = new NetflixUserAccount();
        userOne.setName("Aditya");
        userOne.setEmail("aditya@gmail.com");
        userOne.setPassword("Aditya@123");
        userOne.setConfirmPassword("Aditya@123");
        userOne.setPhoneNumber(8700000001L);
        userOne.setPlanType("Basic");
        userOne.setSubscriptionMonths(1);
        userOne.setAmount(199);
        boolean result = portal.createAccount(userOne);
        System.out.println("Is Account Created : " + result);


        NetflixUserAccount userTwo = new NetflixUserAccount();
        userTwo.setName("Bhavana");
        userTwo.setEmail("bhavana@gmail.com");
        userTwo.setPassword("Bhavana@123");
        userTwo.setConfirmPassword("Bhavana@123");
        userTwo.setPhoneNumber(8700000002L);
        userTwo.setPlanType("Standard");
        userTwo.setSubscriptionMonths(3);
        userTwo.setAmount(499);
        result = portal.createAccount(userTwo);
        System.out.println("Is Account Created : " + result);


        NetflixUserAccount userThree = new NetflixUserAccount();
        userThree.setName("Charan");
        userThree.setEmail("charan@gmail.com");
        userThree.setPassword("Charan@123");
        userThree.setConfirmPassword("Charan@123");
        userThree.setPhoneNumber(8700000003L);
        userThree.setPlanType("Premium");
        userThree.setSubscriptionMonths(6);
        userThree.setAmount(999);
        result = portal.createAccount(userThree);
        System.out.println("Is Account Created : " + result);


        NetflixUserAccount userFour = new NetflixUserAccount();
        userFour.setName("Divya");
        userFour.setEmail("divya@gmail.com");
        userFour.setPassword("Divya@123");
        userFour.setConfirmPassword("Divya@123");
        userFour.setPhoneNumber(8700000004L);
        userFour.setPlanType("Basic");
        userFour.setSubscriptionMonths(2);
        userFour.setAmount(299);
        result = portal.createAccount(userFour);
        System.out.println("Is Account Created : " + result);


        NetflixUserAccount userFive = new NetflixUserAccount();
        userFive.setName("Eshwar");
        userFive.setEmail("eshwar@gmail.com");
        userFive.setPassword("Eshwar@123");
        userFive.setConfirmPassword("Eshwar@123");
        userFive.setPhoneNumber(8700000005L);
        userFive.setPlanType("Standard");
        userFive.setSubscriptionMonths(4);
        userFive.setAmount(699);
        result = portal.createAccount(userFive);
        System.out.println("Is Account Created : " + result);


        NetflixUserAccount userSix = new NetflixUserAccount();
        userSix.setName("Sneha");
        userSix.setEmail("sneha@gmail.com");
        userSix.setPassword("Sneha@123");
        userSix.setConfirmPassword("Sneha@123");
        userSix.setPhoneNumber(8700000006L);
        userSix.setPlanType("Premium");
        userSix.setSubscriptionMonths(12);
        userSix.setAmount(1499);
        result = portal.createAccount(userSix);
        System.out.println("Is Account Created : " + result);


        NetflixUserAccount userSeven = new NetflixUserAccount();
        userSeven.setName("Rahul");
        userSeven.setEmail("rahul@gmail.com");
        userSeven.setPassword("Rahul@123");
        userSeven.setConfirmPassword("Rahul@123");
        userSeven.setPhoneNumber(8700000007L);
        userSeven.setPlanType("Basic");
        userSeven.setSubscriptionMonths(1);
        userSeven.setAmount(199);
        result = portal.createAccount(userSeven);
        System.out.println("Is Account Created : " + result);


        NetflixUserAccount userEight = new NetflixUserAccount();
        userEight.setName("Anita");
        userEight.setEmail("anita@gmail.com");
        userEight.setPassword("Anita@123");
        userEight.setConfirmPassword("Anita@123");
        userEight.setPhoneNumber(8700000008L);
        userEight.setPlanType("Standard");
        userEight.setSubscriptionMonths(5);
        userEight.setAmount(899);
        result = portal.createAccount(userEight);
        System.out.println("Is Account Created : " + result);


        NetflixUserAccount userNine = new NetflixUserAccount();
        userNine.setName("Arjun");
        userNine.setEmail("arjun@gmail.com");
        userNine.setPassword("Arjun@123");
        userNine.setConfirmPassword("Arjun@123");
        userNine.setPhoneNumber(8700000009L);
        userNine.setPlanType("Premium");
        userNine.setSubscriptionMonths(3);
        userNine.setAmount(799);
        result = portal.createAccount(userNine);
        System.out.println("Is Account Created : " + result);


        NetflixUserAccount userTen = new NetflixUserAccount();
        userTen.setName("Meena");
        userTen.setEmail("meena@gmail.com");
        userTen.setPassword("Meena@123");
        userTen.setConfirmPassword("Meena@123");
        userTen.setPhoneNumber(8700000010L);
        userTen.setPlanType("Basic");
        userTen.setSubscriptionMonths(2);
        userTen.setAmount(299);
        result = portal.createAccount(userTen);
        System.out.println("Is Account Created : " + result);


        NetflixUserAccount userEleven = new NetflixUserAccount();
        userEleven.setName("Suresh");
        userEleven.setEmail("suresh@gmail.com");
        userEleven.setPassword("Suresh@123");
        userEleven.setConfirmPassword("Suresh@123");
        userEleven.setPhoneNumber(8700000011L);
        userEleven.setPlanType("Standard");
        userEleven.setSubscriptionMonths(6);
        userEleven.setAmount(999);
        result = portal.createAccount(userEleven);
        System.out.println("Is Account Created : " + result);


        NetflixUserAccount userTwelve = new NetflixUserAccount();
        userTwelve.setName("Lakshmi");
        userTwelve.setEmail("lakshmi@gmail.com");
        userTwelve.setPassword("Lakshmi@123");
        userTwelve.setConfirmPassword("Lakshmi@123");
        userTwelve.setPhoneNumber(8700000012L);
        userTwelve.setPlanType("Premium");
        userTwelve.setSubscriptionMonths(12);
        userTwelve.setAmount(1999);
        result = portal.createAccount(userTwelve);
        System.out.println("Is Account Created : " + result);


        NetflixUserAccount userThirteen = new NetflixUserAccount();
        userThirteen.setName("Manoj");
        userThirteen.setEmail("manoj@gmail.com");
        userThirteen.setPassword("Manoj@123");
        userThirteen.setConfirmPassword("Manoj@123");
        userThirteen.setPhoneNumber(8700000013L);
        userThirteen.setPlanType("Basic");
        userThirteen.setSubscriptionMonths(1);
        userThirteen.setAmount(199);
        result = portal.createAccount(userThirteen);
        System.out.println("Is Account Created : " + result);


        NetflixUserAccount userFourteen = new NetflixUserAccount();
        userFourteen.setName("Asha");
        userFourteen.setEmail("asha@gmail.com");
        userFourteen.setPassword("Asha@123");
        userFourteen.setConfirmPassword("Asha@123");
        userFourteen.setPhoneNumber(8700000014L);
        userFourteen.setPlanType("Standard");
        userFourteen.setSubscriptionMonths(4);
        userFourteen.setAmount(699);
        result = portal.createAccount(userFourteen);
        System.out.println("Is Account Created : " + result);


        NetflixUserAccount userFifteen = new NetflixUserAccount();
        userFifteen.setName("Deepak");
        userFifteen.setEmail("deepak@gmail.com");
        userFifteen.setPassword("Deepak@123");
        userFifteen.setConfirmPassword("Deepak@123");
        userFifteen.setPhoneNumber(8700000015L);
        userFifteen.setPlanType("Premium");
        userFifteen.setSubscriptionMonths(8);
        userFifteen.setAmount(1299);
        result = portal.createAccount(userFifteen);
        System.out.println("Is Account Created : " + result);


        NetflixUserAccount userSixteen = new NetflixUserAccount();
        userSixteen.setName("Nisha");
        userSixteen.setEmail("nisha@gmail.com");
        userSixteen.setPassword("Nisha@123");
        userSixteen.setConfirmPassword("Nisha@123");
        userSixteen.setPhoneNumber(8700000016L);
        userSixteen.setPlanType("Basic");
        userSixteen.setSubscriptionMonths(2);
        userSixteen.setAmount(299);
        result = portal.createAccount(userSixteen);
        System.out.println("Is Account Created : " + result);


        NetflixUserAccount userSeventeen = new NetflixUserAccount();
        userSeventeen.setName("Ramesh");
        userSeventeen.setEmail("ramesh@gmail.com");
        userSeventeen.setPassword("Ramesh@123");
        userSeventeen.setConfirmPassword("Ramesh@123");
        userSeventeen.setPhoneNumber(8700000017L);
        userSeventeen.setPlanType("Standard");
        userSeventeen.setSubscriptionMonths(5);
        userSeventeen.setAmount(899);
        result = portal.createAccount(userSeventeen);
        System.out.println("Is Account Created : " + result);


        NetflixUserAccount userEighteen = new NetflixUserAccount();
        userEighteen.setName("Kavya");
        userEighteen.setEmail("kavya@gmail.com");
        userEighteen.setPassword("Kavya@123");
        userEighteen.setConfirmPassword("Kavya@123");
        userEighteen.setPhoneNumber(8700000018L);
        userEighteen.setPlanType("Premium");
        userEighteen.setSubscriptionMonths(10);
        userEighteen.setAmount(1599);
        result = portal.createAccount(userEighteen);
        System.out.println("Is Account Created : " + result);


        NetflixUserAccount userNineteen = new NetflixUserAccount();
        userNineteen.setName("Arvind");
        userNineteen.setEmail("arvind@gmail.com");
        userNineteen.setPassword("Arvind@123");
        userNineteen.setConfirmPassword("Arvind@123");
        userNineteen.setPhoneNumber(8700000019L);
        userNineteen.setPlanType("Standard");
        userNineteen.setSubscriptionMonths(3);
        userNineteen.setAmount(499);
        result = portal.createAccount(userNineteen);
        System.out.println("Is Account Created : " + result);

        portal.getUserInfo();
    }
}