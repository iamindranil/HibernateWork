package com.indra.app;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.mapping.model.Answer;
import com.mapping.model.Question;

public class LaunchMapApp {

	public static void main(String[] args) {
		Configuration config=null;
		SessionFactory sessionFactory=null;
		Session session=null;
		Transaction transaction=null;
		boolean flag=false;
		config=new Configuration();
		config.configure();
		sessionFactory=config.buildSessionFactory();
		session=sessionFactory.openSession();
		
		
		Question q1=new Question();
		q1.setId(1);
		q1.setQuestion("Why do we use it?");
		
		Answer answer1=new Answer();
		answer1.setId(1);
		answer1.setAnswer("BCZ it's a great ORM");
		
		
		q1.setAnswer(answer1);
		
		
		Question q2=new Question();
		q2.setId(2);
		q2.setQuestion("Do u like it");
		
		Answer answer2=new Answer();
		answer2.setId(2);
		answer2.setAnswer("Yes i like it");
		
		
		q2.setAnswer(answer2);
		
		try {
			transaction=session.beginTransaction();
			session.persist(q1);
			session.persist(q2);
			flag=true;
		}catch(HibernateException e) {
			e.printStackTrace();
		}catch (Exception e) {
			e.printStackTrace();
		}finally {
			if(flag)transaction.commit();
			else transaction.rollback();
			session.close();
			sessionFactory.close();
		}

	}

}
