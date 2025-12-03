package com.ems.test;

import com.ems.entity.*;
import com.ems.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.Arrays;

public class TestEMS {

    public static void main(String[] args) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        Department dept = new Department("IT");

        Employee e1 = new Employee("Yash", 50000);
        Employee e2 = new Employee("Joy", 45000);

        e1.setDepartment(dept);
        e2.setDepartment(dept);

        dept.setEmployees(Arrays.asList(e1, e2));

        Project p1 = new Project("ERP System");
        Project p2 = new Project("Mobile App");

        e1.setProjects(Arrays.asList(p1, p2));
        e2.setProjects(Arrays.asList(p1));

        session.persist(dept);

        tx.commit();
        session.close();

        System.out.println("✔ Data saved successfully!");
    }
}
