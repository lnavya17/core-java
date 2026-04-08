class ShopNest {

    ShopNestUserAccount users[] = new ShopNestUserAccount[19];
	int index;

    public boolean createAccount(ShopNestUserAccount user){
        boolean isAccountCreated = false;

        boolean isUsernameValid = false;
        boolean isEmailValid = false;
        boolean isPasswordValid = false;
        boolean isConfirmPasswordValid = false;
        boolean isPhoneValid = false;
        boolean isAddressValid = false;
        boolean isCityValid = false;
        boolean isPincodeValid = false;

        if(user.getUsername() != null && !user.getUsername().isEmpty()){
            isUsernameValid = true;
        }

        if(user.getEmail() != null && !user.getEmail().isEmpty()){
            isEmailValid = true;
        }

        if(user.getPassword() != null && !user.getPassword().isEmpty()){
            isPasswordValid = true;
        }

        if(user.getConfirmPassword() != null && !user.getConfirmPassword().isEmpty()){
            isConfirmPasswordValid = true;
        }

        if(user.getPhoneNumber() > 0){
            isPhoneValid = true;
        }

        if(user.getAddress() != null && !user.getAddress().isEmpty()){
            isAddressValid = true;
        }

        if(user.getCity() != null && !user.getCity().isEmpty()){
            isCityValid = true;
        }

        if(user.getPincode() > 0){
            isPincodeValid = true;
        }

        if(isUsernameValid && isEmailValid && isPasswordValid && isConfirmPasswordValid &&
           isPhoneValid && isAddressValid && isCityValid && isPincodeValid){

            this.users[index++] = user;
            isAccountCreated = true;
        }

        return isAccountCreated;
    }

    public void getUserInfo(){
		System.out.println("List of user Account:");
		for(ShopNestUserAccount user : users){
			System.out.println("------------------");
			System.out.println("Username: " + user.getUsername());
			System.out.println("Email: " + user.getEmail());
			System.out.println("Password: " + user.getPassword());
			System.out.println("Confirm Password: " + user.getConfirmPassword());
			System.out.println("Phone Number: " + user.getPhoneNumber());
			System.out.println("Address: " + user.getAddress());
			System.out.println("City: " + user.getCity());
			System.out.println("Pincode: " + user.getPincode());
		}
    }
}