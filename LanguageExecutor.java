public class LanguageExecutor {
    public static void main(String[] args) {

        ProgrammingLanguage l1 = new ProgrammingLanguage();
        l1.langId = 101;
        l1.languageName = "Java";
        l1.creator = "James Gosling";
        Syntax s1 = new Syntax();
        s1.commentStyle = "//";
        s1.keywordForMain = "public static void main";
        s1.requiresSemicolon = true;
        l1.syntax = s1;
        l1.getLanguageDetails();

        ProgrammingLanguage l2 = new ProgrammingLanguage();
        l2.langId = 102;
        l2.languageName = "Python";
        l2.creator = "Guido van Rossum";
        Syntax s2 = new Syntax();
        s2.commentStyle = "#";
        s2.keywordForMain = "if __name__ == '__main__':";
        s2.requiresSemicolon = false;
        l2.syntax = s2;
        l2.getLanguageDetails();

        ProgrammingLanguage l3 = new ProgrammingLanguage();
        l3.langId = 103;
        l3.languageName = "C++";
        l3.creator = "Bjarne Stroustrup";
        Syntax s3 = new Syntax();
        s3.commentStyle = "//";
        s3.keywordForMain = "int main()";
        s3.requiresSemicolon = true;
        l3.syntax = s3;
        l3.getLanguageDetails();

        ProgrammingLanguage l4 = new ProgrammingLanguage();
        l4.langId = 104;
        l4.languageName = "JavaScript";
        l4.creator = "Brendan Eich";
        Syntax s4 = new Syntax();
        s4.commentStyle = "//";
        s4.keywordForMain = "N/A (Scripting)";
        s4.requiresSemicolon = false; // Optional in most cases
        l4.syntax = s4;
        l4.getLanguageDetails();

        ProgrammingLanguage l5 = new ProgrammingLanguage();
        l5.langId = 105;
        l5.languageName = "C#";
        l5.creator = "Anders Hejlsberg";
        Syntax s5 = new Syntax();
        s5.commentStyle = "//";
        s5.keywordForMain = "static void Main";
        s5.requiresSemicolon = true;
        l5.syntax = s5;
        l5.getLanguageDetails();

        ProgrammingLanguage l6 = new ProgrammingLanguage();
        l6.langId = 106;
        l6.languageName = "Ruby";
        l6.creator = "Yukihiro Matsumoto";
        Syntax s6 = new Syntax();
        s6.commentStyle = "#";
        s6.keywordForMain = "N/A";
        s6.requiresSemicolon = false;
        l6.syntax = s6;
        l6.getLanguageDetails();

        ProgrammingLanguage l7 = new ProgrammingLanguage();
        l7.langId = 107;
        l7.languageName = "Swift";
        l7.creator = "Chris Lattner";
        Syntax s7 = new Syntax();
        s7.commentStyle = "//";
        s7.keywordForMain = "@main";
        s7.requiresSemicolon = false;
        l7.syntax = s7;
        l7.getLanguageDetails();

        ProgrammingLanguage l8 = new ProgrammingLanguage();
        l8.langId = 108;
        l8.languageName = "Go";
        l8.creator = "Robert Griesemer";
        Syntax s8 = new Syntax();
        s8.commentStyle = "//";
        s8.keywordForMain = "func main()";
        s8.requiresSemicolon = false;
        l8.syntax = s8;
        l8.getLanguageDetails();

        ProgrammingLanguage l9 = new ProgrammingLanguage();
        l9.langId = 109;
        l9.languageName = "Rust";
        l9.creator = "Graydon Hoare";
        Syntax s9 = new Syntax();
        s9.commentStyle = "//";
        s9.keywordForMain = "fn main()";
        s9.requiresSemicolon = true;
        l9.syntax = s9;
        l9.getLanguageDetails();

        ProgrammingLanguage l10 = new ProgrammingLanguage();
        l10.langId = 110;
        l10.languageName = "Kotlin";
        l10.creator = "JetBrains";
        Syntax s10 = new Syntax();
        s10.commentStyle = "//";
        s10.keywordForMain = "fun main()";
        s10.requiresSemicolon = false;
        l10.syntax = s10;
        l10.getLanguageDetails();

        ProgrammingLanguage l11 = new ProgrammingLanguage();
        l11.langId = 111;
        l11.languageName = "PHP";
        l11.creator = "Rasmus Lerdorf";
        Syntax s11 = new Syntax();
        s11.commentStyle = "// or #";
        s11.keywordForMain = "N/A";
        s11.requiresSemicolon = true;
        l11.syntax = s11;
        l11.getLanguageDetails();

        ProgrammingLanguage l12 = new ProgrammingLanguage();
        l12.langId = 112;
        l12.languageName = "TypeScript";
        l12.creator = "Anders Hejlsberg";
        Syntax s12 = new Syntax();
        s12.commentStyle = "//";
        s12.keywordForMain = "N/A";
        s12.requiresSemicolon = false;
        l12.syntax = s12;
        l12.getLanguageDetails();

        ProgrammingLanguage l13 = new ProgrammingLanguage();
        l13.langId = 113;
        l13.languageName = "Scala";
        l13.creator = "Martin Odersky";
        Syntax s13 = new Syntax();
        s13.commentStyle = "//";
        s13.keywordForMain = "def main";
        s13.requiresSemicolon = false;
        l13.syntax = s13;
        l13.getLanguageDetails();

        ProgrammingLanguage l14 = new ProgrammingLanguage();
        l14.langId = 114;
        l14.languageName = "Perl";
        l14.creator = "Larry Wall";
        Syntax s14 = new Syntax();
        s14.commentStyle = "#";
        s14.keywordForMain = "N/A";
        s14.requiresSemicolon = true;
        l14.syntax = s14;
        l14.getLanguageDetails();

        ProgrammingLanguage l15 = new ProgrammingLanguage();
        l15.langId = 115;
        l15.languageName = "Haskell";
        l15.creator = "Lennart Augustsson";
        Syntax s15 = new Syntax();
        s15.commentStyle = "--";
        s15.keywordForMain = "main =";
        s15.requiresSemicolon = false;
        l15.syntax = s15;
        l15.getLanguageDetails();

        ProgrammingLanguage l16 = new ProgrammingLanguage();
        l16.langId = 116;
        l16.languageName = "Dart";
        l16.creator = "Lars Bak";
        Syntax s16 = new Syntax();
        s16.commentStyle = "//";
        s16.keywordForMain = "void main()";
        s16.requiresSemicolon = true;
        l16.syntax = s16;
        l16.getLanguageDetails();

        ProgrammingLanguage l17 = new ProgrammingLanguage();
        l17.langId = 117;
        l17.languageName = "Lua";
        l17.creator = "Roberto Ierusalimschy";
        Syntax s17 = new Syntax();
        s17.commentStyle = "--";
        s17.keywordForMain = "N/A";
        s17.requiresSemicolon = false;
        l17.syntax = s17;
        l17.getLanguageDetails();

        ProgrammingLanguage l18 = new ProgrammingLanguage();
        l18.langId = 118;
        l18.languageName = "R";
        l18.creator = "Ross Ihaka";
        Syntax s18 = new Syntax();
        s18.commentStyle = "#";
        s18.keywordForMain = "N/A";
        s18.requiresSemicolon = false;
        l18.syntax = s18;
        l18.getLanguageDetails();

        ProgrammingLanguage l19 = new ProgrammingLanguage();
        l19.langId = 119;
        l19.languageName = "Julia";
        l19.creator = "Jeff Bezanson";
        Syntax s19 = new Syntax();
        s19.commentStyle = "#";
        s19.keywordForMain = "N/A";
        s19.requiresSemicolon = false;
        l19.syntax = s19;
        l19.getLanguageDetails();

        ProgrammingLanguage l20 = new ProgrammingLanguage();
        l20.langId = 120;
        l20.languageName = "Fortran";
        l20.creator = "John Backus";
        Syntax s20 = new Syntax();
        s20.commentStyle = "!";
        s20.keywordForMain = "program";
        s20.requiresSemicolon = false;
        l20.syntax = s20;
        l20.getLanguageDetails();
    }
}