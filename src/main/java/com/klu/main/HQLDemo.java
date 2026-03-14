package com.klu.main;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import com.klu.entity.Product;
import com.klu.util.HibernateUtil;

public class HQLDemo 
{
    public static void main(String[] args) 
    {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        session.save(new Product("Laptop","Electronics",65000,5));
        session.save(new Product("Mouse","Electronics",500,20));
        session.save(new Product("Keyboard","Electronics",1500,15));
        session.save(new Product("Notebook","Stationery",50,100));
        session.save(new Product("Pen","Stationery",10,200));
        session.save(new Product("Chair","Furniture",3000,10));
        session.save(new Product("Table","Furniture",7000,7));
        session.save(new Product("Monitor","Electronics",12000,8));

        tx.commit();

        System.out.println("------ Sort by Price ASC ------");

        Query<Product> q1 = session.createQuery("from Product p order by p.price asc",Product.class);
        List<Product> list1 = q1.list();

        for(Product p : list1)
        {
            System.out.println(p.getName()+" "+p.getPrice());
        }

        System.out.println("------ Sort by Price DESC ------");

        Query<Product> q2 = session.createQuery("from Product p order by p.price desc",Product.class);
        List<Product> list2 = q2.list();

        for(Product p : list2)
        {
            System.out.println(p.getName()+" "+p.getPrice());
        }

        System.out.println("------ Sort by Quantity ------");

        Query<Product> q3 = session.createQuery("from Product p order by p.quantity desc",Product.class);
        List<Product> list3 = q3.list();

        for(Product p : list3)
        {
            System.out.println(p.getName()+" "+p.getQuantity());
        }

        System.out.println("------ Pagination First 3 ------");

        Query<Product> q4 = session.createQuery("from Product",Product.class);
        q4.setFirstResult(0);
        q4.setMaxResults(3);

        List<Product> list4 = q4.list();

        for(Product p : list4)
        {
            System.out.println(p.getName());
        }

        System.out.println("------ Pagination Next 3 ------");

        Query<Product> q5 = session.createQuery("from Product",Product.class);
        q5.setFirstResult(3);
        q5.setMaxResults(3);

        List<Product> list5 = q5.list();

        for(Product p : list5)
        {
            System.out.println(p.getName());
        }

        System.out.println("------ Total Products ------");

        Query<Long> q6 = session.createQuery("select count(p) from Product p",Long.class);
        System.out.println(q6.uniqueResult());

        System.out.println("------ Quantity > 0 ------");

        Query<Long> q7 = session.createQuery("select count(p) from Product p where p.quantity>0",Long.class);
        System.out.println(q7.uniqueResult());

        System.out.println("------ Min & Max Price ------");

        Query<Object[]> q8 = session.createQuery("select min(p.price), max(p.price) from Product p",Object[].class);
        Object[] result = q8.uniqueResult();

        System.out.println("Min Price : "+result[0]);
        System.out.println("Max Price : "+result[1]);

        System.out.println("------ Group by Description ------");

        Query<Object[]> q9 = session.createQuery("select p.description,count(p) from Product p group by p.description",Object[].class);
        List<Object[]> list9 = q9.list();

        for(Object[] row:list9)
        {
            System.out.println(row[0]+" "+row[1]);
        }

        System.out.println("------ Price Range ------");

        Query<Product> q10 = session.createQuery("from Product p where p.price between 500 and 20000",Product.class);
        List<Product> list10 = q10.list();

        for(Product p:list10)
        {
            System.out.println(p.getName()+" "+p.getPrice());
        }

        System.out.println("------ Names Starting With M ------");

        Query<Product> q11 = session.createQuery("from Product p where p.name like 'M%'",Product.class);
        List<Product> list11 = q11.list();

        for(Product p:list11)
        {
            System.out.println(p.getName());
        }

        session.close();
    }
}