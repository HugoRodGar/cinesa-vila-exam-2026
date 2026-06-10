package edu.iesam.features.movies.domain;

public class Movie {

    private String id;
    private String title;
    private String duration;
    private String genere;
    private String publicationYear;

    public Movie(String id, String title, String duration, String genere, String publicationYear) {
        this.id = id;
        this.title = title;
        this.duration = duration;
        this.genere = genere;
        this.publicationYear = publicationYear;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDuration() {
        return duration;
    }

    public void setDuration(String duration) {
        this.duration = duration;
    }

    public String getGenere() {
        return genere;
    }

    public void setGenere(String genere) {
        this.genere = genere;
    }

    public String getPublicationYear() {
        return publicationYear;
    }

    public void setPublicationYear(String publicationYear) {
        this.publicationYear = publicationYear;
    }

    @Override
    public String toString() {
        return "Movie{" + "id='" + id + ", title='" + title + ", duration='" + duration +", genere='" + genere +", publicationYear='" + publicationYear + '}';
    }
}
