package com.kovorking.service;

import com.kovorking.repository.*;
import com.kovorking.entity.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public class CrudDemoService {

    private final GenreRepository genreRepo = new GenreRepository();
    private final EditionRepository editionRepo = new EditionRepository();
    private final MusicRecordRepository musicRecordRepo = new MusicRecordRepository();
    private final UserRepository userRepo = new UserRepository();
    private final CollectionRepository collectionRepo = new CollectionRepository();
    private final WishListRepository wishListRepo = new WishListRepository();
    private final OfferRepository offerRepo = new OfferRepository();

    public void demoCreate() {
        printHeader("CREATE — Создание записей");

        Genre genre = genreRepo.save(new Genre("Rock1"));
        System.out.printf("Создан жанр: id=%d, name='%s'%n", genre.getId(), genre.getName());

        Edition edition = editionRepo.save(new Edition(
                "Abbey Road",
                "UK",
                LocalDate.of(1969, 9, 26),
                "Apple Records"
        ));
        System.out.printf("Создано издание: id=%d, nameAlbum='%s', country='%s', date=%s, label='%s'%n",
                edition.getId(), edition.getNameAlbum(), edition.getCountry(), edition.getDate(), edition.getLabel());

        MusicRecord musicRecord = musicRecordRepo.save(new MusicRecord((short) 4, edition, genre));
        System.out.printf("Создана музыкальная запись: id=%d, state='%s', editionId=%d, genreId=%d%n",
                musicRecord.getId(), musicRecord.getState(),
                musicRecord.getEdition().getId(), musicRecord.getGenre().getId());

        UserPlatform user = userRepo.save(new UserPlatform("Ivanov", "Ivan", "Ivanovich",
                "ivan_rock", "ivan@mail.ru"));
        System.out.printf("Создан пользователь: id=%d, lastName='%s', firstName='%s', nickname='%s', email='%s'%n",
                user.getId(), user.getLastName(), user.getFirstName(), user.getNickname(), user.getEmail());

        WishList wishList = wishListRepo.save(new WishList(user, edition));
        System.out.printf("Добавлен в вишлист: id=%d, userId=%d, editionId=%d%n",
                wishList.getId(), wishList.getUser().getId(), wishList.getEdition().getId());

        printDivider();
    }

    public void demoRead() {
        printHeader("READ — Чтение данных");

        System.out.println("Все жанры:");
        List<Genre> genres = genreRepo.findAll();
        System.out.printf("     %-5s %-20s%n", "ID", "Название");
        System.out.println("     " + "─".repeat(27));
        for (Genre g : genres) {
            System.out.printf("     %-5d %-20s%n", g.getId(), g.getName());
        }

        System.out.println("\nВсе музыкальные записи:");
        List<MusicRecord> records = musicRecordRepo.findAll();
        System.out.printf("     %-5s %-20s %-20s %-30s%n", "ID", "Состояние", "Издание ID", "Жанр ID");
        System.out.println("     " + "─".repeat(77));
        for (MusicRecord mr : records) {
            System.out.printf("     %-5d %-20s %-20d %-30d%n",
                    mr.getId(), mr.getState(),
                    mr.getEdition().getId(), mr.getGenre().getId());
        }

        System.out.println("\nВсе коллекции:");
        List<Collection> collections = collectionRepo.findAll();
        System.out.printf("     %-5s %-20s %-20s%n", "ID", "MusicRecord ID", "User ID");
        System.out.println("     " + "─".repeat(47));
        for (Collection c : collections) {
            System.out.printf("     %-5d %-20d %-20d%n",
                    c.getId(), c.getMusicRecord().getId(), c.getUser().getId());
        }

        System.out.println("\nПоиск жанра по имени 'Rock':");
        genreRepo.findByName("Rock").ifPresentOrElse(
                g -> System.out.println("     " + g),
                () -> System.out.println("     Не найден")
        );

        System.out.println("\nПоиск пользователя по никнейму 'ivan_rock':");
        userRepo.findByNickname("ivan_rock").ifPresentOrElse(
                u -> System.out.println("     " + u),
                () -> System.out.println("     Не найден")
        );

        printDivider();
    }

    public void demoUpdate() {
        printHeader("UPDATE — Обновление данных");

        userRepo.findById(1).ifPresent(u -> {
            String oldNickname = u.getNickname();
            u.setNickname("ivan_updated");
            UserPlatform updated = userRepo.update(u);
            System.out.printf("Обновлён никнейм id=1: '%s' → '%s'%n", oldNickname, updated.getNickname());
            // Возвращаем обратно
            updated.setNickname(oldNickname);
            userRepo.update(updated);
        });

        editionRepo.findById(1).ifPresent(e -> {
            String oldLabel = e.getLabel();
            e.setLabel("Updated Label");
            Edition updated = editionRepo.update(e);
            System.out.printf("Обновлён лейбл издания id=1: '%s' → '%s'%n", oldLabel, updated.getLabel());
            // Возвращаем обратно
            updated.setLabel(oldLabel);
            editionRepo.update(updated);
        });

        offerRepo.findById(1).ifPresent(o -> {
            BigDecimal oldPrice = o.getPrice();
            o.setPrice(BigDecimal.valueOf(2000.00));
            Offer updated = offerRepo.update(o);
            System.out.printf("Обновлена цена предложения id=1: %.2f → %.2f%n", oldPrice, updated.getPrice());
            // Возвращаем обратно
            updated.setPrice(oldPrice);
            offerRepo.update(updated);
        });

        printDivider();
    }

    public void demoDelete() {
        printHeader("DELETE — Удаление данных");

        Genre tempGenre = genreRepo.save(new Genre("TempGenre"));
        System.out.printf("Создан временный жанр: id=%d%n", tempGenre.getId());

        UserPlatform tempUser = userRepo.save(new UserPlatform(
                "Tempov", "Temporary", null, "temp_user", "temp@delete.ru"
        ));
        System.out.printf("Создан временный пользователь: id=%d%n", tempUser.getId());

        boolean deletedGenre = genreRepo.deleteById(tempGenre.getId());
        System.out.printf("Удалён жанр id=%d (успех=%b)%n", tempGenre.getId(), deletedGenre);

        boolean deletedUser = userRepo.deleteById(tempUser.getId());
        System.out.printf("Удалён пользователь id=%d (успех=%b)%n", tempUser.getId(), deletedUser);

        boolean notFound = userRepo.deleteById(99999);
        System.out.printf("Удаление несуществующего id=99999 (успех=%b)%n", notFound);

        printDivider();
    }

    public void demoTransaction() {
        printHeader("TRANSACTION — Добавление в коллекцию с проверкой");

        System.out.println("Попытка добавить запись в коллекцию: user_id=1, music_record_id=1");
        try {
            int collectionId = collectionRepo.addToCollection(1, 1);
            System.out.printf("Запись добавлена в коллекцию! id=%d%n", collectionId);

            System.out.println("\nПовторная попытка добавить ту же запись...");
            try {
                collectionRepo.addToCollection(1, 1);
            } catch (IllegalStateException e) {
                System.out.printf("Ожидаемая ошибка: %s%n", e.getMessage());
            }
            collectionRepo.deleteById(collectionId);
            System.out.printf("Удалена запись из коллекции id=%d%n", collectionId);
        } catch (Exception e) {
            System.out.printf("Ошибка: %s%n", e.getMessage());
        }

        printDivider();
    }

    public void runAll() {
        demoRead();
        demoCreate();
        demoUpdate();
        demoDelete();
        demoTransaction();
    }


    public static void printHeader(String title) {
        System.out.println();
        System.out.println("╔" + "═".repeat(title.length() + 4) + "╗");
        System.out.println("║  " + title + "  ║");
        System.out.println("╚" + "═".repeat(title.length() + 4) + "╝");
    }

    public static void printDivider() {
        System.out.println("─".repeat(80));
    }
}
