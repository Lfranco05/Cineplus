package com.lfranco.cineplus.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "movie_genres", uniqueConstraints = {
        @UniqueConstraint(columnNames = "genre_name")
})
public class MovieGenre {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "movie_genre_id")
    private Long movieGenreId;

    @NotNull
    @Size(min = 3, max = 50)
    @Column(name = "genre_name", length = 50, nullable = false, unique = true)
    private String genreName;

    // Relación inversa con títulos
    @ManyToMany(mappedBy = "genres")
    private List<MediaTitle> titles = new ArrayList<>();

    // Getters y Setters
    public Long getMovieGenreId() { return movieGenreId; }
    public void setMovieGenreId(Long movieGenreId) { this.movieGenreId = movieGenreId; }

    public String getGenreName() { return genreName; }
    public void setGenreName(String genreName) { this.genreName = genreName; }

    public List<MediaTitle> getTitles() { return titles; }
    public void setTitles(List<MediaTitle> titles) { this.titles = titles; }
}