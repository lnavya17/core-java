class FlyingMachine{
	UserAccount userAccounts[] = new UserAccount[19];
	int index;
	
	public boolean createAccount(UserAccount userAccount){
		boolean isAccountCreated = false;
		boolean isFNameValid = false;
		boolean isLNameValid= false;
		boolean isEmailValid= false;
		boolean isPasswordValid= false;
		boolean isConfirmPasswordValid= false;
		boolean isContactNoValid= false;
		boolean isGenderValid= false;
		boolean isDobValid= false;
		
		if(userAccount.getFirstName()!=null && !userAccount.getFirstName().isEmpty()){
			isFNameValid = true;
		}
		
		if(userAccount.getLastName()!=null && !userAccount.getLastName().isEmpty()){
			isLNameValid = true;
		}
		
		if(userAccount.getEmail()!=null && !userAccount.getEmail().isEmpty()){
			isEmailValid = true;
		}
		
		if(userAccount.getPassword()!=null && !userAccount.getPassword().isEmpty()){
			isPasswordValid = true;
		}
		
		if(userAccount.getConfirm()!=null && !userAccount.getConfirm().isEmpty()){
			isConfirmPasswordValid = true;
		}
		
		if(userAccount.getContactNo() > 0){
			isContactNoValid = true;
		}
		
		if(userAccount.getGender()!=null && !userAccount.getGender().isEmpty()){
			isGenderValid = true;
		}
		
		if(userAccount.getDob()!=null && !userAccount.getDob().isEmpty()){
			isDobValid = true;
		}
		
		if(isFNameValid && isLNameValid && isEmailValid && isPasswordValid && isConfirmPasswordValid && isContactNoValid && isDobValid && isGenderValid){
			this.userAccounts[index++] = userAccount;
			isAccountCreated = true;
		}
		return isAccountCreated;
	}
	
	public void getUserInfo(){
		System.out.println("List of users are:");
		for(UserAccount userAccount : userAccounts){
			System.out.println("------------------");
			System.out.println("User First name "+userAccount.getFirstName());
			System.out.println("User Last name "+userAccount.getLastName());
			System.out.println("User email Id "+userAccount.getEmail());
			System.out.println("Password "+userAccount.getPassword());
			System.out.println("Confirm Password "+userAccount.getConfirm());
			System.out.println("Contact No "+userAccount.getContactNo());
			System.out.println("Date of Birth "+userAccount.getDob());
			System.out.println("Gender "+userAccount.getGender());
		}
	}
}