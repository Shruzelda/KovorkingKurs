package com.kovorking.entity;

import jakarta.persistence.*;

import java.util.Objects;

@Entity
public class Collection {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "music_record_id", nullable = false)
    private MusicRecord musicRecord;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private UserPlatform user;

    @OneToOne(mappedBy = "collection", cascade = CascadeType.ALL, orphanRemoval = true)
    private Offer offer;

    protected Collection() {}
    public Collection(MusicRecord musicRecord, UserPlatform user) {
        this.musicRecord = musicRecord;
        this.user = user;
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public MusicRecord getMusicRecord() { return musicRecord; }
    public void setMusicRecord(MusicRecord musicRecord) { this.musicRecord = musicRecord; }
    public UserPlatform getUser() { return user; }
    public void setUser(UserPlatform user) { this.user = user; }
    public Offer getOffer() { return offer; }
    public void setOffer(Offer offer) { this.offer = offer; }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Collection that)) return false;
        return Objects.equals(id, that.id);
    }
    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }

    @Override
    public String toString() {
        return String.format("Collection{id=%d, musicRecordId=%d, userId=%d}",
                id, musicRecord != null ? musicRecord.getId() : null, user != null ? user.getId() : null);
    }
}
