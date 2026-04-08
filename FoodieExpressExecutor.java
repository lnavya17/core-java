class FoodieExpressExecutor {
    public static void main(String[] args){

        FoodieExpress foodApp = new FoodieExpress();

        FoodieExpressUserAccount userOne = new FoodieExpressUserAccount();
        userOne.setName("Rohan");
        userOne.setEmail("rohan@gmail.com");
        userOne.setPassword("Rohan@123");
        userOne.setConfirmPassword("Rohan@123");
        userOne.setPhoneNumber(9300000001L);
        userOne.setFoodItem("Pizza");
        userOne.setQuantity(2);
        userOne.setDeliveryAddress("BTM Layout, Bangalore");

        boolean result = foodApp.createAccount(userOne);
        System.out.println("Is Account Created : " + result);


        FoodieExpressUserAccount userTwo = new FoodieExpressUserAccount();
        userTwo.setName("Anjali");
        userTwo.setEmail("anjali@gmail.com");
        userTwo.setPassword("Anjali@123");
        userTwo.setConfirmPassword("Anjali@123");
        userTwo.setPhoneNumber(9300000002L);
        userTwo.setFoodItem("Burger");
        userTwo.setQuantity(1);
        userTwo.setDeliveryAddress("Indiranagar, Bangalore");

        result = foodApp.createAccount(userTwo);
        System.out.println("Is Account Created : " + result);


        FoodieExpressUserAccount userThree = new FoodieExpressUserAccount();
        userThree.setName("Vikas");
        userThree.setEmail("vikas@gmail.com");
        userThree.setPassword("Vikas@123");
        userThree.setConfirmPassword("Vikas@123");
        userThree.setPhoneNumber(9300000003L);
        userThree.setFoodItem("Biryani");
        userThree.setQuantity(3);
        userThree.setDeliveryAddress("Whitefield, Bangalore");

        result = foodApp.createAccount(userThree);
        System.out.println("Is Account Created : " + result);


        FoodieExpressUserAccount userFour = new FoodieExpressUserAccount();
        userFour.setName("Pooja");
        userFour.setEmail("pooja@gmail.com");
        userFour.setPassword("Pooja@123");
        userFour.setConfirmPassword("Pooja@123");
        userFour.setPhoneNumber(9300000004L);
        userFour.setFoodItem("Dosa");
        userFour.setQuantity(4);
        userFour.setDeliveryAddress("Jayanagar, Bangalore");

        result = foodApp.createAccount(userFour);
        System.out.println("Is Account Created : " + result);


        FoodieExpressUserAccount userFive = new FoodieExpressUserAccount();
        userFive.setName("Sahil");
        userFive.setEmail("sahil@gmail.com");
        userFive.setPassword("Sahil@123");
        userFive.setConfirmPassword("Sahil@123");
        userFive.setPhoneNumber(9300000005L);
        userFive.setFoodItem("Fried Rice");
        userFive.setQuantity(2);
        userFive.setDeliveryAddress("Electronic City, Bangalore");

        result = foodApp.createAccount(userFive);
        System.out.println("Is Account Created : " + result);
		
		FoodieExpressUserAccount userSix = new FoodieExpressUserAccount();
		userSix.setName("Sneha");
		userSix.setEmail("sneha@gmail.com");
		userSix.setPassword("Sneha@123");
		userSix.setConfirmPassword("Sneha@123");
		userSix.setPhoneNumber(9300000006L);
		userSix.setFoodItem("Biryani");
		userSix.setQuantity(1);
		userSix.setDeliveryAddress("BTM Layout, Bangalore");

		result = foodApp.createAccount(userSix);
		System.out.println("Is Account Created : " + result);


		FoodieExpressUserAccount userSeven = new FoodieExpressUserAccount();
		userSeven.setName("Rahul");
		userSeven.setEmail("rahul@gmail.com");
		userSeven.setPassword("Rahul@123");
		userSeven.setConfirmPassword("Rahul@123");
		userSeven.setPhoneNumber(9300000007L);
		userSeven.setFoodItem("Pizza");
		userSeven.setQuantity(3);
		userSeven.setDeliveryAddress("Indiranagar, Bangalore");

		result = foodApp.createAccount(userSeven);
		System.out.println("Is Account Created : " + result);


		FoodieExpressUserAccount userEight = new FoodieExpressUserAccount();
		userEight.setName("Divya");
		userEight.setEmail("divya@gmail.com");
		userEight.setPassword("Divya@123");
		userEight.setConfirmPassword("Divya@123");
		userEight.setPhoneNumber(9300000008L);
		userEight.setFoodItem("Burger");
		userEight.setQuantity(2);
		userEight.setDeliveryAddress("Whitefield, Bangalore");

		result = foodApp.createAccount(userEight);
		System.out.println("Is Account Created : " + result);


		FoodieExpressUserAccount userNine = new FoodieExpressUserAccount();
		userNine.setName("Arjun");
		userNine.setEmail("arjun@gmail.com");
		userNine.setPassword("Arjun@123");
		userNine.setConfirmPassword("Arjun@123");
		userNine.setPhoneNumber(9300000009L);
		userNine.setFoodItem("Dosa");
		userNine.setQuantity(4);
		userNine.setDeliveryAddress("Yelahanka, Bangalore");

		result = foodApp.createAccount(userNine);
		System.out.println("Is Account Created : " + result);


		FoodieExpressUserAccount userTen = new FoodieExpressUserAccount();
		userTen.setName("Meena");
		userTen.setEmail("meena@gmail.com");
		userTen.setPassword("Meena@123");
		userTen.setConfirmPassword("Meena@123");
		userTen.setPhoneNumber(9300000010L);
		userTen.setFoodItem("Idli");
		userTen.setQuantity(5);
		userTen.setDeliveryAddress("Jayanagar, Bangalore");

		result = foodApp.createAccount(userTen);
		System.out.println("Is Account Created : " + result);


		FoodieExpressUserAccount userEleven = new FoodieExpressUserAccount();
		userEleven.setName("Suresh");
		userEleven.setEmail("suresh@gmail.com");
		userEleven.setPassword("Suresh@123");
		userEleven.setConfirmPassword("Suresh@123");
		userEleven.setPhoneNumber(9300000011L);
		userEleven.setFoodItem("Paneer Butter Masala");
		userEleven.setQuantity(2);
		userEleven.setDeliveryAddress("Hebbal, Bangalore");

		result = foodApp.createAccount(userEleven);
		System.out.println("Is Account Created : " + result);


		FoodieExpressUserAccount userTwelve = new FoodieExpressUserAccount();
		userTwelve.setName("Lakshmi");
		userTwelve.setEmail("lakshmi@gmail.com");
		userTwelve.setPassword("Lakshmi@123");
		userTwelve.setConfirmPassword("Lakshmi@123");
		userTwelve.setPhoneNumber(9300000012L);
		userTwelve.setFoodItem("Pasta");
		userTwelve.setQuantity(1);
		userTwelve.setDeliveryAddress("Malleshwaram, Bangalore");

		result = foodApp.createAccount(userTwelve);
		System.out.println("Is Account Created : " + result);


		FoodieExpressUserAccount userThirteen = new FoodieExpressUserAccount();
		userThirteen.setName("Manoj");
		userThirteen.setEmail("manoj@gmail.com");
		userThirteen.setPassword("Manoj@123");
		userThirteen.setConfirmPassword("Manoj@123");
		userThirteen.setPhoneNumber(9300000013L);
		userThirteen.setFoodItem("Sandwich");
		userThirteen.setQuantity(3);
		userThirteen.setDeliveryAddress("Banashankari, Bangalore");

		result = foodApp.createAccount(userThirteen);
		System.out.println("Is Account Created : " + result);


		FoodieExpressUserAccount userFourteen = new FoodieExpressUserAccount();
		userFourteen.setName("Asha");
		userFourteen.setEmail("asha@gmail.com");
		userFourteen.setPassword("Asha@123");
		userFourteen.setConfirmPassword("Asha@123");
		userFourteen.setPhoneNumber(9300000014L);
		userFourteen.setFoodItem("Noodles");
		userFourteen.setQuantity(2);
		userFourteen.setDeliveryAddress("Electronic City, Bangalore");

		result = foodApp.createAccount(userFourteen);
		System.out.println("Is Account Created : " + result);


		FoodieExpressUserAccount userFifteen = new FoodieExpressUserAccount();
		userFifteen.setName("Deepak");
		userFifteen.setEmail("deepak@gmail.com");
		userFifteen.setPassword("Deepak@123");
		userFifteen.setConfirmPassword("Deepak@123");
		userFifteen.setPhoneNumber(9300000015L);
		userFifteen.setFoodItem("Fried Chicken");
		userFifteen.setQuantity(4);
		userFifteen.setDeliveryAddress("Marathahalli, Bangalore");

		result = foodApp.createAccount(userFifteen);
		System.out.println("Is Account Created : " + result);


		FoodieExpressUserAccount userSixteen = new FoodieExpressUserAccount();
		userSixteen.setName("Nisha");
		userSixteen.setEmail("nisha@gmail.com");
		userSixteen.setPassword("Nisha@123");
		userSixteen.setConfirmPassword("Nisha@123");
		userSixteen.setPhoneNumber(9300000016L);
		userSixteen.setFoodItem("Ice Cream");
		userSixteen.setQuantity(2);
		userSixteen.setDeliveryAddress("HSR Layout, Bangalore");

		result = foodApp.createAccount(userSixteen);
		System.out.println("Is Account Created : " + result);


		FoodieExpressUserAccount userSeventeen = new FoodieExpressUserAccount();
		userSeventeen.setName("Ramesh");
		userSeventeen.setEmail("ramesh@gmail.com");
		userSeventeen.setPassword("Ramesh@123");
		userSeventeen.setConfirmPassword("Ramesh@123");
		userSeventeen.setPhoneNumber(9300000017L);
		userSeventeen.setFoodItem("Parotta");
		userSeventeen.setQuantity(3);
		userSeventeen.setDeliveryAddress("Koramangala, Bangalore");

		result = foodApp.createAccount(userSeventeen);
		System.out.println("Is Account Created : " + result);


		FoodieExpressUserAccount userEighteen = new FoodieExpressUserAccount();
		userEighteen.setName("Kavya");
		userEighteen.setEmail("kavya@gmail.com");
		userEighteen.setPassword("Kavya@123");
		userEighteen.setConfirmPassword("Kavya@123");
		userEighteen.setPhoneNumber(9300000018L);
		userEighteen.setFoodItem("Pani Puri");
		userEighteen.setQuantity(5);
		userEighteen.setDeliveryAddress("JP Nagar, Bangalore");

		result = foodApp.createAccount(userEighteen);
		System.out.println("Is Account Created : " + result);


		FoodieExpressUserAccount userNineteen = new FoodieExpressUserAccount();
		userNineteen.setName("Arvind");
		userNineteen.setEmail("arvind@gmail.com");
		userNineteen.setPassword("Arvind@123");
		userNineteen.setConfirmPassword("Arvind@123");
		userNineteen.setPhoneNumber(9300000019L);
		userNineteen.setFoodItem("Meals");
		userNineteen.setQuantity(2);
		userNineteen.setDeliveryAddress("Yeshwanthpur, Bangalore");

		result = foodApp.createAccount(userNineteen);
		System.out.println("Is Account Created : " + result);
		
        foodApp.getUserInfo();
    }
}