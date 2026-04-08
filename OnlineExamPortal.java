class OnlineExamPortal {

    OnlineExamUserAccount users[] = new OnlineExamUserAccount[19];
    int index;

    public boolean createAccount(OnlineExamUserAccount user){

        boolean isAccountCreated = false;
        boolean isNameValid = false;
        boolean isEmailValid = false;
        boolean isPasswordValid = false;
        boolean isConfirmValid = false;
        boolean isPhoneValid = false;
        boolean isCourseValid = false;
        boolean isDateValid = false;
        boolean isMarksValid = false;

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

        if(user.getCourseName() != null && !user.getCourseName().isEmpty()){
            isCourseValid = true;
        }

        if(user.getExamDate() != null && !user.getExamDate().isEmpty()){
            isDateValid = true;
        }

        if(user.getTotalMarks() > 0){
            isMarksValid = true;
        }

        if(isNameValid && isEmailValid && isPasswordValid && isConfirmValid &&
           isPhoneValid && isCourseValid && isDateValid && isMarksValid){

            this.users[index++] = user;
            isAccountCreated = true;
        }

        return isAccountCreated;
    }

    public void getUserInfo(){
        System.out.println("List of Online Exam Users:");
        for(OnlineExamUserAccount user : users){
            System.out.println("------------------");
            System.out.println("Name: " + user.getName());
            System.out.println("Email: " + user.getEmail());
            System.out.println("Phone: " + user.getPhoneNumber());
            System.out.println("Course: " + user.getCourseName());
            System.out.println("Exam Date: " + user.getExamDate());
            System.out.println("Marks: " + user.getTotalMarks());
        }
    }
}