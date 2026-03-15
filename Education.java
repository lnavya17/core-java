class Education {
    String degree;
    String major;
    String university;
    int yearsToComplete;
    double tuitionFee;
    boolean isOnline;
    int creditCount;
    String level;
    double averageGPA;
    boolean isAccredited;
    String country;
    int scholarshipCount;
    double acceptanceRate;
    String language;
    boolean hasCampus;
    int alumniCount;
    String graduationDate;
    boolean offersPostgrad;
    double rankingScore;
    int facultyCount;

    Education(String degree, String major, String university, int yearsToComplete, double tuitionFee, boolean isOnline, int creditCount, String level, double averageGPA, boolean isAccredited, String country, int scholarshipCount, double acceptanceRate, String language, boolean hasCampus, int alumniCount, String graduationDate, boolean offersPostgrad, double rankingScore, int facultyCount) {
        this.degree = degree;
        this.major = major;
        this.university = university;
        this.yearsToComplete = yearsToComplete;
        this.tuitionFee = tuitionFee;
        this.isOnline = isOnline;
        this.creditCount = creditCount;
        this.level = level;
        this.averageGPA = averageGPA;
        this.isAccredited = isAccredited;
        this.country = country;
        this.scholarshipCount = scholarshipCount;
        this.acceptanceRate = acceptanceRate;
        this.language = language;
        this.hasCampus = hasCampus;
        this.alumniCount = alumniCount;
        this.graduationDate = graduationDate;
        this.offersPostgrad = offersPostgrad;
        this.rankingScore = rankingScore;
        this.facultyCount = facultyCount;
    }

    void display() {
        System.out.println("Degree: " + degree);
        System.out.println("Major: " + major);
        System.out.println("University: " + university);
        System.out.println("Years To Complete: " + yearsToComplete);
        System.out.println("Tuition Fee: " + tuitionFee);
        System.out.println("Is Online: " + isOnline);
        System.out.println("Credit Count: " + creditCount);
        System.out.println("Level: " + level);
        System.out.println("Average GPA: " + averageGPA);
        System.out.println("Is Accredited: " + isAccredited);
        System.out.println("Country: " + country);
        System.out.println("Scholarship Count: " + scholarshipCount);
        System.out.println("Acceptance Rate: " + acceptanceRate);
        System.out.println("Language: " + language);
        System.out.println("Has Campus: " + hasCampus);
        System.out.println("Alumni Count: " + alumniCount);
        System.out.println("Graduation Date: " + graduationDate);
        System.out.println("Offers Postgrad: " + offersPostgrad);
        System.out.println("Ranking Score: " + rankingScore);
        System.out.println("Faculty Count: " + facultyCount);
		System.out.println("----------------------------------");
    }
}