package com.kovorking.repository;

import com.kovorking.entity.Offer;
import com.kovorking.util.HibernateUtil;
import jakarta.persistence.EntityManager;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public class OfferRepository extends GenericRepository<Offer, Integer>{

    public OfferRepository() {
        super(Offer.class);
    }

    public List<Offer> findByPayment(String payment) {
        try (EntityManager em = HibernateUtil.createEntityManager()) {
            return em.createQuery("SELECT o FROM Offer o WHERE o.payment = :payment", Offer.class)
                    .setParameter("payment", payment)
                    .getResultList();
        }
    }

    public List<Offer> findByPriceLessThan(BigDecimal price) {
        try (EntityManager em = HibernateUtil.createEntityManager()) {
            return em.createQuery("SELECT o FROM Offer o WHERE o.price < :price", Offer.class)
                    .setParameter("price", price)
                    .getResultList();
        }
    }

    public List<Offer> findByPriceGreaterThan(BigDecimal price) {
        try (EntityManager em = HibernateUtil.createEntityManager()) {
            return em.createQuery("SELECT o FROM Offer o WHERE o.price > :price", Offer.class)
                    .setParameter("price", price)
                    .getResultList();
        }
    }

    public List<Offer> findByPriceBetween(BigDecimal minPrice, BigDecimal maxPrice) {
        try (EntityManager em = HibernateUtil.createEntityManager()) {
            return em.createQuery("SELECT o FROM Offer o WHERE o.price BETWEEN :minPrice AND :maxPrice", Offer.class)
                    .setParameter("minPrice", minPrice)
                    .setParameter("maxPrice", maxPrice)
                    .getResultList();
        }
    }

    public Optional<Offer> findByCollectionId(Integer collectionId) {
        try (EntityManager em = HibernateUtil.createEntityManager()) {
            return em.createQuery("SELECT o FROM Offer o WHERE o.collection.id = :collectionId", Offer.class)
                    .setParameter("collectionId", collectionId)
                    .getResultStream()
                    .findFirst();
        }
    }
}
