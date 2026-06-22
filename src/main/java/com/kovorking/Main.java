package com.kovorking;

import com.kovorking.service.BusinessQueryService;
import com.kovorking.service.CrudDemoService;
import com.kovorking.util.DataSeeder;
import com.kovorking.util.HibernateUtil;

public class Main {

    public static void main(String[] args) {
        try {
            HibernateUtil.getEntityManagerFactory();
            DataSeeder.seed();
            System.out.println("Hibernate инициализирован, схема создана и заполнена\n");

            System.out.println("CRUD-операции через Hibernate");

            CrudDemoService crudDemo = new CrudDemoService();
            crudDemo.runAll();
            
            System.out.println("Примеры бизнес-запросов (JPQL)");

            BusinessQueryService queryService = new BusinessQueryService();
            queryService.runAll();

        } catch (Exception e) {
            System.err.println("Ошибка: " + e.getMessage());
            e.printStackTrace();
        } finally {
            HibernateUtil.close();
            System.out.println("\nHibernate закрыт. Готово.");
        }
    }
}
