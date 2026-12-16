

import minimusicstreamingservice.*;

public class Song {

    private String id;
    private String title;
    private String artist;
    private String album;
    private String genre;
    private int durationSeconds;
    private int playCount;

    public Song(String id, String title, String artist, String album, int durationSeconds, String genre) {
        this(id, title, artist, album, durationSeconds, genre, 0);
    }

    public Song(String id, String title, String artist, String album, int durationSeconds, String genre, int playCount) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("Song ID cannot be null or empty.");
        }
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Song title cannot be null or empty.");
        }
        if (artist == null || artist.trim().isEmpty()) {
            throw new IllegalArgumentException("Song artist cannot be null or empty.");
        }
        if (genre == null || genre.trim().isEmpty()) {
            throw new IllegalArgumentException("Song genre cannot be null or empty.");
        }
        if (durationSeconds <= 0) {
            throw new IllegalArgumentException("Song duration must be greater than zero.");
        }
        if (playCount < 0) {
            throw new IllegalArgumentException("Play count cannot be negative.");
        }

        this.id = id.trim();
        this.title = title.trim();
        this.artist = artist.trim();
        this.album = (album == null) ? "" : album.trim();
        this.durationSeconds = durationSeconds;
        this.genre = genre.trim();
        this.playCount = playCount;
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getArtist() {
        return artist;
    }

    public String getAlbum() {
        return album;
    }

    public String getGenre() {
        return genre;
    }

    public int getDurationSeconds() {
        return durationSeconds;
    }

    public int getPlayCount() {
        return playCount;
    }

    public void updateInfo(String title, String artist, String album, int durationSeconds, String genre) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Song title cannot be null or empty.");
        }
        if (artist == null || artist.trim().isEmpty()) {
            throw new IllegalArgumentException("Song artist cannot be null or empty.");
        }
        if (genre == null || genre.trim().isEmpty()) {
            throw new IllegalArgumentException("Song genre cannot be null or empty.");
        }
        if (durationSeconds <= 0) {
            throw new IllegalArgumentException("Duration must be greater than 0.");
        }

        this.title = title.trim();
        this.artist = artist.trim();
        this.album = (album == null) ? "" : album.trim();
        this.durationSeconds = durationSeconds;
        this.genre = genre.trim();
    }
    
    public void incrementPlayCount(){
        playCount++;
    }
    
    public void setPlayCount(int playCount){
        if(playCount < 0){
            throw new IllegalArgumentException("Play count can not be negative.");
        }
        else{
            this.playCount = playCount;
        }
    }
    
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof Song)) {
            return false;
        }
        Song other = (Song) obj;
        return this.id.equals(other.id);
    }

    @Override
    public int hashCode() {
        return this.id.hashCode();
    }

    @Override
    public String toString() {
        return "[" + id + "] " + title + " - " + artist
                + " (" + album + ", " + genre + ", " + durationSeconds + "s, Plays: " + playCount + ")";
    }
}

