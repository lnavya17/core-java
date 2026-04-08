class PetCareHub {

    PetCareUserAccount users[] = new PetCareUserAccount[19];
	int index;

    public boolean createAccount(PetCareUserAccount user){

        boolean isAccountCreated = false;

        boolean isNameValid = false;
        boolean isEmailValid = false;
        boolean isPasswordValid = false;
        boolean isConfirmValid = false;
        boolean isPhoneValid = false;
        boolean isPetTypeValid = false;
        boolean isPetNameValid = false;
        boolean isPetAgeValid = false;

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

        if(user.getPetType() != null && !user.getPetType().isEmpty()){
            isPetTypeValid = true;
        }

        if(user.getPetName() != null && !user.getPetName().isEmpty()){
            isPetNameValid = true;
        }

        if(user.getPetAge() > 0){
            isPetAgeValid = true;
        }

        if(isNameValid && isEmailValid && isPasswordValid && isConfirmValid &&
           isPhoneValid && isPetTypeValid && isPetNameValid && isPetAgeValid){

            this.users[index++] = user;
            isAccountCreated = true;
        }

        return isAccountCreated;
    }

    public void getUserInfo(){
		System.out.println("List of user account:");
		for(PetCareUserAccount user : users){
			System.out.println("------------------");
			System.out.println("Name: " + user.getName());
			System.out.println("Email: " + user.getEmail());
			System.out.println("Password: " + user.getPassword());
			System.out.println("Confirm Password: " + user.getConfirmPassword());
			System.out.println("Phone Number: " + user.getPhoneNumber());
			System.out.println("Pet Type: " + user.getPetType());
			System.out.println("Pet Name: " + user.getPetName());
			System.out.println("Pet Age: " + user.getPetAge());
		}
    }
}