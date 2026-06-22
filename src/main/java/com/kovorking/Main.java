package com.kovorking;

import com.kovorking.service.BusinessQueryService;
import com.kovorking.service.CrudDemoService;
import com.kovorking.util.DataSeeder;
import com.kovorking.util.HibernateUtil;

import java.util.Scanner;

public class Main {

    public static Scanner scanner = new Scanner(System.in);
    public static void main(String[] args) {
        try {
            HibernateUtil.getEntityManagerFactory();
            DataSeeder.seed();
            System.out.println("Hibernate инициализирован, схема создана и заполнена\n");

            System.out.println("[1] CRUD [2] запросы [3] всё [0] выход");
            String input = scanner.nextLine();
            boolean running = true;
            while (running){
                switch (input) {
                    case "1" -> runCrud();
                    case "2" -> runBusinessMenu();
                    case "3" -> runAll();
                    case "0" -> running = false;
                    default  -> System.out.println("Неверный выбор.");
                }
                System.out.println("[1] CRUD [2] запросы [3] всё [0] выход");
                input = scanner.nextLine();
            }

        } catch (Exception e) {
            System.err.println("Ошибка: " + e.getMessage());
            e.printStackTrace();
        } finally {
            HibernateUtil.close();
            System.out.println("\nHibernate закрыт. Готово.");
        }
    }

    public static void runCrud(){
        System.out.println("CRUD-операции через Hibernate");
        CrudDemoService crudDemo = new CrudDemoService();
        while (true) {
            System.out.print("""
                    [1] Create  [2] Read  [3] Update  [4] Delete
                    [5] Транзакция  [6] Всё  [0] Назад
                    > """);

            switch (scanner.nextLine().trim()) {
                case "1" -> crudDemo.demoCreate();
                case "2" -> crudDemo.demoRead();
                case "3" -> crudDemo.demoUpdate();
                case "4" -> crudDemo.demoDelete();
                case "5" -> crudDemo.demoTransaction();
                case "6" -> crudDemo.runAll();
                case "0" -> { return; }
                default  -> System.out.println("Неверный выбор.");
            }
        }
    }
    public static void runBusinessMenu(){
        System.out.println("Примеры бизнес-запросов (JPQL)");

        BusinessQueryService queryService = new BusinessQueryService();
        while (true) {
            System.out.print("""
                    [1] топ дорогих предложений  [2] количество записей в коллекции  
                    [3] популярные жанры  [4] популярные пластинки
                    [5] статистика стран  [6] Всё  [0] Назад
                    > """);

            switch (scanner.nextLine().trim()) {
                case "1" -> queryService.top5MostExpensiveOffers();
                case "2" -> queryService.collectionSizeByUser();
                case "3" -> queryService.mostPopularGenres();
                case "4" -> queryService.top5MostWishedRecords();
                case "5" -> queryService.countryStatistics();
                case "6" -> queryService.runAll();
                case "0" -> { return; }
                default  -> System.out.println("Неверный выбор.");
            }
        }
    }
    public static void runAll(){
        System.out.println("CRUD-операции через Hibernate");

        CrudDemoService crudDemo = new CrudDemoService();
        crudDemo.runAll();

        System.out.println("Примеры бизнес-запросов (JPQL)");

        BusinessQueryService queryService = new BusinessQueryService();
        queryService.runAll();
    }
}
