package com.sochtech.movie_watch_list.movie.model;


public class Movie {

    private long id;
    private String title;
    private String description;
   /* private String release_date;
    private int runtime_minutes;
    private String genre;
    private int views;
    private String director;*/

    public Movie(long id, String title, String description /*String release_date, int runtime_minutes, String genre, int views, String director*/) {
        this.id = id;
        this.title = title;
        this.description = description;
        /*this.release_date = release_date;
        this.runtime_minutes = runtime_minutes;
        this.genre = genre;
        this.views = views;
        this.director = director;*/
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    /*public String getRelease_date() {
        return release_date;
    }

    public void setRelease_date(String release_date) {
        this.release_date = release_date;
    }

    public int getRuntime_minutes() {
        return runtime_minutes;
    }

    public void setRuntime_minutes(int runtime_minutes) {
        this.runtime_minutes = runtime_minutes;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public int getViews() {
        return views;
    }

    public void setViews(int views) {
        this.views = views;
    }

    public String getDirector() {
        return director;
    }

    public void setDirector(String director) {
        this.director = director;
    }*/
}
