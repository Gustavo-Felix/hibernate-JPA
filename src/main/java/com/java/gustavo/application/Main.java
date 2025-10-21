package com.java.gustavo.application;

import com.java.gustavo.entities.Pessoa;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public class Main {
    public static void main(String[] args) {

        EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("exemplo-jpa");
        EntityManager entityManager = entityManagerFactory.createEntityManager();

        Pessoa pessoa = entityManager.find(Pessoa.class, 2);

        entityManager.getTransaction().begin();

        entityManager.remove(pessoa);

        entityManager.getTransaction().commit();

        System.out.println("Done! ");

        entityManager.close();
        entityManagerFactory.close();
    }
}