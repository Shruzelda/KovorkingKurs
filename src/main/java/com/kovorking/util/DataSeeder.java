package com.kovorking.util;

import com.kovorking.entity.*;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public final class DataSeeder {

    private static final Logger log = LoggerFactory.getLogger(DataSeeder.class);

    private DataSeeder() {}

    public static void seed() {
        EntityManager em = HibernateUtil.createEntityManager();
        EntityTransaction tx = em.getTransaction();

        try {
            tx.begin();

            Long usersCount = em.createQuery("SELECT COUNT(u) FROM UserPlatform u", Long.class)
                    .getSingleResult();
            if (usersCount > 0) {
                tx.commit();
                log.info("Начальные данные уже есть, заполнение пропущено");
                return;
            }

            Genre rock = new Genre("Rock");
            Genre jazz = new Genre("Jazz");
            Genre classical = new Genre("Classical");
            Genre electronic = new Genre("Electronic");
            Genre hipHop = new Genre("Hip Hop");
            Genre pop = new Genre("Pop");
            Genre blues = new Genre("Blues");
            Genre metal = new Genre("Metal");
            List.of(rock, jazz, classical, electronic, hipHop, pop, blues, metal).forEach(em::persist);

            Edition abbeyRoad = new Edition("Abbey Road", "UK", LocalDate.of(1969, 9, 26), "Apple Records");
            Edition kindOfBlue = new Edition("Kind of Blue", "USA", LocalDate.of(1959, 8, 17), "Columbia Records");
            Edition fourSeasons = new Edition("The Four Seasons", "Italy", LocalDate.of(1725, 1, 1), "Classical Records");
            Edition randomAccess = new Edition("Random Access Memories", "France", LocalDate.of(2013, 5, 17), "Columbia Records");
            Edition illmatic = new Edition("Illmatic", "USA", LocalDate.of(1994, 4, 19), "Columbia Records");
            Edition thriller = new Edition("Thriller", "USA", LocalDate.of(1982, 11, 30), "Epic Records");
            Edition blueTrain = new Edition("Blue Train", "USA", LocalDate.of(1958, 2, 4), "Blue Note Records");
            Edition masterPuppets = new Edition("Master of Puppets", "USA", LocalDate.of(1986, 3, 3), "Elektra Records");
            List.of(abbeyRoad, kindOfBlue, fourSeasons, randomAccess, illmatic, thriller, blueTrain, masterPuppets)
                    .forEach(em::persist);

            UserPlatform user1 = new UserPlatform("Ivanov", "Ivan", "Ivanovich", "ivan_rock123", "ivan123@mail.ru");
            UserPlatform user2 = new UserPlatform("Petrov", "Petr", "Petrovich", "petr_jazz", "petr@mail.ru");
            UserPlatform user3 = new UserPlatform("Sidorova", "Anna", "Sergeevna", "anna_classic", "anna@mail.ru");
            UserPlatform user4 = new UserPlatform("Smirnov", "Alexey", null, "alex_elec", "alex@mail.ru");
            UserPlatform user5 = new UserPlatform("Kuznetsova", "Maria", "Ivanovna", "maria_hiphop", "maria@mail.ru");
            UserPlatform user6 = new UserPlatform("Popov", "Dmitry", "Viktorovich", "dmitry_pop", "dmitry@mail.ru");
            UserPlatform user7 = new UserPlatform("Volkova", "Elena", "Andreevna", "elena_blues", "elena@mail.ru");
            UserPlatform user8 = new UserPlatform("Mikhailov", "Sergey", null, "sergey_metal", "sergey@mail.ru");
            List.of(user1, user2, user3, user4, user5, user6, user7, user8).forEach(em::persist);

            em.flush();

            MusicRecord mr1 = new MusicRecord((short) 4, abbeyRoad, rock);
            MusicRecord mr2 = new MusicRecord((short) 6, kindOfBlue, jazz);
            MusicRecord mr3 = new MusicRecord((short) 2, fourSeasons, classical);
            MusicRecord mr4 = new MusicRecord((short) 5, randomAccess, electronic);
            MusicRecord mr5 = new MusicRecord((short) 1, illmatic, hipHop);
            List.of(mr1, mr2, mr3, mr4, mr5).forEach(em::persist);

            Collection collection1 = new Collection(mr1, user1);
            Collection collection2 = new Collection(mr2, user2);
            Collection collection3 = new Collection(mr3, user3);
            Collection collection4 = new Collection(mr4, user4);
            Collection collection5 = new Collection(mr5, user5);
            List.of(collection1, collection2, collection3, collection4, collection5).forEach(em::persist);

            WishList wishList1 = new WishList(user1, thriller);
            WishList wishList2 = new WishList(user2, blueTrain);
            WishList wishList3 = new WishList(user3, masterPuppets);
            WishList wishList4 = new WishList(user6, abbeyRoad);
            WishList wishList5 = new WishList(user7, kindOfBlue);
            List.of(wishList1, wishList2, wishList3, wishList4, wishList5).forEach(em::persist);

            Offer offer1 = new Offer(collection1, (short) 2, BigDecimal.valueOf(1500.00));
            Offer offer2 = new Offer(collection2, (short) 1);
            Offer offer3 = new Offer(collection3, (short) 2, BigDecimal.valueOf(3500.00));
            Offer offer4 = new Offer(collection4, (short) 1);
            Offer offer5 = new Offer(collection5, (short) 2, BigDecimal.valueOf(1800.00));
            List.of(offer1, offer2, offer3, offer4, offer5).forEach(em::persist);

            tx.commit();
            log.info("Начальные данные добавлены");
        } catch (Exception e) {
            if (tx.isActive()) {
                tx.rollback();
            }
            log.error("Ошибка при заполнении начальных данных", e);
            throw e;
        } finally {
            em.close();
        }
    }
}
