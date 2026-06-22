package com.kovorking.entity;

import jakarta.persistence.*;

import java.util.Objects;

@Entity
public class WishList {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private UserPlatform user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "edition_id", nullable = false)
    private Edition edition;

    protected WishList() {}
    public WishList(UserPlatform user, Edition edition) {
        this.user = user;
        this.edition = edition;
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public UserPlatform getUser() { return user; }
    public void setUser(UserPlatform user) { this.user = user; }
    public Edition getEdition() { return edition; }
    public void setEdition(Edition edition) { this.edition = edition; }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof WishList wishList)) return false;
        return Objects.equals(id, wishList.id);
    }
    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
    @Override
    public String toString() {
        return String.format("WishList{id=%d, userId=%d, editionId=%d}",
                id, user != null ? user.getId() : null, edition != null ? edition.getId() : null);
    }
}
