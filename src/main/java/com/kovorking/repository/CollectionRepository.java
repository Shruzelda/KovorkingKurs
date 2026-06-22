package com.kovorking.repository;

import com.kovorking.entity.Collection;
import com.kovorking.entity.MusicRecord;
import com.kovorking.entity.UserPlatform;
import com.kovorking.util.HibernateUtil;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

import java.util.List;
import java.util.Optional;

public class CollectionRepository extends GenericRepository<Collection, Integer> {

    public CollectionRepository() {
        super(Collection.class);
    }

    public List<Collection> findByUserId(Integer userId) {
        try (EntityManager em = HibernateUtil.createEntityManager()) {
            return em.createQuery("SELECT c FROM Collection c WHERE c.user.id = :userId", Collection.class)
                    .setParameter("userId", userId)
                    .getResultList();
        }
    }

    public List<Collection> findByMusicRecordId(Integer musicRecordId) {
        try (EntityManager em = HibernateUtil.createEntityManager()) {
            return em.createQuery("SELECT c FROM Collection c WHERE c.musicRecord.id = :musicRecordId", Collection.class)
                    .setParameter("musicRecordId", musicRecordId)
                    .getResultList();
        }
    }

    public Optional<Collection> findByMusicRecordIdAndUserId(Integer musicRecordId, Integer userId) {
        try (EntityManager em = HibernateUtil.createEntityManager()) {
            return em.createQuery("SELECT c FROM Collection c WHERE c.musicRecord.id = :musicRecordId AND c.user.id = :userId", Collection.class)
                    .setParameter("musicRecordId", musicRecordId)
                    .setParameter("userId", userId)
                    .getResultStream()
                    .findFirst();
        }
    }

    public boolean existsByMusicRecordIdAndUserId(Integer musicRecordId, Integer userId) {
        return findByMusicRecordIdAndUserId(musicRecordId, userId).isPresent();
    }

    public int addToCollection(int userId, int musicRecordId) {
        EntityManager em = HibernateUtil.createEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();

            Long count = em.createQuery(
                            "SELECT COUNT(c) FROM Collection c WHERE c.musicRecord.id = :musicRecordId AND c.user.id = :userId",
                            Long.class)
                    .setParameter("musicRecordId", musicRecordId)
                    .setParameter("userId", userId)
                    .getSingleResult();

            if (count > 0) {
                tx.rollback();
                throw new IllegalStateException(
                        String.format("Music record %d already in collection for user %d", musicRecordId, userId)
                );
            }

            UserPlatform user = em.find(UserPlatform.class, userId);
            MusicRecord musicRecord = em.find(MusicRecord.class, musicRecordId);

            if (user == null) {
                tx.rollback();
                throw new IllegalArgumentException("User not found: " + userId);
            }
            if (musicRecord == null) {
                tx.rollback();
                throw new IllegalArgumentException("Music record not found: " + musicRecordId);
            }
            Collection collection = new Collection(musicRecord, user);
            em.persist(collection);
            tx.commit();
            return collection.getId();
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            throw e;
        } finally {
            em.close();
        }
    }
}
