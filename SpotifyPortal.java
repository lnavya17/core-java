class SpotifyPortal {

    SpotifyUserAccount users[] = new SpotifyUserAccount[19];
    int index;

    public boolean createAccount(SpotifyUserAccount user) {

        boolean isAccountCreated = false;
        boolean isNameValid = false;
        boolean isEmailValid = false;
        boolean isPasswordValid = false;
        boolean isConfirmValid = false;
        boolean isPhoneValid = false;
        boolean isPlanValid = false;
        boolean isMonthsValid = false;
        boolean isAmountValid = false;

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

        if (user.getPlanType() != null && !user.getPlanType().isEmpty()) {
            isPlanValid = true;
        }

        if (user.getSubscriptionMonths() > 0) {
            isMonthsValid = true;
        }

        if (user.getAmount() > 0) {
            isAmountValid = true;
        }

        if (isNameValid && isEmailValid && isPasswordValid && isConfirmValid &&
            isPhoneValid && isPlanValid && isMonthsValid && isAmountValid) {

            this.users[index++] = user;
            isAccountCreated = true;
        }

        return isAccountCreated;
    }

    public void getUserInfo() {
        System.out.println("List of Spotify Users:");

        for (SpotifyUserAccount user : users) {
            if (user != null) {
                System.out.println("------------------");
                System.out.println("Name: " + user.getName());
                System.out.println("Email: " + user.getEmail());
                System.out.println("Phone: " + user.getPhoneNumber());
                System.out.println("Plan: " + user.getPlanType());
                System.out.println("Months: " + user.getSubscriptionMonths());
                System.out.println("Amount: " + user.getAmount());
            }
        }
    }
}