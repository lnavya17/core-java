class OnlineExamExecutor {
    public static void main(String[] args){

        OnlineExamPortal portal = new OnlineExamPortal();

        OnlineExamUserAccount userOne = new OnlineExamUserAccount();
        userOne.setName("Aditya");
        userOne.setEmail("aditya@gmail.com");
        userOne.setPassword("Aditya@123");
        userOne.setConfirmPassword("Aditya@123");
        userOne.setPhoneNumber(8700000001L);
        userOne.setCourseName("Java");
        userOne.setExamDate("10-06-2026");
        userOne.setTotalMarks(100);
        boolean result = portal.createAccount(userOne);
        System.out.println("Is Account Created : " + result);


        OnlineExamUserAccount userTwo = new OnlineExamUserAccount();
        userTwo.setName("Bhavana");
        userTwo.setEmail("bhavana@gmail.com");
        userTwo.setPassword("Bhavana@123");
        userTwo.setConfirmPassword("Bhavana@123");
        userTwo.setPhoneNumber(8700000002L);
        userTwo.setCourseName("Python");
        userTwo.setExamDate("11-06-2026");
        userTwo.setTotalMarks(100);
        result = portal.createAccount(userTwo);
        System.out.println("Is Account Created : " + result);


        OnlineExamUserAccount userThree = new OnlineExamUserAccount();
        userThree.setName("Charan");
        userThree.setEmail("charan@gmail.com");
        userThree.setPassword("Charan@123");
        userThree.setConfirmPassword("Charan@123");
        userThree.setPhoneNumber(8700000003L);
        userThree.setCourseName("C");
        userThree.setExamDate("12-06-2026");
        userThree.setTotalMarks(100);
        result = portal.createAccount(userThree);
        System.out.println("Is Account Created : " + result);


        OnlineExamUserAccount userFour = new OnlineExamUserAccount();
        userFour.setName("Divya");
        userFour.setEmail("divya@gmail.com");
        userFour.setPassword("Divya@123");
        userFour.setConfirmPassword("Divya@123");
        userFour.setPhoneNumber(8700000004L);
        userFour.setCourseName("C++");
        userFour.setExamDate("13-06-2026");
        userFour.setTotalMarks(100);
        result = portal.createAccount(userFour);
        System.out.println("Is Account Created : " + result);


        OnlineExamUserAccount userFive = new OnlineExamUserAccount();
        userFive.setName("Eshwar");
        userFive.setEmail("eshwar@gmail.com");
        userFive.setPassword("Eshwar@123");
        userFive.setConfirmPassword("Eshwar@123");
        userFive.setPhoneNumber(8700000005L);
        userFive.setCourseName("Data Structures");
        userFive.setExamDate("14-06-2026");
        userFive.setTotalMarks(100);
        result = portal.createAccount(userFive);
        System.out.println("Is Account Created : " + result);


        OnlineExamUserAccount userSix = new OnlineExamUserAccount();
        userSix.setName("Sneha");
        userSix.setEmail("sneha@gmail.com");
        userSix.setPassword("Sneha@123");
        userSix.setConfirmPassword("Sneha@123");
        userSix.setPhoneNumber(8700000006L);
        userSix.setCourseName("Algorithms");
        userSix.setExamDate("15-06-2026");
        userSix.setTotalMarks(100);
        result = portal.createAccount(userSix);
        System.out.println("Is Account Created : " + result);


        OnlineExamUserAccount userSeven = new OnlineExamUserAccount();
        userSeven.setName("Rahul");
        userSeven.setEmail("rahul@gmail.com");
        userSeven.setPassword("Rahul@123");
        userSeven.setConfirmPassword("Rahul@123");
        userSeven.setPhoneNumber(8700000007L);
        userSeven.setCourseName("DBMS");
        userSeven.setExamDate("16-06-2026");
        userSeven.setTotalMarks(100);
        result = portal.createAccount(userSeven);
        System.out.println("Is Account Created : " + result);


        OnlineExamUserAccount userEight = new OnlineExamUserAccount();
        userEight.setName("Anita");
        userEight.setEmail("anita@gmail.com");
        userEight.setPassword("Anita@123");
        userEight.setConfirmPassword("Anita@123");
        userEight.setPhoneNumber(8700000008L);
        userEight.setCourseName("Operating System");
        userEight.setExamDate("17-06-2026");
        userEight.setTotalMarks(100);
        result = portal.createAccount(userEight);
        System.out.println("Is Account Created : " + result);


        OnlineExamUserAccount userNine = new OnlineExamUserAccount();
        userNine.setName("Arjun");
        userNine.setEmail("arjun@gmail.com");
        userNine.setPassword("Arjun@123");
        userNine.setConfirmPassword("Arjun@123");
        userNine.setPhoneNumber(8700000009L);
        userNine.setCourseName("Computer Networks");
        userNine.setExamDate("18-06-2026");
        userNine.setTotalMarks(100);
        result = portal.createAccount(userNine);
        System.out.println("Is Account Created : " + result);


        OnlineExamUserAccount userTen = new OnlineExamUserAccount();
        userTen.setName("Meena");
        userTen.setEmail("meena@gmail.com");
        userTen.setPassword("Meena@123");
        userTen.setConfirmPassword("Meena@123");
        userTen.setPhoneNumber(8700000010L);
        userTen.setCourseName("AI");
        userTen.setExamDate("19-06-2026");
        userTen.setTotalMarks(100);
        result = portal.createAccount(userTen);
        System.out.println("Is Account Created : " + result);


        OnlineExamUserAccount userEleven = new OnlineExamUserAccount();
        userEleven.setName("Suresh");
        userEleven.setEmail("suresh@gmail.com");
        userEleven.setPassword("Suresh@123");
        userEleven.setConfirmPassword("Suresh@123");
        userEleven.setPhoneNumber(8700000011L);
        userEleven.setCourseName("ML");
        userEleven.setExamDate("20-06-2026");
        userEleven.setTotalMarks(100);
        result = portal.createAccount(userEleven);
        System.out.println("Is Account Created : " + result);


        OnlineExamUserAccount userTwelve = new OnlineExamUserAccount();
        userTwelve.setName("Lakshmi");
        userTwelve.setEmail("lakshmi@gmail.com");
        userTwelve.setPassword("Lakshmi@123");
        userTwelve.setConfirmPassword("Lakshmi@123");
        userTwelve.setPhoneNumber(8700000012L);
        userTwelve.setCourseName("Cloud");
        userTwelve.setExamDate("21-06-2026");
        userTwelve.setTotalMarks(100);
        result = portal.createAccount(userTwelve);
        System.out.println("Is Account Created : " + result);


        OnlineExamUserAccount userThirteen = new OnlineExamUserAccount();
        userThirteen.setName("Manoj");
        userThirteen.setEmail("manoj@gmail.com");
        userThirteen.setPassword("Manoj@123");
        userThirteen.setConfirmPassword("Manoj@123");
        userThirteen.setPhoneNumber(8700000013L);
        userThirteen.setCourseName("Cyber Security");
        userThirteen.setExamDate("22-06-2026");
        userThirteen.setTotalMarks(100);
        result = portal.createAccount(userThirteen);
        System.out.println("Is Account Created : " + result);


        OnlineExamUserAccount userFourteen = new OnlineExamUserAccount();
        userFourteen.setName("Asha");
        userFourteen.setEmail("asha@gmail.com");
        userFourteen.setPassword("Asha@123");
        userFourteen.setConfirmPassword("Asha@123");
        userFourteen.setPhoneNumber(8700000014L);
        userFourteen.setCourseName("React");
        userFourteen.setExamDate("23-06-2026");
        userFourteen.setTotalMarks(100);
        result = portal.createAccount(userFourteen);
        System.out.println("Is Account Created : " + result);


        OnlineExamUserAccount userFifteen = new OnlineExamUserAccount();
        userFifteen.setName("Deepak");
        userFifteen.setEmail("deepak@gmail.com");
        userFifteen.setPassword("Deepak@123");
        userFifteen.setConfirmPassword("Deepak@123");
        userFifteen.setPhoneNumber(8700000015L);
        userFifteen.setCourseName("Spring Boot");
        userFifteen.setExamDate("24-06-2026");
        userFifteen.setTotalMarks(100);
        result = portal.createAccount(userFifteen);
        System.out.println("Is Account Created : " + result);


        OnlineExamUserAccount userSixteen = new OnlineExamUserAccount();
        userSixteen.setName("Nisha");
        userSixteen.setEmail("nisha@gmail.com");
        userSixteen.setPassword("Nisha@123");
        userSixteen.setConfirmPassword("Nisha@123");
        userSixteen.setPhoneNumber(8700000016L);
        userSixteen.setCourseName("Angular");
        userSixteen.setExamDate("25-06-2026");
        userSixteen.setTotalMarks(100);
        result = portal.createAccount(userSixteen);
        System.out.println("Is Account Created : " + result);


        OnlineExamUserAccount userSeventeen = new OnlineExamUserAccount();
        userSeventeen.setName("Ramesh");
        userSeventeen.setEmail("ramesh@gmail.com");
        userSeventeen.setPassword("Ramesh@123");
        userSeventeen.setConfirmPassword("Ramesh@123");
        userSeventeen.setPhoneNumber(8700000017L);
        userSeventeen.setCourseName("DevOps");
        userSeventeen.setExamDate("26-06-2026");
        userSeventeen.setTotalMarks(100);
        result = portal.createAccount(userSeventeen);
        System.out.println("Is Account Created : " + result);


        OnlineExamUserAccount userEighteen = new OnlineExamUserAccount();
        userEighteen.setName("Kavya");
        userEighteen.setEmail("kavya@gmail.com");
        userEighteen.setPassword("Kavya@123");
        userEighteen.setConfirmPassword("Kavya@123");
        userEighteen.setPhoneNumber(8700000018L);
        userEighteen.setCourseName("Blockchain");
        userEighteen.setExamDate("27-06-2026");
        userEighteen.setTotalMarks(100);
        result = portal.createAccount(userEighteen);
        System.out.println("Is Account Created : " + result);


        OnlineExamUserAccount userNineteen = new OnlineExamUserAccount();
        userNineteen.setName("Arvind");
        userNineteen.setEmail("arvind@gmail.com");
        userNineteen.setPassword("Arvind@123");
        userNineteen.setConfirmPassword("Arvind@123");
        userNineteen.setPhoneNumber(8700000019L);
        userNineteen.setCourseName("AI");
        userNineteen.setExamDate("28-06-2026");
        userNineteen.setTotalMarks(100);
        result = portal.createAccount(userNineteen);
        System.out.println("Is Account Created : " + result);

        portal.getUserInfo();
    }
}