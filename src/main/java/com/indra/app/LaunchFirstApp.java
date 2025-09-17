package com.indra.app;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import com.indra.model.Student;

import org.hibernate.Transaction;

public class LaunchFirstApp {

	public static void main(String[] args) {
		
		//step 1 -> create configuration object
		Configuration config=new Configuration();
		
		//step 2 -> configure hibernate.cfg.xml file to Configuration Object
		config.configure();//if your file name is not hibernate.cfg.xml them u need to specify the file name as well config.configure("file_name") 
		
		
		//step 3-> create the session factory object
		SessionFactory sessionFactory=config.buildSessionFactory();
		
		//step4-> get the session object
		Session session=sessionFactory.openSession();
		
		//step5-> begin the transaction within object
		Transaction transaction=session.beginTransaction();
		
		Student student=new Student();
		student.setSid(1);
		student.setsName("Indranil");
		student.setsCity("Kolkata");
		
		//step6-> perform operation
		session.save(student);
		
		//step7-> transaction operation
		transaction.commit();
		
        //step8-> close resource
		session.close();
		

	}

}
