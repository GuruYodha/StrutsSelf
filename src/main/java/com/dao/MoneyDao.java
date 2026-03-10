package com.dao;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import com.model.Money;

public class MoneyDao {
	

	    private static EntityManagerFactory emf =
	            Persistence.createEntityManagerFactory("soumik");

	    public void storeMoney(int amount) {

	        EntityManager em = emf.createEntityManager();
	        EntityTransaction et = em.getTransaction();

	        Money money = new Money();
	        money.setAmount(amount);

	        et.begin();
	        em.persist(money);
	        et.commit();

	        em.close();
	    }

	public int getMoney(int amount) {
		
		EntityManagerFactory emf=Persistence.createEntityManagerFactory("soumik");
		EntityManager em=emf.createEntityManager();
		EntityTransaction et=em.getTransaction();
		
		
		return amount;
		
		
	}
}
