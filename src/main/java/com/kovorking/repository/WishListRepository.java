package com.kovorking.repository;

import com.kovorking.entity.WishList;
import com.kovorking.util.HibernateUtil;
import jakarta.persistence.EntityManager;

import java.util.List;
import java.util.Optional;

public class WishListRepository extends GenericRepository<WishList, Integer>{

    public WishListRepository() {
        super(WishList.class);
    }

    public List<WishList> findByUserId(Integer userId) {
        try (EntityManager em = HibernateUtil.createEntityManager()) {
            return em.createQuery("SELECT w FROM WishList w WHERE w.user.id = :userId", WishList.class)
                    .setParameter("userId", userId)
                    .getResultList();
        }
    }

    public List<WishList> findByEditionId(Integer editionId) {
        try (EntityManager em = HibernateUtil.createEntityManager()) {
            return em.createQuery("SELECT w FROM WishList w WHERE w.edition.id = :editionId", WishList.class)
                    .setParameter("editionId", editionId)
                    .getResultList();
        }
    }

    public Optional<WishList> findByUserIdAndEditionId(Integer userId, Integer editionId) {
        try (EntityManager em = HibernateUtil.createEntityManager()) {
            return em.createQuery("SELECT w FROM WishList w WHERE w.user.id = :userId AND w.edition.id = :editionId", WishList.class)
                    .setParameter("userId", userId)
                    .setParameter("editionId", editionId)
                    .getResultStream()
                    .findFirst();
        }
    }

    public boolean existsByUserIdAndEditionId(Integer userId, Integer editionId) {
        return findByUserIdAndEditionId(userId, editionId).isPresent();
    }
}
