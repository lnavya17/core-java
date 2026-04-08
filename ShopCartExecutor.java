class ShopCartExecutor {
    public static void main(String[] args){

        ShopCart shop = new ShopCart();

        ShopCartUserAccount userOne = new ShopCartUserAccount();
        userOne.setName("Rahul");
        userOne.setEmail("rahul@gmail.com");
        userOne.setPassword("Rahul@123");
        userOne.setConfirmPassword("Rahul@123");
        userOne.setPhoneNumber(9400000001L);
        userOne.setProductName("Laptop");
        userOne.setQuantity(1);
        userOne.setPrice(55000);

        boolean result = shop.createAccount(userOne);
        System.out.println("Is Account Created : " + result);


        ShopCartUserAccount userTwo = new ShopCartUserAccount();
        userTwo.setName("Keerthi");
        userTwo.setEmail("keerthi@gmail.com");
        userTwo.setPassword("Keerthi@123");
        userTwo.setConfirmPassword("Keerthi@123");
        userTwo.setPhoneNumber(9400000002L);
        userTwo.setProductName("Mobile");
        userTwo.setQuantity(2);
        userTwo.setPrice(20000);

        result = shop.createAccount(userTwo);
        System.out.println("Is Account Created : " + result);


        ShopCartUserAccount userThree = new ShopCartUserAccount();
        userThree.setName("Varun");
        userThree.setEmail("varun@gmail.com");
        userThree.setPassword("Varun@123");
        userThree.setConfirmPassword("Varun@123");
        userThree.setPhoneNumber(9400000003L);
        userThree.setProductName("Headphones");
        userThree.setQuantity(3);
        userThree.setPrice(1500);

        result = shop.createAccount(userThree);
        System.out.println("Is Account Created : " + result);


        ShopCartUserAccount userFour = new ShopCartUserAccount();
        userFour.setName("Nisha");
        userFour.setEmail("nisha@gmail.com");
        userFour.setPassword("Nisha@123");
        userFour.setConfirmPassword("Nisha@123");
        userFour.setPhoneNumber(9400000004L);
        userFour.setProductName("Watch");
        userFour.setQuantity(1);
        userFour.setPrice(3000);

        result = shop.createAccount(userFour);
        System.out.println("Is Account Created : " + result);


        ShopCartUserAccount userFive = new ShopCartUserAccount();
        userFive.setName("Arvind");
        userFive.setEmail("arvind@gmail.com");
        userFive.setPassword("Arvind@123");
        userFive.setConfirmPassword("Arvind@123");
        userFive.setPhoneNumber(9400000005L);
        userFive.setProductName("Shoes");
        userFive.setQuantity(2);
        userFive.setPrice(2500);

        result = shop.createAccount(userFive);
        System.out.println("Is Account Created : " + result);
		
		ShopCartUserAccount userSix = new ShopCartUserAccount();
		userSix.setName("Sneha");
		userSix.setEmail("sneha@gmail.com");
		userSix.setPassword("Sneha@123");
		userSix.setConfirmPassword("Sneha@123");
		userSix.setPhoneNumber(9400000006L);
		userSix.setProductName("Handbag");
		userSix.setQuantity(1);
		userSix.setPrice(1500);

		result = shop.createAccount(userSix);
		System.out.println("Is Account Created : " + result);


		ShopCartUserAccount userSeven = new ShopCartUserAccount();
		userSeven.setName("Rahul");
		userSeven.setEmail("rahul@gmail.com");
		userSeven.setPassword("Rahul@123");
		userSeven.setConfirmPassword("Rahul@123");
		userSeven.setPhoneNumber(9400000007L);
		userSeven.setProductName("Watch");
		userSeven.setQuantity(2);
		userSeven.setPrice(3000);

		result = shop.createAccount(userSeven);
		System.out.println("Is Account Created : " + result);


		ShopCartUserAccount userEight = new ShopCartUserAccount();
		userEight.setName("Divya");
		userEight.setEmail("divya@gmail.com");
		userEight.setPassword("Divya@123");
		userEight.setConfirmPassword("Divya@123");
		userEight.setPhoneNumber(9400000008L);
		userEight.setProductName("Dress");
		userEight.setQuantity(1);
		userEight.setPrice(2000);

		result = shop.createAccount(userEight);
		System.out.println("Is Account Created : " + result);


		ShopCartUserAccount userNine = new ShopCartUserAccount();
		userNine.setName("Arjun");
		userNine.setEmail("arjun@gmail.com");
		userNine.setPassword("Arjun@123");
		userNine.setConfirmPassword("Arjun@123");
		userNine.setPhoneNumber(9400000009L);
		userNine.setProductName("Headphones");
		userNine.setQuantity(1);
		userNine.setPrice(3500);

		result = shop.createAccount(userNine);
		System.out.println("Is Account Created : " + result);


		ShopCartUserAccount userTen = new ShopCartUserAccount();
		userTen.setName("Meena");
		userTen.setEmail("meena@gmail.com");
		userTen.setPassword("Meena@123");
		userTen.setConfirmPassword("Meena@123");
		userTen.setPhoneNumber(9400000010L);
		userTen.setProductName("Saree");
		userTen.setQuantity(2);
		userTen.setPrice(4000);

		result = shop.createAccount(userTen);
		System.out.println("Is Account Created : " + result);


		ShopCartUserAccount userEleven = new ShopCartUserAccount();
		userEleven.setName("Suresh");
		userEleven.setEmail("suresh@gmail.com");
		userEleven.setPassword("Suresh@123");
		userEleven.setConfirmPassword("Suresh@123");
		userEleven.setPhoneNumber(9400000011L);
		userEleven.setProductName("Laptop Bag");
		userEleven.setQuantity(1);
		userEleven.setPrice(1800);

		result = shop.createAccount(userEleven);
		System.out.println("Is Account Created : " + result);


		ShopCartUserAccount userTwelve = new ShopCartUserAccount();
		userTwelve.setName("Lakshmi");
		userTwelve.setEmail("lakshmi@gmail.com");
		userTwelve.setPassword("Lakshmi@123");
		userTwelve.setConfirmPassword("Lakshmi@123");
		userTwelve.setPhoneNumber(9400000012L);
		userTwelve.setProductName("Jewellery Set");
		userTwelve.setQuantity(1);
		userTwelve.setPrice(5000);

		result = shop.createAccount(userTwelve);
		System.out.println("Is Account Created : " + result);


		ShopCartUserAccount userThirteen = new ShopCartUserAccount();
		userThirteen.setName("Manoj");
		userThirteen.setEmail("manoj@gmail.com");
		userThirteen.setPassword("Manoj@123");
		userThirteen.setConfirmPassword("Manoj@123");
		userThirteen.setPhoneNumber(9400000013L);
		userThirteen.setProductName("T-Shirt");
		userThirteen.setQuantity(3);
		userThirteen.setPrice(1200);

		result = shop.createAccount(userThirteen);
		System.out.println("Is Account Created : " + result);


		ShopCartUserAccount userFourteen = new ShopCartUserAccount();
		userFourteen.setName("Asha");
		userFourteen.setEmail("asha@gmail.com");
		userFourteen.setPassword("Asha@123");
		userFourteen.setConfirmPassword("Asha@123");
		userFourteen.setPhoneNumber(9400000014L);
		userFourteen.setProductName("Sandals");
		userFourteen.setQuantity(2);
		userFourteen.setPrice(1800);

		result = shop.createAccount(userFourteen);
		System.out.println("Is Account Created : " + result);


		ShopCartUserAccount userFifteen = new ShopCartUserAccount();
		userFifteen.setName("Deepak");
		userFifteen.setEmail("deepak@gmail.com");
		userFifteen.setPassword("Deepak@123");
		userFifteen.setConfirmPassword("Deepak@123");
		userFifteen.setPhoneNumber(9400000015L);
		userFifteen.setProductName("Backpack");
		userFifteen.setQuantity(1);
		userFifteen.setPrice(2200);

		result = shop.createAccount(userFifteen);
		System.out.println("Is Account Created : " + result);


		ShopCartUserAccount userSixteen = new ShopCartUserAccount();
		userSixteen.setName("Nisha");
		userSixteen.setEmail("nisha@gmail.com");
		userSixteen.setPassword("Nisha@123");
		userSixteen.setConfirmPassword("Nisha@123");
		userSixteen.setPhoneNumber(9400000016L);
		userSixteen.setProductName("Perfume");
		userSixteen.setQuantity(1);
		userSixteen.setPrice(2500);

		result = shop.createAccount(userSixteen);
		System.out.println("Is Account Created : " + result);


		ShopCartUserAccount userSeventeen = new ShopCartUserAccount();
		userSeventeen.setName("Ramesh");
		userSeventeen.setEmail("ramesh@gmail.com");
		userSeventeen.setPassword("Ramesh@123");
		userSeventeen.setConfirmPassword("Ramesh@123");
		userSeventeen.setPhoneNumber(9400000017L);
		userSeventeen.setProductName("Formal Shoes");
		userSeventeen.setQuantity(1);
		userSeventeen.setPrice(3000);

		result = shop.createAccount(userSeventeen);
		System.out.println("Is Account Created : " + result);


		ShopCartUserAccount userEighteen = new ShopCartUserAccount();
		userEighteen.setName("Kavya");
		userEighteen.setEmail("kavya@gmail.com");
		userEighteen.setPassword("Kavya@123");
		userEighteen.setConfirmPassword("Kavya@123");
		userEighteen.setPhoneNumber(9400000018L);
		userEighteen.setProductName("Kurti");
		userEighteen.setQuantity(2);
		userEighteen.setPrice(1600);

		result = shop.createAccount(userEighteen);
		System.out.println("Is Account Created : " + result);


		ShopCartUserAccount userNineteen = new ShopCartUserAccount();
		userNineteen.setName("Arjun");
		userNineteen.setEmail("arjun@gmail.com");
		userNineteen.setPassword("Arjun@123");
		userNineteen.setConfirmPassword("Arjun@123");
		userNineteen.setPhoneNumber(9400000019L);
		userNineteen.setProductName("Smart Watch");
		userNineteen.setQuantity(1);
		userNineteen.setPrice(4500);

		result = shop.createAccount(userNineteen);
		System.out.println("Is Account Created : " + result);
		
        shop.getUserInfo();
    }
}