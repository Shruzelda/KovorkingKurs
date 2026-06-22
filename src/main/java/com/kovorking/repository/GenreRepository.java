package com.kovorking.repository;

import com.kovorking.entity.Genre;
import com.kovorking.util.HibernateUtil;
import jakarta.persistence.EntityManager;

import java.util.Optional;

public class GenreRepository extends GenericRepository<Genre, Integer>{

    public GenreRepository() {
        super(Genre.class);
    }

    public Optional<Genre> findByName(String name) {
        try (EntityManager em = HibernateUtil.createEntityManager()) {
            return em.createQuery("SELECT g FROM Genre g WHERE g.name = :name", Genre.class)
                    .setParameter("name", name)
                    .getResultStream()
                    .findFirst();
        }
    }
}
