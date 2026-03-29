class Spotify {
    private String songNames[] = new String[15];
    int index;

    public boolean addSongs(String songName) {
        boolean isSongAdded = false;

        if (songName != null && !songName.isEmpty()) {
            songNames[index] = songName;
            index++;
            isSongAdded = true;
        } else {
            System.out.println("Entered song name is not valid");
        }

        return isSongAdded;
    }

    public void getSongs() {
        for (String songName : songNames) {
            if (songName != null) {
                System.out.println(songName);
            }
        }
    }

    public String getSongByIndex(int index) {
        String songName = null;

        if (index < songNames.length) {
            songName = songNames[index];
        } else {
            System.out.println("Invalid index: " + index);
        }

        return songName;
    }

    public int getIndexBySong(String songName) {
        int indexValue = 0;

        for (String song : songNames) {
            if (songName != null && !songName.isEmpty()) {
                if (songName != song) {
                    indexValue++;
                } else {
                    break;
                }
            } else {
                System.out.println("Invalid song name: " + songName);
            }
        }

        return indexValue;
    }

    public boolean updateSong(String existingSong, String updatedSong) {
        boolean isUpdated = false;

        for (int i = 0; i < songNames.length; i++) {
            if (updatedSong != null && !updatedSong.isEmpty()) {
                if (songNames[i] == existingSong) {
                    songNames[i] = updatedSong;
                    isUpdated = true;
                }
            } else {
                System.out.println("Enter valid updating song");
            }
        }

        if (!isUpdated) {
            System.out.println("Song not found in array");
        }

        return isUpdated;
    }

    public boolean deleteSong(String songToDelete) {
        boolean isDeleted = false;

        if (songToDelete != null && !songToDelete.isEmpty()) {
            for (int i = 0; i < index; i++) {
                if (songNames[i] != null && songNames[i].equals(songToDelete)) {
                    for (int j = i; j < index - 1; j++) {
                        songNames[j] = songNames[j + 1];
                    }
                    songNames[index - 1] = null;
                    index--;
                    isDeleted = true;
                    break;
                }
            }

            if (!isDeleted) {
                System.out.println("Song not found: " + songToDelete);
            }

        } else {
            System.out.println("Invalid song: " + songToDelete);
        }

        return isDeleted;
    }
}