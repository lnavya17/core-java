class SpotifyExecutor {
    public static void main(String[] spot) {

        Spotify spotify = new Spotify();

        spotify.addSongs("Dwapara");
        spotify.addSongs("Tabaahi");
        spotify.addSongs("Singara Siriye");
        spotify.addSongs("Muddu Magale");
        spotify.addSongs("Varaha Roopam");
        spotify.addSongs("Hithalaka Karibyada Maava");
        spotify.addSongs("Nanage Neenu");
        spotify.addSongs("Pasandaagavne");
        spotify.addSongs("Kavithe Kavithe");
        spotify.addSongs("Jagave Neenu Gelathiye");
        spotify.addSongs("Kadalanu");
        spotify.addSongs("Namo Re");
        spotify.addSongs("Marali Manasaagide");
        spotify.addSongs("Hey Gagana");
        spotify.addSongs("Soul Of Dia");

        System.out.println("All Songs:");
        spotify.getSongs();

        int i = 5;
        String song = spotify.getSongByIndex(i);
        System.out.println("Song at index " + i + " is: " + song);

        String name = "Kavithe Kavithe";
        int index = spotify.getIndexBySong(name);
        System.out.println("Index of " + name + " is: " + index);

        System.out.println("Updating song...");
        boolean isUpdated = spotify.updateSong("Kavithe Kavithe", "Kavithe Kavithe Remix");
        System.out.println("Is updated: " + isUpdated);

        System.out.println("After Update:");
        spotify.getSongs();

        System.out.println("Deleting song...");
        boolean isDeleted = spotify.deleteSong("Tabaahi");
        System.out.println("Is deleted: " + isDeleted);

        System.out.println("After Deletion:");
        spotify.getSongs();
    }
}