class HealthCarePlus {

    HealthCareUserAccount users[] = new HealthCareUserAccount[19];
	int index;

    public boolean createAccount(HealthCareUserAccount user){

        boolean isAccountCreated = false;

        boolean isNameValid = false;
        boolean isEmailValid = false;
        boolean isPasswordValid = false;
        boolean isConfirmValid = false;
        boolean isPhoneValid = false;
        boolean isDoctorValid = false;
        boolean isSpecializationValid = false;
        boolean isDateValid = false;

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

        if(user.getDoctorName() != null && !user.getDoctorName().isEmpty()){
            isDoctorValid = true;
        }

        if(user.getSpecialization() != null && !user.getSpecialization().isEmpty()){
            isSpecializationValid = true;
        }

        if(user.getAppointmentDate() != null && !user.getAppointmentDate().isEmpty()){
            isDateValid = true;
        }

        if(isNameValid && isEmailValid && isPasswordValid && isConfirmValid &&
           isPhoneValid && isDoctorValid && isSpecializationValid && isDateValid){

            this.users[index++] = user;
            isAccountCreated = true;
        }

        return isAccountCreated;
    }

    public void getUserInfo(){
		System.out.println("List of user accounts:");
		for(HealthCareUserAccount user : users){
			System.out.println("------------------");
			System.out.println("Name: " + user.getName());
			System.out.println("Email: " + user.getEmail());
			System.out.println("Password: " + user.getPassword());
			System.out.println("Confirm Password: " + user.getConfirmPassword());
			System.out.println("Phone Number: " + user.getPhoneNumber());
			System.out.println("Doctor Name: " + user.getDoctorName());
			System.out.println("Specialization: " + user.getSpecialization());
			System.out.println("Appointment Date: " + user.getAppointmentDate());
		}
    }
}