class GithubExecutorMethod {
    public static void main(String[] args) {

        Repository repo = new Repository();
        repo.repoName = "AI-Project";
        repo.owner = "Navya";
        repo.language = "Java";
        repo.stars = 150;
        repo.forks = 30;
        repo.isPrivate = false;

        Github github = new Github();
        github.addRepository(repo);

        github.getRepository();
    }
}