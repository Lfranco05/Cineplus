package com.lfranco.cineplus.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "media_titles")
public class MediaTitle {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "media_title_id")
    private Long mediaTitleId;

    @NotNull
    @Size(min = 2, max = 150)
    @Column(name = "title_name", length = 150, nullable = false)
    private String titleName;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "title_type", length = 10, nullable = false)
    private TitleType titleType;

    @NotNull
    @Min(1900)
    @Max(2100)
    @Column(name = "release_year", nullable = false)
    private Integer releaseYear;

    @Size(max = 1000)
    @Column(length = 1000)
    private String synopsis;

    @DecimalMin("0.0")
    @DecimalMax("10.0")
    private Double averageRating;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    // Relación Many-to-Many con géneros
    @ManyToMany
    @JoinTable(
            name = "media_title_genres",
            joinColumns = @JoinColumn(name = "media_title_id"),
            inverseJoinColumns = @JoinColumn(name = "movie_genre_id"),
            uniqueConstraints = @UniqueConstraint(columnNames = {"media_title_id", "movie_genre_id"})
    )
    private List<MovieGenre> genres = new ArrayList<>();

    // Relación One-to-Many con archivos multimedia
    @OneToMany(mappedBy = "mediaTitle", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<MediaFile> mediaFiles = new ArrayList<>();

    @PrePersist
    public void prePersist() {
        createdAt = LocalDateTime.now();
    }

    // Getters y Setters
    public Long getMediaTitleId() { return mediaTitleId; }
    public void setMediaTitleId(Long mediaTitleId) { this.mediaTitleId = mediaTitleId; }

    public String getTitleName() { return titleName; }
    public void setTitleName(String titleName) { this.titleName = titleName; }

    public TitleType getTitleType() { return titleType; }
    public void setTitleType(TitleType titleType) { this.titleType = titleType; }

    public Integer getReleaseYear() { return releaseYear; }
    public void setReleaseYear(Integer releaseYear) { this.releaseYear = releaseYear; }

    public String getSynopsis() { return synopsis; }
    public void setSynopsis(String synopsis) { this.synopsis = synopsis; }

    public Double getAverageRating() { return averageRating; }
    public void setAverageRating(Double averageRating) { this.averageRating = averageRating; }

    public LocalDateTime getCreatedAt() { return createdAt; }

    public List<MovieGenre> getGenres() { return genres; }
    public void setGenres(List<MovieGenre> genres) { this.genres = genres; }

    public List<MediaFile> getMediaFiles() { return mediaFiles; }
    public void setMediaFiles(List<MediaFile> mediaFiles) { this.mediaFiles = mediaFiles; }
}