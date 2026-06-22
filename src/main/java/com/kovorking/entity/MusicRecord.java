package com.kovorking.entity;

import jakarta.persistence.*;

import java.util.Objects;

@Entity
public class MusicRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "state", nullable = false)
    private Short state = 1;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "edition_id", nullable = false)
    private Edition edition;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "genre_id", nullable = false)
    private Genre genre;

    @OneToOne(mappedBy = "musicRecord", cascade = CascadeType.ALL, orphanRemoval = true)
    private Collection collection;

    protected MusicRecord() {}
    public MusicRecord(Short state, Edition edition, Genre genre) {
        this.state = state;
        this.edition = edition;
        this.genre = genre;
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public Short getState() { return state; }
    public void setState(Short state) { this.state = state; }
    public Edition getEdition() { return edition; }
    public void setEdition(Edition edition) { this.edition = edition; }
    public Genre getGenre() { return genre; }
    public void setGenre(Genre genre) { this.genre = genre; }
    public Collection getCollection() { return collection; }
    public void setCollection(Collection collection) { this.collection = collection; }

    public String getTypeState() {
        return switch (state) {
            case 1 -> "SS"; case 2 -> "M"; case 3 -> "MN"; case 4 -> "EX"; case 5 -> "VG";
            case 6 -> "G"; case 7 -> "F"; case 8 -> "P"; default -> "Unknown";
        };
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof MusicRecord that)) return false;
        return Objects.equals(id, that.id);
    }
    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
    @Override
    public String toString(){
        return String.format("MusicRecord{id=%d, state='%s'}", id, getTypeState());
    }
}
