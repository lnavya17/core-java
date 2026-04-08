class FoodieExpress {

    FoodieExpressUserAccount users[] = new FoodieExpressUserAccount[19];
	int index;

    public boolean createAccount(FoodieExpressUserAccount user){

        boolean isAccountCreated = false;

        boolean isNameValid = false;
        boolean isEmailValid = false;
        boolean isPasswordValid = false;
        boolean isConfirmValid = false;
        boolean isPhoneValid = false;
        boolean isFoodValid = false;
        boolean isQuantityValid = false;
        boolean isAddressValid = false;

        if(user.getName() != null && !user.getName().isEmpty()){
            isNameValid = true;
        }

        if(user.getEmail() != null && !user.getEmail().isEmpty()){
            isEmailValid = true;
        }

        if(user.getPassword() != null && !user.getPassword().isEmpty()){
            isPasswordValid = true;
        }

        if(user.getConfirmPassword() != null && !user.getConfirmPassword().isEmpty()){
            isConfirmValid = true;
        }

        if(user.getPhoneNumber() > 0){
            isPhoneValid = true;
        }

        if(user.getFoodItem() != null && !user.getFoodItem().isEmpty()){
            isFoodValid = true;
        }

        if(user.getQuantity() > 0){
            isQuantityValid = true;
        }

        if(user.getDeliveryAddress() != null && !user.getDeliveryAddress().isEmpty()){
            isAddressValid = true;
        }

        if(isNameValid && isEmailValid && isPasswordValid && isConfirmValid &&
           isPhoneValid && isFoodValid && isQuantityValid && isAddressValid){

            this.users[index++] = user;
            isAccountCreated = true;
        }

        return isAccountCreated;
    }

    public void getUserInfo(){
		System.out.println("List of users account:");
		for(FoodieExpressUserAccount user : users){
			System.out.println("------------------");
			System.out.println("Name: " + user.getName());
			System.out.println("Email: " + user.getEmail());
			System.out.println("Password: " + user.getPassword());
			System.out.println("Confirm Password: " + user.getConfirmPassword());
			System.out.println("Phone Number: " + user.getPhoneNumber());
			System.out.println("Food Item: " + user.getFoodItem());
			System.out.println("Quantity: " + user.getQuantity());
			System.out.println("Delivery Address: " + user.getDeliveryAddress());
		}
    }
}