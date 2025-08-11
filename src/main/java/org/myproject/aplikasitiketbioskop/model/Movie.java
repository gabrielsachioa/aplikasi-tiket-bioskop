package org.myproject.aplikasitiketbioskop.model;

public class Movie {
    private int id;
    private String title;
    private String genre;
    private int durationMinutes;
    private String rating;
    private String synopsis;
    private boolean isNowPlaying;

    public Movie(int id, String title, String genre, int durationMinutes, String rating, String synopsis, boolean isNowPlaying) {
        this.id = id;
        this.title = title;
        this.genre = genre;
        this.durationMinutes = durationMinutes;
        this.rating = rating;
        this.synopsis = synopsis;
        this.isNowPlaying = isNowPlaying;
    }

    public Movie(String title, String genre, int durationMinutes, String rating, String synopsis, boolean isNowPlaying) {
        this.title = title;
        this.genre = genre;
        this.durationMinutes = durationMinutes;
        this.rating = rating;
        this.synopsis = synopsis;
        this.isNowPlaying = isNowPlaying;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public void setDurationMinutes(int durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    public String getRating() {
        return rating;
    }

    public void setRating(String rating) {
        this.rating = rating;
    }

    public String getSynopsis() {
        return synopsis;
    }

    public void setSynopsis(String synopsis) {
        this.synopsis = synopsis;
    }

    public boolean isNowPlaying() {
        return isNowPlaying;
    }

    public void setNowPlaying(boolean nowPlaying) {
        isNowPlaying = nowPlaying;
    }

    
}
