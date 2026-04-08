class StyleHub{
	SHUserAccount sHUserAccounts[] = new SHUserAccount[19];
	int index;
	
	public boolean createAccount(SHUserAccount sHUserAccount){
		boolean isAccountCreated = false;
		boolean isNameValid = false;
		boolean isEmailValid= false;
		boolean isPasswordValid= false;
		boolean isConfirmPasswordValid= false;
		boolean isContactNoValid= false;
		boolean isAddressValid = false;
		boolean isCityValid= false;
		boolean isPincodeValid= false;
		
		if(sHUserAccount.getName()!=null && !sHUserAccount.getName().isEmpty()){
			isNameValid = true;
		}
		
		if(sHUserAccount.getEmail()!=null && !sHUserAccount.getEmail().isEmpty()){
			isEmailValid = true;
		}
		
		if(sHUserAccount.getPassword()!=null && !sHUserAccount.getPassword().isEmpty()){
			isPasswordValid = true;
		}
		
		if(sHUserAccount.getConfirm()!=null && !sHUserAccount.getConfirm().isEmpty()){
			isConfirmPasswordValid = true;
		}
		
		if(sHUserAccount.getContactNo() > 0){
			isContactNoValid = true;
		}
		
		if(sHUserAccount.getAddress()!=null && !sHUserAccount.getAddress().isEmpty()){
			isAddressValid = true;
		}
		
		if(sHUserAccount.getCity()!=null && !sHUserAccount.getCity().isEmpty()){
			isCityValid = true;
		}
		
		if(sHUserAccount.getPincode() > 0){
			isPincodeValid = true;
		}
		
		if(isNameValid && isEmailValid && isPasswordValid && isConfirmPasswordValid && isContactNoValid && isAddressValid && isCityValid && isPincodeValid){
			this.sHUserAccounts[index++] = sHUserAccount;
			isAccountCreated = true;
		}
		return isAccountCreated;
	}
	
	public void getUserInfo(){
		System.out.println("List of user account:");
		for(SHUserAccount sHUserAccount:sHUserAccounts){
			System.out.println("------------------");
			System.out.println("User First name "+sHUserAccount.getName());
			System.out.println("User email Id "+sHUserAccount.getEmail());
			System.out.println("Password "+sHUserAccount.getPassword());
			System.out.println("Confirm Password "+sHUserAccount.getConfirm());
			System.out.println("Contact No "+sHUserAccount.getContactNo());
			System.out.println("Address "+sHUserAccount.getAddress());
			System.out.println("City "+sHUserAccount.getCity());
			System.out.println("Pincode "+sHUserAccount.getPincode());
		}
	}
}