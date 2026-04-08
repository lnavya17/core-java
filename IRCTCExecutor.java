class IRCTCExecutor {
    public static void main(String[] args){

        IRCTCPortal portal = new IRCTCPortal();

        IRCTCUserAccount userOne = new IRCTCUserAccount();
        userOne.setName("Aditya");
        userOne.setEmail("aditya@gmail.com");
        userOne.setPassword("Aditya@123");
        userOne.setConfirmPassword("Aditya@123");
        userOne.setPhoneNumber(8700000001L);
        userOne.setTrainName("Rajdhani Express");
        userOne.setNumberOfTickets(2);
        userOne.setTotalFare(3500);
        boolean result = portal.createAccount(userOne);
        System.out.println("Is Account Created : " + result);


        IRCTCUserAccount userTwo = new IRCTCUserAccount();
        userTwo.setName("Bhavana");
        userTwo.setEmail("bhavana@gmail.com");
        userTwo.setPassword("Bhavana@123");
        userTwo.setConfirmPassword("Bhavana@123");
        userTwo.setPhoneNumber(8700000002L);
        userTwo.setTrainName("Shatabdi Express");
        userTwo.setNumberOfTickets(1);
        userTwo.setTotalFare(1200);
        result = portal.createAccount(userTwo);
        System.out.println("Is Account Created : " + result);


        IRCTCUserAccount userThree = new IRCTCUserAccount();
        userThree.setName("Charan");
        userThree.setEmail("charan@gmail.com");
        userThree.setPassword("Charan@123");
        userThree.setConfirmPassword("Charan@123");
        userThree.setPhoneNumber(8700000003L);
        userThree.setTrainName("Duronto Express");
        userThree.setNumberOfTickets(3);
        userThree.setTotalFare(4500);
        result = portal.createAccount(userThree);
        System.out.println("Is Account Created : " + result);


        IRCTCUserAccount userFour = new IRCTCUserAccount();
        userFour.setName("Divya");
        userFour.setEmail("divya@gmail.com");
        userFour.setPassword("Divya@123");
        userFour.setConfirmPassword("Divya@123");
        userFour.setPhoneNumber(8700000004L);
        userFour.setTrainName("Garib Rath");
        userFour.setNumberOfTickets(2);
        userFour.setTotalFare(2000);
        result = portal.createAccount(userFour);
        System.out.println("Is Account Created : " + result);


        IRCTCUserAccount userFive = new IRCTCUserAccount();
        userFive.setName("Eshwar");
        userFive.setEmail("eshwar@gmail.com");
        userFive.setPassword("Eshwar@123");
        userFive.setConfirmPassword("Eshwar@123");
        userFive.setPhoneNumber(8700000005L);
        userFive.setTrainName("Intercity Express");
        userFive.setNumberOfTickets(1);
        userFive.setTotalFare(800);
        result = portal.createAccount(userFive);
        System.out.println("Is Account Created : " + result);


        IRCTCUserAccount userSix = new IRCTCUserAccount();
        userSix.setName("Sneha");
        userSix.setEmail("sneha@gmail.com");
        userSix.setPassword("Sneha@123");
        userSix.setConfirmPassword("Sneha@123");
        userSix.setPhoneNumber(8700000006L);
        userSix.setTrainName("Vande Bharat");
        userSix.setNumberOfTickets(2);
        userSix.setTotalFare(3000);
        result = portal.createAccount(userSix);
        System.out.println("Is Account Created : " + result);


        IRCTCUserAccount userSeven = new IRCTCUserAccount();
        userSeven.setName("Rahul");
        userSeven.setEmail("rahul@gmail.com");
        userSeven.setPassword("Rahul@123");
        userSeven.setConfirmPassword("Rahul@123");
        userSeven.setPhoneNumber(8700000007L);
        userSeven.setTrainName("Jan Shatabdi");
        userSeven.setNumberOfTickets(2);
        userSeven.setTotalFare(1800);
        result = portal.createAccount(userSeven);
        System.out.println("Is Account Created : " + result);


        IRCTCUserAccount userEight = new IRCTCUserAccount();
        userEight.setName("Anita");
        userEight.setEmail("anita@gmail.com");
        userEight.setPassword("Anita@123");
        userEight.setConfirmPassword("Anita@123");
        userEight.setPhoneNumber(8700000008L);
        userEight.setTrainName("Superfast Express");
        userEight.setNumberOfTickets(3);
        userEight.setTotalFare(2500);
        result = portal.createAccount(userEight);
        System.out.println("Is Account Created : " + result);


        IRCTCUserAccount userNine = new IRCTCUserAccount();
        userNine.setName("Arjun");
        userNine.setEmail("arjun@gmail.com");
        userNine.setPassword("Arjun@123");
        userNine.setConfirmPassword("Arjun@123");
        userNine.setPhoneNumber(8700000009L);
        userNine.setTrainName("Passenger Train");
        userNine.setNumberOfTickets(4);
        userNine.setTotalFare(1000);
        result = portal.createAccount(userNine);
        System.out.println("Is Account Created : " + result);


        IRCTCUserAccount userTen = new IRCTCUserAccount();
        userTen.setName("Meena");
        userTen.setEmail("meena@gmail.com");
        userTen.setPassword("Meena@123");
        userTen.setConfirmPassword("Meena@123");
        userTen.setPhoneNumber(8700000010L);
        userTen.setTrainName("Express Train");
        userTen.setNumberOfTickets(2);
        userTen.setTotalFare(2200);
        result = portal.createAccount(userTen);
        System.out.println("Is Account Created : " + result);


        IRCTCUserAccount userEleven = new IRCTCUserAccount();
        userEleven.setName("Suresh");
        userEleven.setEmail("suresh@gmail.com");
        userEleven.setPassword("Suresh@123");
        userEleven.setConfirmPassword("Suresh@123");
        userEleven.setPhoneNumber(8700000011L);
        userEleven.setTrainName("Mail Express");
        userEleven.setNumberOfTickets(1);
        userEleven.setTotalFare(900);
        result = portal.createAccount(userEleven);
        System.out.println("Is Account Created : " + result);


        IRCTCUserAccount userTwelve = new IRCTCUserAccount();
        userTwelve.setName("Lakshmi");
        userTwelve.setEmail("lakshmi@gmail.com");
        userTwelve.setPassword("Lakshmi@123");
        userTwelve.setConfirmPassword("Lakshmi@123");
        userTwelve.setPhoneNumber(8700000012L);
        userTwelve.setTrainName("Holiday Special");
        userTwelve.setNumberOfTickets(3);
        userTwelve.setTotalFare(2700);
        result = portal.createAccount(userTwelve);
        System.out.println("Is Account Created : " + result);


        IRCTCUserAccount userThirteen = new IRCTCUserAccount();
        userThirteen.setName("Manoj");
        userThirteen.setEmail("manoj@gmail.com");
        userThirteen.setPassword("Manoj@123");
        userThirteen.setConfirmPassword("Manoj@123");
        userThirteen.setPhoneNumber(8700000013L);
        userThirteen.setTrainName("Double Decker");
        userThirteen.setNumberOfTickets(2);
        userThirteen.setTotalFare(1600);
        result = portal.createAccount(userThirteen);
        System.out.println("Is Account Created : " + result);


        IRCTCUserAccount userFourteen = new IRCTCUserAccount();
        userFourteen.setName("Asha");
        userFourteen.setEmail("asha@gmail.com");
        userFourteen.setPassword("Asha@123");
        userFourteen.setConfirmPassword("Asha@123");
        userFourteen.setPhoneNumber(8700000014L);
        userFourteen.setTrainName("Rajya Rani");
        userFourteen.setNumberOfTickets(1);
        userFourteen.setTotalFare(1100);
        result = portal.createAccount(userFourteen);
        System.out.println("Is Account Created : " + result);


        IRCTCUserAccount userFifteen = new IRCTCUserAccount();
        userFifteen.setName("Deepak");
        userFifteen.setEmail("deepak@gmail.com");
        userFifteen.setPassword("Deepak@123");
        userFifteen.setConfirmPassword("Deepak@123");
        userFifteen.setPhoneNumber(8700000015L);
        userFifteen.setTrainName("Sampark Kranti");
        userFifteen.setNumberOfTickets(2);
        userFifteen.setTotalFare(2400);
        result = portal.createAccount(userFifteen);
        System.out.println("Is Account Created : " + result);


        IRCTCUserAccount userSixteen = new IRCTCUserAccount();
        userSixteen.setName("Nisha");
        userSixteen.setEmail("nisha@gmail.com");
        userSixteen.setPassword("Nisha@123");
        userSixteen.setConfirmPassword("Nisha@123");
        userSixteen.setPhoneNumber(8700000016L);
        userSixteen.setTrainName("Tejas Express");
        userSixteen.setNumberOfTickets(1);
        userSixteen.setTotalFare(2000);
        result = portal.createAccount(userSixteen);
        System.out.println("Is Account Created : " + result);


        IRCTCUserAccount userSeventeen = new IRCTCUserAccount();
        userSeventeen.setName("Ramesh");
        userSeventeen.setEmail("ramesh@gmail.com");
        userSeventeen.setPassword("Ramesh@123");
        userSeventeen.setConfirmPassword("Ramesh@123");
        userSeventeen.setPhoneNumber(8700000017L);
        userSeventeen.setTrainName("Local Train");
        userSeventeen.setNumberOfTickets(5);
        userSeventeen.setTotalFare(500);
        result = portal.createAccount(userSeventeen);
        System.out.println("Is Account Created : " + result);


        IRCTCUserAccount userEighteen = new IRCTCUserAccount();
        userEighteen.setName("Kavya");
        userEighteen.setEmail("kavya@gmail.com");
        userEighteen.setPassword("Kavya@123");
        userEighteen.setConfirmPassword("Kavya@123");
        userEighteen.setPhoneNumber(8700000018L);
        userEighteen.setTrainName("Special Express");
        userEighteen.setNumberOfTickets(2);
        userEighteen.setTotalFare(1800);
        result = portal.createAccount(userEighteen);
        System.out.println("Is Account Created : " + result);


        IRCTCUserAccount userNineteen = new IRCTCUserAccount();
        userNineteen.setName("Arvind");
        userNineteen.setEmail("arvind@gmail.com");
        userNineteen.setPassword("Arvind@123");
        userNineteen.setConfirmPassword("Arvind@123");
        userNineteen.setPhoneNumber(8700000019L);
        userNineteen.setTrainName("Express Deluxe");
        userNineteen.setNumberOfTickets(3);
        userNineteen.setTotalFare(3000);
        result = portal.createAccount(userNineteen);
        System.out.println("Is Account Created : " + result);

        portal.getUserInfo();
    }
}