class JobPortalX {

    JobPortalUserAccount users[] = new JobPortalUserAccount[19];
	int index;

    public boolean createAccount(JobPortalUserAccount user){

        boolean isAccountCreated = false;

        boolean isNameValid = false;
        boolean isEmailValid = false;
        boolean isPasswordValid = false;
        boolean isConfirmValid = false;
        boolean isPhoneValid = false;
        boolean isQualificationValid = false;
        boolean isSkillsValid = false;
        boolean isExperienceValid = false;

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

        if(user.getQualification() != null && !user.getQualification().isEmpty()){
            isQualificationValid = true;
        }

        if(user.getSkills() != null && !user.getSkills().isEmpty()){
            isSkillsValid = true;
        }

        if(user.getExperience() >= 0){
            isExperienceValid = true;
        }

        if(isNameValid && isEmailValid && isPasswordValid && isConfirmValid &&
           isPhoneValid && isQualificationValid && isSkillsValid && isExperienceValid){

            this.users[index++] = user;
            isAccountCreated = true;
        }

        return isAccountCreated;
    }

    public void getUserInfo(){
		System.out.println("List of user account:");
		for(JobPortalUserAccount user : users){
			System.out.println("------------------");
			System.out.println("Name: " + user.getName());
			System.out.println("Email: " + user.getEmail());
			System.out.println("Password: " + user.getPassword());
			System.out.println("Confirm Password: " + user.getConfirmPassword());
			System.out.println("Phone Number: " + user.getPhoneNumber());
			System.out.println("Qualification: " + user.getQualification());
			System.out.println("Skills: " + user.getSkills());
			System.out.println("Experience: " + user.getExperience());
		}
    }
}