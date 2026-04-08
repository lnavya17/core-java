class GymFlex {

    GymFlexUserAccount users[] = new GymFlexUserAccount[19];
	int index;

    public boolean createAccount(GymFlexUserAccount user){

        boolean isAccountCreated = false;

        boolean isNameValid = false;
        boolean isEmailValid = false;
        boolean isPasswordValid = false;
        boolean isConfirmValid = false;
        boolean isPhoneValid = false;
        boolean isPlanValid = false;
        boolean isDurationValid = false;
        boolean isTrainerValid = false;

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

        if(user.getMembershipPlan() != null && !user.getMembershipPlan().isEmpty()){
            isPlanValid = true;
        }

        if(user.getDurationInMonths() > 0){
            isDurationValid = true;
        }

        if(user.getTrainerName() != null && !user.getTrainerName().isEmpty()){
            isTrainerValid = true;
        }

        if(isNameValid && isEmailValid && isPasswordValid && isConfirmValid &&
           isPhoneValid && isPlanValid && isDurationValid && isTrainerValid){

            this.users[index++] = user;
            isAccountCreated = true;
        }

        return isAccountCreated;
    }

    public void getUserInfo(){
		System.out.println("List of user account:");
		for(GymFlexUserAccount user : users){
			System.out.println("------------------");
			System.out.println("Name: " + user.getName());
			System.out.println("Email: " + user.getEmail());
			System.out.println("Password: " + user.getPassword());
			System.out.println("Confirm Password: " + user.getConfirmPassword());
			System.out.println("Phone Number: " + user.getPhoneNumber());
			System.out.println("Membership Plan: " + user.getMembershipPlan());
			System.out.println("Duration (Months): " + user.getDurationInMonths());
			System.out.println("Trainer Name: " + user.getTrainerName());
		}
    }
}