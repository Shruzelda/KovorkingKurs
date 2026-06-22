package com.kovorking.entity;

import jakarta.persistence.*;

import java.util.*;
import java.time.LocalDate;

@Entity
public class Edition {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "name_album", length = 100, nullable = false)
    private String nameAlbum;

    @Column(name = "country", length = 70, nullable = false)
    private String country;

    @Column(name = "date", nullable = false)
    private LocalDate date;

    @Column(name = "peculiarities", columnDefinition = "TEXT")
    private String peculiarities;

    @Column(name = "label", length = 50, nullable = false)
    private String label;

    @OneToMany(mappedBy = "edition", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<MusicRecord> musicRecords = new ArrayList<>();

    @OneToMany(mappedBy = "edition", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<WishList> wishLists = new ArrayList<>();

    protected Edition() {}
    public Edition(String nameAlbum, String country, LocalDate date, String label) {
        this.nameAlbum = nameAlbum;
        this.country = country;
        this.date = date;
        this.label = label;
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getNameAlbum() { return nameAlbum; }
    public void setNameAlbum(String nameAlbum) { this.nameAlbum = nameAlbum; }
    public String getCountry() { return country; }
    public void setCountry(String country) { this.country = country; }
    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }
    public String getPeculiarities() { return peculiarities; }
    public void setPeculiarities(String peculiarities) { this.peculiarities = peculiarities; }
    public String getLabel() { return label; }
    public void setLabel(String label) { this.label = label; }
    public List<MusicRecord> getMusicRecords() { return musicRecords; }
    public void setMusicRecords(List<MusicRecord> musicRecords) { this.musicRecords = musicRecords; }
    public List<WishList> getWishLists() { return wishLists; }
    public void setWishLists(List<WishList> wishLists) { this.wishLists = wishLists; }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Edition edition)) return false;
        return Objects.equals(nameAlbum, edition.nameAlbum);
    }
    @Override
    public int hashCode() {
        return Objects.hashCode(nameAlbum);
    }
    @Override
    public String toString(){
        return String.format("Edition{id=%d, nameAlbum='%s', country='%s', date=%s, label='%s'}",
                id, nameAlbum, country, date, label);
    }
}
