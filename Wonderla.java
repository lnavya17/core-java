class Wonderla {
    private String waterGames[] = new String[20];
    int index;

    public boolean addGame(String game) {
        boolean isGameAdded = false;

        if (game != null && !game.isEmpty()) {
            waterGames[index] = game;
            index++;
            isGameAdded = true;
        } else {
            System.out.println("Enter valid game");
        }

        return isGameAdded;
    }

    public void getGames() {
        for (String game : waterGames) {
            if (game != null) {
                System.out.println(game);
            }
        }
    }

    public String getGameByIndex(int index) {
        String game = null;

        if (index < waterGames.length) {
            game = waterGames[index];
        } else {
            System.out.println("Invalid index: " + index);
        }

        return game;
    }

    public int getIndexByGame(String game) {
        int indexValue = 0;

        for (String g : waterGames) {
            if (game != null && !game.isEmpty()) {
                if (game != g) {
                    indexValue++;
                } else {
                    break;
                }
            } else {
                System.out.println("Invalid game: " + game);
            }
        }

        return indexValue;
    }

    public boolean updateGame(String existingGame, String updatedGame) {
        boolean isUpdated = false;

        for (int i = 0; i < waterGames.length; i++) {
            if (updatedGame != null && !updatedGame.isEmpty()) {
                if (waterGames[i] == existingGame) {
                    waterGames[i] = updatedGame;
                    isUpdated = true;
                }
            } else {
                System.out.println("Enter valid updating game");
            }
        }

        if (!isUpdated) {
            System.out.println("Game not found in array");
        }

        return isUpdated;
    }

    public boolean deleteGame(String gameToDelete) {
        boolean isDeleted = false;

        if (gameToDelete != null && !gameToDelete.isEmpty()) {
            for (int i = 0; i < index; i++) {
                if (waterGames[i] != null && waterGames[i].equals(gameToDelete)) {
                    for (int j = i; j < index - 1; j++) {
                        waterGames[j] = waterGames[j + 1];
                    }
                    waterGames[index - 1] = null;
                    index--;
                    isDeleted = true;
                    break;
                }
            }

            if (!isDeleted) {
                System.out.println("Game not found: " + gameToDelete);
            }

        } else {
            System.out.println("Invalid game: " + gameToDelete);
        }

        return isDeleted;
    }
}