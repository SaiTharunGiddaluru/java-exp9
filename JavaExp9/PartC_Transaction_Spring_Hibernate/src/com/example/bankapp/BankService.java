package com.example.bankapp;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class BankService {

    @Autowired
    private SessionFactory sessionFactory;

    @Transactional
    public void transfer(String from, String to, double amount) {
        Session session = sessionFactory.getCurrentSession();

        Account fromAcc = session.createQuery("from Account where name=:n", Account.class)
                .setParameter("n", from).uniqueResult();
        Account toAcc = session.createQuery("from Account where name=:n", Account.class)
                .setParameter("n", to).uniqueResult();

        if (fromAcc == null || toAcc == null)
            throw new RuntimeException("Account not found");

        if (fromAcc.getBalance() < amount)
            throw new RuntimeException("Insufficient funds");

        fromAcc.setBalance(fromAcc.getBalance() - amount);
        toAcc.setBalance(toAcc.getBalance() + amount);

        session.merge(fromAcc);
        session.merge(toAcc);

        session.persist(new TransactionRecord(from, to, amount));

        System.out.println("Transfer successful: " + amount + " from " + from + " to " + to);
    }
}
