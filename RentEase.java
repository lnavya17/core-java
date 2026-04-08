class RentEase {

    RentEaseUserAccount users[] = new RentEaseUserAccount[19];
	int index;

    public boolean createAccount(RentEaseUserAccount user){

        boolean isAccountCreated = false;

        boolean isNameValid = false;
        boolean isEmailValid = false;
        boolean isPasswordValid = false;
        boolean isConfirmValid = false;
        boolean isPhoneValid = false;
        boolean isHouseValid = false;
        boolean isLocationValid = false;
        boolean isRentValid = false;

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

        if(user.getHouseType() != null && !user.getHouseType().isEmpty()){
            isHouseValid = true;
        }

        if(user.getLocation() != null && !user.getLocation().isEmpty()){
            isLocationValid = true;
        }

        if(user.getRentAmount() > 0){
            isRentValid = true;
        }

        if(isNameValid && isEmailValid && isPasswordValid && isConfirmValid &&
           isPhoneValid && isHouseValid && isLocationValid && isRentValid){

            this.users[index++] = user;
            isAccountCreated = true;
        }

        return isAccountCreated;
    }

    public void getUserInfo(){
		System.out.println("List of user account:");
		for(RentEaseUserAccount user : users){
			System.out.println("------------------");
			System.out.println("Name: " + user.getName());
			System.out.println("Email: " + user.getEmail());
			System.out.println("Password: " + user.getPassword());
			System.out.println("Confirm Password: " + user.getConfirmPassword());
			System.out.println("Phone Number: " + user.getPhoneNumber());
			System.out.println("House Type: " + user.getHouseType());
			System.out.println("Location: " + user.getLocation());
			System.out.println("Rent Amount: " + user.getRentAmount());
		}
    }
}