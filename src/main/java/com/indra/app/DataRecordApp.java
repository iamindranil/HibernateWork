package com.indra.app;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import com.indra.model.Student;

public class DataRecordApp {

	public static void main(String[] args) {
		SessionFactory sessionFactory=new Configuration()
				.configure()
				.buildSessionFactory();
		Session session=null;
		try {
			session=sessionFactory.openSession();
//			Student student=session.get(Student.class,1);//single row operation & eager loading
			Student student=session.getReference(Student.class,1);//lazy loading
			if(student!=null) {
				System.out.println(student.getsName());
				System.out.println(student.getsCity());
			}else {
				System.out.println("NO DATA FOUND");
			}
			
		}catch(HibernateException e) {
			e.printStackTrace();
		}catch (Exception e) {
			e.printStackTrace();
		}finally {
			session.close();
			sessionFactory.close();
		}
	}

}
