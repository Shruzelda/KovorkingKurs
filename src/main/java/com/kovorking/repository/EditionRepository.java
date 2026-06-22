package com.kovorking.repository;

import com.kovorking.entity.Edition;
import com.kovorking.util.HibernateUtil;
import jakarta.persistence.EntityManager;

import java.time.LocalDate;
import java.util.List;

public class EditionRepository extends GenericRepository<Edition, Integer>{

    public EditionRepository() {
        super(Edition.class);
    }

    public List<Edition> findByLabel(String label) {
        try (EntityManager em = HibernateUtil.createEntityManager()) {
            return em.createQuery("SELECT e FROM Edition e WHERE e.label = :label", Edition.class)
                    .setParameter("label", label)
                    .getResultList();
        }
    }

    public List<Edition> findByDateAfter(LocalDate date) {
        try (EntityManager em = HibernateUtil.createEntityManager()) {
            return em.createQuery("SELECT e FROM Edition e WHERE e.date > :date", Edition.class)
                    .setParameter("date", date)
                    .getResultList();
        }
    }

    public List<Edition> findByDateBetween(LocalDate startDate, LocalDate endDate) {
        try (EntityManager em = HibernateUtil.createEntityManager()) {
            return em.createQuery("SELECT e FROM Edition e WHERE e.date BETWEEN :startDate AND :endDate", Edition.class)
                    .setParameter("startDate", startDate)
                    .setParameter("endDate", endDate)
                    .getResultList();
        }
    }
}
