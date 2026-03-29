class CricBuz {
    private String teamNames[] = new String[8];
    int index;

    public boolean addTeamName(String name) {
        boolean isTeamAdded = false;

        if (name != null && !name.isEmpty()) {
            teamNames[index++] = name;
            isTeamAdded = true;
        } else {
            System.out.println("Enter valid team Name");
        }

        return isTeamAdded;
    }

    public void getTeamNames() {
        for (String team : teamNames) {
            if (team != null) {
                System.out.println(team);
            }
        }
    }

    public String getTeamByIndex(int index) {
        String team = null;

        if (index < teamNames.length) {
            team = teamNames[index];
        } else {
            System.out.println("Invalid index: " + index);
        }

        return team;
    }

    public int getIndexByTeam(String name) {
        int indexValue = 0;

        for (String team : teamNames) {
            if (name != null && !name.isEmpty()) {
                if (name != team) {
                    indexValue++;
                } else {
                    break;
                }
            } else {
                System.out.println("Invalid team name: " + name);
            }
        }

        return indexValue;
    }

    public boolean updateTeam(String existingTeam, String updatedTeam) {
        boolean isUpdated = false;

        for (int i = 0; i < teamNames.length; i++) {
            if (updatedTeam != null && !updatedTeam.isEmpty()) {
                if (teamNames[i] == existingTeam) {
                    teamNames[i] = updatedTeam;
                    isUpdated = true;
                }
            } else {
                System.out.println("Enter valid updating team");
            }
        }

        if (!isUpdated) {
            System.out.println("Team not found in array");
        }

        return isUpdated;
    }

    public boolean deleteTeam(String teamToDelete) {
        boolean isDeleted = false;

        if (teamToDelete != null && !teamToDelete.isEmpty()) {
            for (int i = 0; i < index; i++) {
                if (teamNames[i] != null && teamNames[i].equals(teamToDelete)) {
                    for (int j = i; j < index - 1; j++) {
                        teamNames[j] = teamNames[j + 1];
                    }
                    teamNames[index - 1] = null;
                    index--;
                    isDeleted = true;
                    break;
                }
            }

            if (!isDeleted) {
                System.out.println("Team not found: " + teamToDelete);
            }

        } else {
            System.out.println("Invalid team: " + teamToDelete);
        }

        return isDeleted;
    }
}