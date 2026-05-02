package com.klef.fsad.exam;

import org.hibernate.*;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import java.util.Date;
import java.util.List;

public class ClientDemo {

    public static void main(String[] args) {

        SessionFactory sf = new Configuration().configure().buildSessionFactory();

        Session session = sf.openSession();
        Transaction tx = session.beginTransaction();

        Movie m1 = new Movie();
        m1.setName("Inception");
        m1.setStatus("Released");
        m1.setReleaseDate(new Date());
        session.save(m1);

        Movie m2 = new Movie();
        m2.setName("Avatar");
        m2.setStatus("Released");
        m2.setReleaseDate(new Date());
        session.save(m2);

        Movie m3 = new Movie();
        m3.setName("RRR");
        m3.setStatus("Released");
        m3.setReleaseDate(new Date());
        session.save(m3);

        Movie m4 = new Movie();
        m4.setName("KGF");
        m4.setStatus("Released");
        m4.setReleaseDate(new Date());
        session.save(m4);

        tx.commit();
        session.close();

        System.out.println("Multiple Movies inserted successfully");

        session = sf.openSession();
        tx = session.beginTransaction();

        Query q = session.createQuery("update Movie set name=?1, status=?2 where id=?3");
        q.setParameter(1, "Updated Movie");
        q.setParameter(2, "Updated");
        q.setParameter(3, 1);

        int result = q.executeUpdate();

        tx.commit();
        session.close();

        System.out.println(result + " Movie updated successfully");

     
        session = sf.openSession();

        List<Movie> movieList = session.createQuery("from Movie", Movie.class).list();

        System.out.println("\n===== Movie Table Data =====");

        for (Movie m : movieList) {
            System.out.println(
                m.getId() + " | " +
                m.getName() + " | " +
                m.getStatus() + " | " +
                m.getReleaseDate()
            );
        }

        session.close();
        sf.close();
    }
}