package com.kovorking.repository;

import com.kovorking.entity.UserPlatform;
import com.kovorking.util.HibernateUtil;
import jakarta.persistence.EntityManager;

import java.util.Optional;

public class UserRepository extends GenericRepository<UserPlatform, Integer> {

    public UserRepository() {
        super(UserPlatform.class);
    }

    public Optional<UserPlatform> findByNickname(String nickname) {
        try (EntityManager em = HibernateUtil.createEntityManager()) {
            return em.createQuery("SELECT u FROM UserPlatform u WHERE u.nickname = :nickname", UserPlatform.class)
                    .setParameter("nickname", nickname)
                    .getResultStream()
                    .findFirst();
        }
    }

    public Optional<UserPlatform> findByEmail(String email) {
        try (EntityManager em = HibernateUtil.createEntityManager()) {
            return em.createQuery("SELECT u FROM User u WHERE u.email = :email", UserPlatform.class)
                    .setParameter("email", email)
                    .getResultStream()
                    .findFirst();
        }
    }

    public Optional<UserPlatform> findByFullName(String lastName, String firstName) {
        try (EntityManager em = HibernateUtil.createEntityManager()) {
            return em.createQuery("SELECT u FROM User u WHERE u.lastName = :lastName AND u.firstName = :firstName", UserPlatform.class)
                    .setParameter("lastName", lastName)
                    .setParameter("firstName", firstName)
                    .getResultStream()
                    .findFirst();
        }
    }
}
