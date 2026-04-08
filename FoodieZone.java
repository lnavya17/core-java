class FoodieZone {

    FoodieZoneUserAccount users[] = new FoodieZoneUserAccount[19];
	int index;

    public boolean createAccount(FoodieZoneUserAccount user){

        boolean isAccountCreated = false;

        boolean isNameValid = false;
        boolean isEmailValid = false;
        boolean isPasswordValid = false;
        boolean isConfirmValid = false;
        boolean isPhoneValid = false;
        boolean isAddressValid = false;
        boolean isCuisineValid = false;
        boolean isMembershipValid = false;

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

        if(user.getDeliveryAddress() != null && !user.getDeliveryAddress().isEmpty()){
            isAddressValid = true;
        }

        if(user.getPreferredCuisine() != null && !user.getPreferredCuisine().isEmpty()){
            isCuisineValid = true;
        }

        if(user.getMembershipType() != null && !user.getMembershipType().isEmpty()){
            isMembershipValid = true;
        }

        if(isNameValid && isEmailValid && isPasswordValid && isConfirmValid &&
           isPhoneValid && isAddressValid && isCuisineValid && isMembershipValid){

            this.users[index++] = user;
            isAccountCreated = true;
        }

        return isAccountCreated;
    }

    public void getUserInfo(){
		System.out.println("List of user account:");
		for(FoodieZoneUserAccount user : users){
			System.out.println("------------------");
			System.out.println("Name: " + user.getName());
			System.out.println("Email: " + user.getEmail());
			System.out.println("Password: " + user.getPassword());
			System.out.println("Confirm Password: " + user.getConfirmPassword());
			System.out.println("Phone Number: " + user.getPhoneNumber());
			System.out.println("Address: " + user.getDeliveryAddress());
			System.out.println("Preferred Cuisine: " + user.getPreferredCuisine());
			System.out.println("Membership Type: " + user.getMembershipType());
		}
    }
}