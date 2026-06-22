package com.kovorking.repository;

import com.kovorking.entity.MusicRecord;
import com.kovorking.util.HibernateUtil;
import jakarta.persistence.EntityManager;

import java.util.List;

public class MusicRecordRepository extends GenericRepository<MusicRecord, Integer>{

    public MusicRecordRepository() {
        super(MusicRecord.class);
    }

    public List<MusicRecord> findByEditionId(Integer editionId) {
        try (EntityManager em = HibernateUtil.createEntityManager()) {
            return em.createQuery("SELECT mr FROM MusicRecord mr WHERE mr.edition.id = :editionId", MusicRecord.class)
                    .setParameter("editionId", editionId)
                    .getResultList();
        }
    }

    public List<MusicRecord> findByGenreId(Integer genreId) {
        try (EntityManager em = HibernateUtil.createEntityManager()) {
            return em.createQuery("SELECT mr FROM MusicRecord mr WHERE mr.genre.id = :genreId", MusicRecord.class)
                    .setParameter("genreId", genreId)
                    .getResultList();
        }
    }

    public List<MusicRecord> findByState(String state) {
        try (EntityManager em = HibernateUtil.createEntityManager()) {
            return em.createQuery("SELECT mr FROM MusicRecord mr WHERE mr.state = :state", MusicRecord.class)
                    .setParameter("state", state)
                    .getResultList();
        }
    }

    public List<MusicRecord> findByEditionAndGenre(Integer editionId, Integer genreId) {
        try (EntityManager em = HibernateUtil.createEntityManager()) {
            return em.createQuery("SELECT mr FROM MusicRecord mr WHERE mr.edition.id = :editionId AND mr.genre.id = :genreId", MusicRecord.class)
                    .setParameter("editionId", editionId)
                    .setParameter("genreId", genreId)
                    .getResultList();
        }
    }
}
