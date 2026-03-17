public class CompanyExecutor {
	public static void main(String[] args) {

		Company c1 = new Company();
		c1.companyId = 701;
		c1.companyName = "TechNova Solutions";
		c1.domain = "Fintech";
		Project p1 = new Project();
		p1.projectName = "Alpha Pay";
		p1.technologyStack = "Java, Spring Boot";
		p1.durationInMonths = 12;
		c1.project = p1;
		c1.getCompanyDetails();

		Company c2 = new Company();
		c2.companyId = 702;
		c2.companyName = "HealthSync";
		c2.domain = "Healthcare";
		Project p2 = new Project();
		p2.projectName = "Patient Portal";
		p2.technologyStack = "React, Node.js";
		p2.durationInMonths = 8;
		c2.project = p2;
		c2.getCompanyDetails();

		Company c3 = new Company();
		c3.companyId = 703;
		c3.companyName = "RetailFlow";
		c3.domain = "E-commerce";
		Project p3 = new Project();
		p3.projectName = "Smart Cart";
		p3.technologyStack = "Python, Django";
		p3.durationInMonths = 6;
		c3.project = p3;
		c3.getCompanyDetails();

		Company c4 = new Company();
		c4.companyId = 704;
		c4.companyName = "CyberShield";
		c4.domain = "Cybersecurity";
		Project p4 = new Project();
		p4.projectName = "Threat Detector";
		p4.technologyStack = "C++, Go";
		p4.durationInMonths = 18;
		c4.project = p4;
		c4.getCompanyDetails();

		Company c5 = new Company();
		c5.companyId = 705;
		c5.companyName = "EduLeap";
		c5.domain = "Edtech";
		Project p5 = new Project();
		p5.projectName = "Virtual Classroom";
		p5.technologyStack = "WebRTC, Angular";
		p5.durationInMonths = 10;
		c5.project = p5;
		c5.getCompanyDetails();

		Company c6 = new Company();
		c6.companyId = 706;
		c6.companyName = "AutoDrive AI";
		c6.domain = "Automotive";
		Project p6 = new Project();
		p6.projectName = "Lidar Navigator";
		p6.technologyStack = "Python, TensorFlow";
		p6.durationInMonths = 24;
		c6.project = p6;
		c6.getCompanyDetails();

		Company c7 = new Company();
		c7.companyId = 707;
		c7.companyName = "GreenGrid";
		c7.domain = "Energy";
		Project p7 = new Project();
		p7.projectName = "Solar Optimizer";
		p7.technologyStack = "Rust, Vue.js";
		p7.durationInMonths = 14;
		c7.project = p7;
		c7.getCompanyDetails();

		Company c8 = new Company();
		c8.companyId = 708;
		c8.companyName = "TravelGo";
		c8.domain = "Hospitality";
		Project p8 = new Project();
		p8.projectName = "Booking Engine";
		p8.technologyStack = "PHP, Laravel";
		p8.durationInMonths = 5;
		c8.project = p8;
		c8.getCompanyDetails();

		Company c9 = new Company();
		c9.companyId = 709;
		c9.companyName = "LogiLink";
		c9.domain = "Logistics";
		Project p9 = new Project();
		p9.projectName = "Fleet Tracker";
		p9.technologyStack = "Java, Android";
		p9.durationInMonths = 9;
		c9.project = p9;
		c9.getCompanyDetails();

		Company c10 = new Company();
		c10.companyId = 710;
		c10.companyName = "DataViz";
		c10.domain = "Analytics";
		Project p10 = new Project();
		p10.projectName = "Insight Dashboard";
		p10.technologyStack = "R, Shiny";
		p10.durationInMonths = 7;
		c10.project = p10;
		c10.getCompanyDetails();

		Company c11 = new Company();
		c11.companyId = 711;
		c11.companyName = "CloudCore";
		c11.domain = "SaaS";
		Project p11 = new Project();
		p11.projectName = "API Gateway";
		p11.technologyStack = "Kotlin, AWS";
		p11.durationInMonths = 15;
		c11.project = p11;
		c11.getCompanyDetails();

		Company c12 = new Company();
		c12.companyId = 712;
		c12.companyName = "FoodieFix";
		c12.domain = "Food Delivery";
		Project p12 = new Project();
		p12.projectName = "Menu Mapper";
		p12.technologyStack = "Flutter, Firebase";
		p12.durationInMonths = 4;
		c12.project = p12;
		c12.getCompanyDetails();

		Company c13 = new Company();
		c13.companyId = 713;
		c13.companyName = "GameOn";
		c13.domain = "Gaming";
		Project p13 = new Project();
		p13.projectName = "Physics Engine";
		p13.technologyStack = "C#, Unity";
		p13.durationInMonths = 36;
		c13.project = p13;
		c13.getCompanyDetails();

		Company c14 = new Company();
		c14.companyId = 714;
		c14.companyName = "SecureBank";
		c14.domain = "Fintech";
		Project p14 = new Project();
		p14.projectName = "Vault Crypt";
		p14.technologyStack = "Java, Solidity";
		p14.durationInMonths = 20;
		c14.project = p14;
		c14.getCompanyDetails();

		Company c15 = new Company();
		c15.companyId = 715;
		c15.companyName = "BioLab";
		c15.domain = "Bioinformatics";
		Project p15 = new Project();
		p15.projectName = "Gene Sequencer";
		p15.technologyStack = "Python, Perl";
		p15.durationInMonths = 30;
		c15.project = p15;
		c15.getCompanyDetails();

		Company c16 = new Company();
		c16.companyId = 716;
		c16.companyName = "StreamCast";
		c16.domain = "Media";
		Project p16 = new Project();
		p16.projectName = "Live Edge";
		p16.technologyStack = "Swift, Go";
		p16.durationInMonths = 11;
		c16.project = p16;
		c16.getCompanyDetails();

		Company c17 = new Company();
		c17.companyId = 717;
		c17.companyName = "AgriTech";
		c17.domain = "Agriculture";
		Project p17 = new Project();
		p17.projectName = "Crop Yield AI";
		p17.technologyStack = "Python, Scikit-learn";
		p17.durationInMonths = 13;
		c17.project = p17;
		c17.getCompanyDetails();

		Company c18 = new Company();
		c18.companyId = 718;
		c18.companyName = "PropTech";
		c18.domain = "Real Estate";
		Project p18 = new Project();
		p18.projectName = "3D Home Tour";
		p18.technologyStack = "JavaScript, Three.js";
		p18.durationInMonths = 7;
		c18.project = p18;
		c18.getCompanyDetails();

		Company c19 = new Company();
		c19.companyId = 719;
		c19.companyName = "SocialSphere";
		c19.domain = "Social Media";
		Project p19 = new Project();
		p19.projectName = "Ad Targeting";
		p19.technologyStack = "Scala, Spark";
		p19.durationInMonths = 16;
		c19.project = p19;
		c19.getCompanyDetails();

		Company c20 = new Company();
		c20.companyId = 720;
		c20.companyName = "DeepSpace";
		c20.domain = "Aerospace";
		Project p20 = new Project();
		p20.projectName = "Orbit Analysis";
		p20.technologyStack = "Fortran, MATLAB";
		p20.durationInMonths = 48;
		c20.project = p20;
		c20.getCompanyDetails();
	}
}