public class LanguageExecutor {
    public static void main(String[] args) {

        Syntax s1 = new Syntax("//", "public static void main", true);
        ProgrammingLanguage l1 = new ProgrammingLanguage(101, "Java", "James Gosling", s1);
        l1.getLanguageDetails();
        System.out.println("-------------------------");

        Syntax s2 = new Syntax("#", "if __name__ == '__main__':", false);
        ProgrammingLanguage l2 = new ProgrammingLanguage(102, "Python", "Guido van Rossum", s2);
        l2.getLanguageDetails();
        System.out.println("-------------------------");

        Syntax s3 = new Syntax("//", "int main()", true);
        ProgrammingLanguage l3 = new ProgrammingLanguage(103, "C++", "Bjarne Stroustrup", s3);
        l3.getLanguageDetails();
        System.out.println("-------------------------");

        Syntax s4 = new Syntax("//", "N/A (Scripting)", false);
        ProgrammingLanguage l4 = new ProgrammingLanguage(104, "JavaScript", "Brendan Eich", s4);
        l4.getLanguageDetails();
        System.out.println("-------------------------");

        Syntax s5 = new Syntax("//", "static void Main", true);
        ProgrammingLanguage l5 = new ProgrammingLanguage(105, "C#", "Anders Hejlsberg", s5);
        l5.getLanguageDetails();
        System.out.println("-------------------------");

        Syntax s6 = new Syntax("#", "N/A", false);
        ProgrammingLanguage l6 = new ProgrammingLanguage(106, "Ruby", "Yukihiro Matsumoto", s6);
        l6.getLanguageDetails();
        System.out.println("-------------------------");

        Syntax s7 = new Syntax("//", "@main", false);
        ProgrammingLanguage l7 = new ProgrammingLanguage(107, "Swift", "Chris Lattner", s7);
        l7.getLanguageDetails();
        System.out.println("-------------------------");

        Syntax s8 = new Syntax("//", "func main()", false);
        ProgrammingLanguage l8 = new ProgrammingLanguage(108, "Go", "Robert Griesemer", s8);
        l8.getLanguageDetails();
        System.out.println("-------------------------");

        Syntax s9 = new Syntax("//", "fn main()", true);
        ProgrammingLanguage l9 = new ProgrammingLanguage(109, "Rust", "Graydon Hoare", s9);
        l9.getLanguageDetails();
        System.out.println("-------------------------");

        Syntax s10 = new Syntax("//", "fun main()", false);
        ProgrammingLanguage l10 = new ProgrammingLanguage(110, "Kotlin", "JetBrains", s10);
        l10.getLanguageDetails();
        System.out.println("-------------------------");

        Syntax s11 = new Syntax("// or #", "N/A", true);
        ProgrammingLanguage l11 = new ProgrammingLanguage(111, "PHP", "Rasmus Lerdorf", s11);
        l11.getLanguageDetails();
        System.out.println("-------------------------");

        Syntax s12 = new Syntax("//", "N/A", false);
        ProgrammingLanguage l12 = new ProgrammingLanguage(112, "TypeScript", "Anders Hejlsberg", s12);
        l12.getLanguageDetails();
        System.out.println("-------------------------");

        Syntax s13 = new Syntax("//", "def main", false);
        ProgrammingLanguage l13 = new ProgrammingLanguage(113, "Scala", "Martin Odersky", s13);
        l13.getLanguageDetails();
        System.out.println("-------------------------");

        Syntax s14 = new Syntax("#", "N/A", true);
        ProgrammingLanguage l14 = new ProgrammingLanguage(114, "Perl", "Larry Wall", s14);
        l14.getLanguageDetails();
        System.out.println("-------------------------");

        Syntax s15 = new Syntax("--", "main =", false);
        ProgrammingLanguage l15 = new ProgrammingLanguage(115, "Haskell", "Lennart Augustsson", s15);
        l15.getLanguageDetails();
        System.out.println("-------------------------");

        Syntax s16 = new Syntax("//", "void main()", true);
        ProgrammingLanguage l16 = new ProgrammingLanguage(116, "Dart", "Lars Bak", s16);
        l16.getLanguageDetails();
        System.out.println("-------------------------");

        Syntax s17 = new Syntax("--", "N/A", false);
        ProgrammingLanguage l17 = new ProgrammingLanguage(117, "Lua", "Roberto Ierusalimschy", s17);
        l17.getLanguageDetails();
        System.out.println("-------------------------");

        Syntax s18 = new Syntax("#", "N/A", false);
        ProgrammingLanguage l18 = new ProgrammingLanguage(118, "R", "Ross Ihaka", s18);
        l18.getLanguageDetails();
        System.out.println("-------------------------");

        Syntax s19 = new Syntax("#", "N/A", false);
        ProgrammingLanguage l19 = new ProgrammingLanguage(119, "Julia", "Jeff Bezanson", s19);
        l19.getLanguageDetails();
        System.out.println("-------------------------");

        Syntax s20 = new Syntax("!", "program", false);
        ProgrammingLanguage l20 = new ProgrammingLanguage(120, "Fortran", "John Backus", s20);
        l20.getLanguageDetails();
        System.out.println("-------------------------");
    }
}