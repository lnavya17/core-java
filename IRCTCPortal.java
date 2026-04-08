class IRCTCPortal {

    IRCTCUserAccount users[] = new IRCTCUserAccount[19];
    int index;

    public boolean createAccount(IRCTCUserAccount user) {

        boolean isAccountCreated = false;
        boolean isNameValid = false;
        boolean isEmailValid = false;
        boolean isPasswordValid = false;
        boolean isConfirmValid = false;
        boolean isPhoneValid = false;
        boolean isTrainValid = false;
        boolean isTicketsValid = false;
        boolean isFareValid = false;

        if (user.getName() != null && !user.getName().isEmpty()) {
            isNameValid = true;
        }

        if (user.getEmail() != null && !user.getEmail().isEmpty()) {
            isEmailValid = true;
        }

        if (user.getPassword() != null && !user.getPassword().isEmpty()) {
            isPasswordValid = true;
        }

        if (user.getConfirmPassword() != null && !user.getConfirmPassword().isEmpty()) {
            isConfirmValid = true;
        }

        if (user.getPhoneNumber() > 0) {
            isPhoneValid = true;
        }

        if (user.getTrainName() != null && !user.getTrainName().isEmpty()) {
            isTrainValid = true;
        }

        if (user.getNumberOfTickets() > 0) {
            isTicketsValid = true;
        }

        if (user.getTotalFare() > 0) {
            isFareValid = true;
        }

        if (isNameValid && isEmailValid && isPasswordValid && isConfirmValid &&
            isPhoneValid && isTrainValid && isTicketsValid && isFareValid) {

            this.users[index++] = user;
            isAccountCreated = true;
        }

        return isAccountCreated;
    }

    public void getUserInfo() {
        System.out.println("List of IRCTC Users:");

        for (IRCTCUserAccount user : users) {
            if (user != null) {
                System.out.println("------------------");
                System.out.println("Name: " + user.getName());
                System.out.println("Email: " + user.getEmail());
                System.out.println("Phone: " + user.getPhoneNumber());
                System.out.println("Train: " + user.getTrainName());
                System.out.println("Tickets: " + user.getNumberOfTickets());
                System.out.println("Fare: " + user.getTotalFare());
            }
        }
    }
}