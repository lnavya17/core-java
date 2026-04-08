class TravelNest {

    TravelNestUserAccount users[] = new TravelNestUserAccount[19];
	int index;

    public boolean createAccount(TravelNestUserAccount user){
        boolean isAccountCreated = false;

        boolean isNameValid = false;
        boolean isEmailValid = false;
        boolean isPasswordValid = false;
        boolean isConfirmPasswordValid = false;
        boolean isPhoneValid = false;
        boolean isPassportValid = false;
        boolean isNationalityValid = false;
        boolean isDobValid = false;

        if(user.getFullName() != null && !user.getFullName().isEmpty()){
            isNameValid = true;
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

        if(user.getPassportNumber() != null && !user.getPassportNumber().isEmpty()){
            isPassportValid = true;
        }

        if(user.getNationality() != null && !user.getNationality().isEmpty()){
            isNationalityValid = true;
        }

        if(user.getDateOfBirth() != null && !user.getDateOfBirth().isEmpty()){
            isDobValid = true;
        }

        if(isNameValid && isEmailValid && isPasswordValid && isConfirmPasswordValid &&
           isPhoneValid && isPassportValid && isNationalityValid && isDobValid){

            this.users[index++] = user;
            isAccountCreated = true;
        }

        return isAccountCreated;
    }

    public void getUserInfo(){
		System.out.println("List of user accounts:");
		for(TravelNestUserAccount user : users){
			System.out.println("------------------");
			System.out.println("Full Name: " + user.getFullName());
			System.out.println("Email: " + user.getEmail());
			System.out.println("Password: " + user.getPassword());
			System.out.println("Confirm Password: " + user.getConfirmPassword());
			System.out.println("Phone Number: " + user.getPhoneNumber());
			System.out.println("Passport Number: " + user.getPassportNumber());
			System.out.println("Nationality: " + user.getNationality());
			System.out.println("Date of Birth: " + user.getDateOfBirth());
		}
    }
}