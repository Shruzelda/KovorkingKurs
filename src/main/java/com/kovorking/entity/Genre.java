package com.kovorking.entity;

import jakarta.persistence.*;

import java.util.*;
import java.util.Objects;

@Entity
public class Genre {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "name", length = 50, nullable = false, unique = true)
    private String name;

    @OneToMany(mappedBy = "genre", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<MusicRecord> musicRecords = new ArrayList<>();

    protected Genre() {}
    public Genre(String name) {
        this.name = name;
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public List<MusicRecord> getMusicRecords() { return musicRecords; }
    public void setMusicRecords(List<MusicRecord> musicRecords) { this.musicRecords = musicRecords;}

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Genre genre)) return false;
        return Objects.equals(name, genre.name);
    }
    @Override
    public int hashCode() {
        return Objects.hashCode(name);
    }

    @Override
    public String toString() {
        return String.format("Genre{id=%d, '%s'}", id, name);
    }
}