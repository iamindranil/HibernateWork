package com.indra.app;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.indra.model.Student;



public class LaunchStandardApp {

	public static void main(String[] args) {
		Configuration config=null;
		SessionFactory sessionFactory=null;
		Session session=null;
		Transaction transaction=null;//for non-select DB operation
		boolean flag=false;
		config=new Configuration();
		config.configure();
		
		sessionFactory=config.buildSessionFactory();
		session=sessionFactory.openSession();
		
		Student student=new Student();
		student.setSid(2);
		student.setsName("Rohit");
		student.setsCity("Durgapur");
		
		try {
			transaction=session.beginTransaction();
			session.persist(student);//save
			//we hv merge() for saveOrUpdate also and remove() for deletion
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
