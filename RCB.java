class RCB {
    private String playerNames[] = new String[15];
    int index;

    public boolean addPlayer(String player) {
        boolean isAdded = false;

        if (player != null && !player.isEmpty()) {
            playerNames[index++] = player;
            isAdded = true;
        } else {
            System.out.println("Enter valid name");
        }

        return isAdded;
    }

    public void getPlayers() {
        for (String p : playerNames) {
            if (p != null) {
                System.out.println(p);
            }
        }
    }

    public String getPlayerByIndex(int index) {
        String player = null;

        if (index < playerNames.length) {
            player = playerNames[index];
        } else {
            System.out.println("Invalid index: " + index);
        }

        return player;
    }

    public int getIndexByPlayer(String player) {
        int indexValue = 0;

        for (String p : playerNames) {
            if (player != null && !player.isEmpty()) {
                if (player != p) {
                    indexValue++;
                } else {
                    break;
                }
            } else {
                System.out.println("Invalid player: " + player);
            }
        }

        return indexValue;
    }

    public boolean updatePlayer(String existingPlayer, String updatedPlayer) {
        boolean isUpdated = false;

        for (int i = 0; i < playerNames.length; i++) {
            if (updatedPlayer != null && !updatedPlayer.isEmpty()) {
                if (playerNames[i] == existingPlayer) {
                    playerNames[i] = updatedPlayer;
                    isUpdated = true;
                }
            } else {
                System.out.println("Enter valid updating player");
            }
        }

        if (!isUpdated) {
            System.out.println("Player not found in array");
        }

        return isUpdated;
    }

    public boolean deletePlayer(String playerToDelete) {
        boolean isDeleted = false;

        if (playerToDelete != null && !playerToDelete.isEmpty()) {
            for (int i = 0; i < index; i++) {
                if (playerNames[i] != null && playerNames[i].equals(playerToDelete)) {
                    for (int j = i; j < index - 1; j++) {
                        playerNames[j] = playerNames[j + 1];
                    }
                    playerNames[index - 1] = null;
                    index--;
                    isDeleted = true;
                    break;
                }
            }

            if (!isDeleted) {
                System.out.println("Player not found: " + playerToDelete);
            }

        } else {
            System.out.println("Invalid player: " + playerToDelete);
        }

        return isDeleted;
    }
}