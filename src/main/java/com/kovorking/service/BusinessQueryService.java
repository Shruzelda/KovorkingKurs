package com.kovorking.service;

import com.kovorking.util.HibernateUtil;
import jakarta.persistence.EntityManager;

import java.math.BigDecimal;
import java.util.List;

public class BusinessQueryService {

    // 1. Топ-5 самых дорогих предложений
    public void top5MostExpensiveOffers() {
        printHeader("Топ-5 самых дорогих предложений");
        try (EntityManager em = HibernateUtil.createEntityManager()) {
            List<Object[]> results = em.createQuery("""
                    SELECT o.collection.user.nickname,
                           o.collection.musicRecord.edition.nameAlbum,
                           o.collection.musicRecord.genre.name,
                           o.price,
                           o.payment
                    FROM Offer o
                    WHERE o.price IS NOT NULL
                    ORDER BY o.price DESC
                    """, Object[].class)
                    .setMaxResults(5)
                    .getResultList();

            System.out.printf("     %-20s %-30s %-15s %-12s %-15s%n", "Продавец", "Альбом", "Жанр", "Цена", "Способ оплаты");
            System.out.println("     " + "─".repeat(94));
            for (Object[] row : results) {
                System.out.printf("     %-20s %-30s %-15s %-12.2f %-15s%n",
                        row[0], row[1], row[2], (BigDecimal) row[3], row[4]);
            }
        }
        printDivider();
    }

    // 2. Количество записей в коллекции по пользователям
    public void collectionSizeByUser() {
        printHeader("Количество записей в коллекции по пользователям");
        try (EntityManager em = HibernateUtil.createEntityManager()) {
            List<Object[]> results = em.createQuery("""
                    SELECT u.nickname,
                           u.email,
                           COUNT(c),
                           COUNT(DISTINCT c.musicRecord.genre)
                    FROM UserPlatform u
                    LEFT JOIN Collection c ON c.user = u
                    GROUP BY u.id, u.nickname, u.email
                    ORDER BY COUNT(c) DESC
                    """, Object[].class).getResultList();

            System.out.printf("     %-20s %-30s %-15s %-15s%n", "Пользователь", "Email", "Записей", "Жанров");
            System.out.println("     " + "─".repeat(82));
            for (Object[] row : results) {
                System.out.printf("     %-20s %-30s %-15d %-15d%n",
                        row[0], row[1], (long) row[2], (long) row[3]);
            }
        }
        printDivider();
    }

    // 3. Самые популярные жанры (по количеству в коллекциях)
    public void mostPopularGenres() {
        printHeader("Самые популярные жанры");
        try (EntityManager em = HibernateUtil.createEntityManager()) {
            List<Object[]> results = em.createQuery("""
                    SELECT g.name,
                           COUNT(c),
                           COUNT(DISTINCT c.user)
                    FROM Genre g
                    LEFT JOIN g.musicRecords mr
                    LEFT JOIN mr.collection c
                    GROUP BY g.id, g.name
                    ORDER BY COUNT(c) DESC
                    """, Object[].class).getResultList();

            System.out.printf("     %-25s %-15s %-20s%n", "Жанр", "В коллекциях", "Уникальных пользователей");
            System.out.println("     " + "─".repeat(62));
            for (Object[] row : results) {
                System.out.printf("     %-25s %-15d %-20d%n",
                        row[0], (long) row[1], (long) row[2]);
            }
        }
        printDivider();
    }

    // 4. Топ-5 пластинок, которые чаще всего добавляют в вишлист
    public void top5MostWishedRecords() {
        printHeader("Топ-5 пластинок в вишлистах");
        try (EntityManager em = HibernateUtil.createEntityManager()) {
            List<Object[]> results = em.createQuery("""
                    SELECT e.nameAlbum,
                           e.country,
                           e.label,
                           COUNT(w)
                    FROM WishList w
                    JOIN w.edition e
                    GROUP BY e.id, e.nameAlbum, e.country, e.label
                    ORDER BY COUNT(w) DESC
                    """, Object[].class)
                    .setMaxResults(5)
                    .getResultList();

            System.out.printf("     %-30s %-20s %-20s %-15s%n", "Альбом", "Страна", "Лейбл", "В вишлистах");
            System.out.println("     " + "─".repeat(87));
            for (Object[] row : results) {
                System.out.printf("     %-30s %-20s %-20s %-15d%n",
                        row[0], row[1], row[2], (long) row[3]);
            }
        }
        printDivider();
    }

    // 5. Статистика по странам
    public void countryStatistics() {
        printHeader("Статистика по странам");
        try (EntityManager em = HibernateUtil.createEntityManager()) {
            List<Object[]> results = em.createQuery("""
                    SELECT e.country,
                           COUNT(DISTINCT e.id),
                           COUNT(DISTINCT mr.id),
                           COUNT(c)
                    FROM Edition e
                    LEFT JOIN e.musicRecords mr
                    LEFT JOIN mr.collection c
                    GROUP BY e.country
                    ORDER BY COUNT(c) DESC
                    """, Object[].class).getResultList();

            System.out.printf("     %-25s %-20s %-20s %-20s%n", "Страна", "Всего альбомов", "Записей в продаже", "В коллекциях");
            System.out.println("     " + "─".repeat(87));
            for (Object[] row : results) {
                System.out.printf("     %-25s %-20d %-20d %-20d%n",
                        row[0], (long) row[1], (long) row[2], (long) row[3]);
            }
        }
        printDivider();
    }

    public void runAll(){
        top5MostExpensiveOffers();
        collectionSizeByUser();
        mostPopularGenres();
        top5MostWishedRecords();
        countryStatistics();
    }

    private void printHeader(String title) {
        System.out.println();
        System.out.println("╔" + "═".repeat(title.length() + 4) + "╗");
        System.out.println("║  " + title + "  ║");
        System.out.println("╚" + "═".repeat(title.length() + 4) + "╝");
    }

    private void printDivider() {
        System.out.println("─".repeat(80));
    }
}
