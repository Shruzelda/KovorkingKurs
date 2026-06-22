package com.kovorking.entity;

import jakarta.persistence.*;
import java.util.*;

@Entity
@Table(name = "users")
public class UserPlatform {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "last_name", length = 50, nullable = false)
    private String lastName;

    @Column(name = "first_name", length = 50, nullable = false)
    private String firstName;

    @Column(name = "patronymic", length = 50)
    private String patronymic;

    @Column(name = "nickname", length = 50, nullable = false, unique = true)
    private String nickname;

    @Column(name = "email", length = 100, nullable = false, unique = true)
    private String email;

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Collection> collections = new ArrayList<>();

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<WishList> wishLists = new ArrayList<>();

    protected UserPlatform() {}
    public UserPlatform(String lastName, String firstName, String nickname, String email) {
        this.lastName = lastName;
        this.firstName = firstName;
        this.nickname = nickname;
        this.email = email;
    }
    public UserPlatform(String lastName, String firstName, String patronymic, String nickname, String email) {
        this.lastName = lastName;
        this.firstName = firstName;
        this.nickname = nickname;
        this.email = email;
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }
    public String getPatronymic() { return patronymic; }
    public void setPatronymic(String patronymic) { this.patronymic = patronymic; }
    public String getNickname() { return nickname; }
    public void setNickname(String nickname) { this.nickname = nickname; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public List<Collection> getCollections() { return collections; }
    public void setCollections(List<Collection> collections) { this.collections = collections; }
    public List<WishList> getWishLists() { return wishLists; }
    public void setWishLists(List<WishList> wishLists) { this.wishLists = wishLists; }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof UserPlatform user)) return false;
        return Objects.equals(nickname, user.nickname) && Objects.equals(email, user.email);
    }
    @Override
    public int hashCode() {
        return Objects.hash(nickname, email);
    }

    @Override
    public String toString() {
        return String.format("User{id=%d, lastName='%s', firstName='%s', patronymic='%s', nickname='%s', email='%s'}",
                id, lastName, firstName, patronymic, nickname, email);
    }
}
