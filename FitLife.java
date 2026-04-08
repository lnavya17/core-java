class FitLife {

    FitLifeUserAccount users[] = new FitLifeUserAccount[19];
	int index;

    public boolean createAccount(FitLifeUserAccount user){

        boolean isAccountCreated = false;

        boolean isNameValid = false;
        boolean isEmailValid = false;
        boolean isPasswordValid = false;
        boolean isConfirmValid = false;
        boolean isPhoneValid = false;
        boolean isAgeValid = false;
        boolean isWeightValid = false;
        boolean isGoalValid = false;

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

        if(user.getAge() > 0){
            isAgeValid = true;
        }

        if(user.getWeight() > 0){
            isWeightValid = true;
        }

        if(user.getFitnessGoal() != null && !user.getFitnessGoal().isEmpty()){
            isGoalValid = true;
        }

        if(isNameValid && isEmailValid && isPasswordValid && isConfirmValid &&
           isPhoneValid && isAgeValid && isWeightValid && isGoalValid){

            this.users[index++] = user;
            isAccountCreated = true;
        }

        return isAccountCreated;
    }

    public void getUserInfo(){
		System.out.println("List of user account:");
		for(FitLifeUserAccount user : users){
			System.out.println("------------------");
			System.out.println("Name: " + user.getName());
			System.out.println("Email: " + user.getEmail());
			System.out.println("Password: " + user.getPassword());
			System.out.println("Confirm Password: " + user.getConfirmPassword());
			System.out.println("Phone Number: " + user.getPhoneNumber());
			System.out.println("Age: " + user.getAge());
			System.out.println("Weight: " + user.getWeight());
			System.out.println("Fitness Goal: " + user.getFitnessGoal());
		}
    }
}