public class LinkedInExecutor {
    public static void main(String[] args) {

        Profile p1 = new Profile("Senior Software Engineer at Google", "Java, System Design, Kubernetes", 500);
        LinkedIn u1 = new LinkedIn(9001, "Premium", "2 minutes ago", p1);
        u1.getLinkedInDetails();
        System.out.println("-------------------------");

        Profile p2 = new Profile("Data Scientist | AI Researcher", "Python, PyTorch, SQL", 320);
        LinkedIn u2 = new LinkedIn(9002, "Basic", "1 hour ago", p2);
        u2.getLinkedInDetails();
        System.out.println("-------------------------");

        Profile p3 = new Profile("Product Manager at Amazon", "Agile, Roadmap, Market Research", 500);
        LinkedIn u3 = new LinkedIn(9003, "Premium", "Active Now", p3);
        u3.getLinkedInDetails();
        System.out.println("-------------------------");

        Profile p4 = new Profile("Full Stack Developer", "React, Node.js, MongoDB", 150);
        LinkedIn u4 = new LinkedIn(9004, "Basic", "3 days ago", p4);
        u4.getLinkedInDetails();
        System.out.println("-------------------------");

        Profile p5 = new Profile("Cybersecurity Analyst", "Ethical Hacking, SIEM, Firewalls", 410);
        LinkedIn u5 = new LinkedIn(9005, "Premium", "10 minutes ago", p5);
        u5.getLinkedInDetails();
        System.out.println("-------------------------");

        Profile p6 = new Profile("UX/UI Designer", "Figma, Adobe XD, Prototyping", 280);
        LinkedIn u6 = new LinkedIn(9006, "Basic", "Yesterday", p6);
        u6.getLinkedInDetails();
        System.out.println("-------------------------");

        Profile p7 = new Profile("Cloud Architect (AWS/Azure)", "Terraform, Docker, Cloud Security", 500);
        LinkedIn u7 = new LinkedIn(9007, "Premium", "Just now", p7);
        u7.getLinkedInDetails();
        System.out.println("-------------------------");

        Profile p8 = new Profile("Marketing Specialist", "SEO, Content Strategy, Analytics", 200);
        LinkedIn u8 = new LinkedIn(9008, "Basic", "4 hours ago", p8);
        u8.getLinkedInDetails();
        System.out.println("-------------------------");

        Profile p9 = new Profile("HR Manager | Talent Acquisition", "Recruitment, Employee Relations, SAP", 500);
        LinkedIn u9 = new LinkedIn(9009, "Premium", "Active Now", p9);
        u9.getLinkedInDetails();
        System.out.println("-------------------------");

        Profile p10 = new Profile("Civil Engineer", "AutoCAD, Project Management, Structural Design", 90);
        LinkedIn u10 = new LinkedIn(9010, "Basic", "5 days ago", p10);
        u10.getLinkedInDetails();
        System.out.println("-------------------------");

        Profile p11 = new Profile("DevOps Engineer", "Jenkins, Ansible, Linux", 500);
        LinkedIn u11 = new LinkedIn(9011, "Premium", "30 minutes ago", p11);
        u11.getLinkedInDetails();
        System.out.println("-------------------------");

        Profile p12 = new Profile("Financial Analyst", "Excel, Financial Modeling, Bloomberg", 340);
        LinkedIn u12 = new LinkedIn(9012, "Basic", "Active Now", p12);
        u12.getLinkedInDetails();
        System.out.println("-------------------------");

        Profile p13 = new Profile("Technical Lead at Microsoft", ".NET, Azure, Team Leadership", 500);
        LinkedIn u13 = new LinkedIn(9013, "Premium", "2 hours ago", p13);
        u13.getLinkedInDetails();
        System.out.println("-------------------------");

        Profile p14 = new Profile("Content Creator & Blogger", "Copywriting, Social Media, Branding", 500);
        LinkedIn u14 = new LinkedIn(9014, "Basic", "1 week ago", p14);
        u14.getLinkedInDetails();
        System.out.println("-------------------------");

        Profile p15 = new Profile("Blockchain Developer", "Solidity, Ethereum, Web3.js", 220);
        LinkedIn u15 = new LinkedIn(9015, "Premium", "5 minutes ago", p15);
        u15.getLinkedInDetails();
        System.out.println("-------------------------");

        Profile p16 = new Profile("Graphic Designer", "Photoshop, Illustrator, Branding", 180);
        LinkedIn u16 = new LinkedIn(9016, "Basic", "Active Now", p16);
        u16.getLinkedInDetails();
        System.out.println("-------------------------");

        Profile p17 = new Profile("Mobile App Developer (Flutter)", "Dart, Firebase, State Management", 300);
        LinkedIn u17 = new LinkedIn(9017, "Premium", "15 minutes ago", p17);
        u17.getLinkedInDetails();
        System.out.println("-------------------------");

        Profile p18 = new Profile("Mechanical Engineer", "SolidWorks, Manufacturing, MATLAB", 130);
        LinkedIn u18 = new LinkedIn(9018, "Basic", "2 days ago", p18);
        u18.getLinkedInDetails();
        System.out.println("-------------------------");

        Profile p19 = new Profile("Solution Architect", "Microservices, Kafka, Java", 500);
        LinkedIn u19 = new LinkedIn(9019, "Premium", "Active Now", p19);
        u19.getLinkedInDetails();
        System.out.println("-------------------------");

        Profile p20 = new Profile("Customer Success Manager", "CRM, Communication, Retention", 450);
        LinkedIn u20 = new LinkedIn(9020, "Basic", "3 hours ago", p20);
        u20.getLinkedInDetails();
        System.out.println("-------------------------");
    }
}