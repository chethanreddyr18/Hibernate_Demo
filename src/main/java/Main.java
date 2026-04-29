import org.hibernate.Session;
import org.hibernate.SessionBuilder;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {

//        Student s1 = new Student();
//        s1.setsId(1);
//        s1.setsName("Minime");
//        s1.setsMarks(89);
        Laptop lap1 = new Laptop();
        lap1.setLid(101);
        lap1.setCompany("LENOVO");
        lap1.setModel("THINK PAD");
        lap1.setRam(32);

        Laptop lap2 = new Laptop();
        lap2.setLid(102);
        lap2.setCompany("APPLE");
        lap2.setModel("MAC");
        lap2.setRam(16);

        Laptop lap3 = new Laptop();
        lap3.setLid(103);
        lap3.setCompany("ASUS");
        lap3.setModel("VIVOBOOK");
        lap3.setRam(8);

        Laptop lap4 = new Laptop();
        lap4.setLid(104);
        lap4.setCompany("ASUS");
        lap4.setModel("ROG");
        lap4.setRam(16);



        Teacher t1 = new Teacher();
        t1.setId(1);
        t1.setName("haswanth");
        t1.setSubject("Maths");
        t1.setLaptop(Arrays.asList(lap1,lap2));

        Teacher t2 = new Teacher();
        t2.setId(2);
        t2.setName("Mouli");
        t2.setSubject("Biology");
        t2.setLaptop(Arrays.asList(lap2,lap3));

        Teacher t3 = new Teacher();
        t3.setId(3);
        t3.setName("roshan");
        t3.setSubject("Physics");
        t3.setLaptop(Arrays.asList(lap3,lap4));

        lap1.setTeacher(Arrays.asList(t1));
        lap2.setTeacher(Arrays.asList(t1,t2));
        lap3.setTeacher(Arrays.asList(t2,t3));
        lap4.setTeacher(Arrays.asList(t3));



        SessionFactory sf = new Configuration().configure().addAnnotatedClass(Teacher.class).addAnnotatedClass(Laptop.class).buildSessionFactory();
        Session session = sf.openSession();

        Transaction trans = session.beginTransaction();
//        session.persist(t1);

//        session.persist(t2);
//        session.persist(t3);
//        session.persist(lap1);
//        session.persist(lap2);
//        session.persist(lap3);
//        session.persist(lap4);

        Teacher t5 = session.find(Teacher.class,2);

        trans.commit();
        session.close();
        sf.close();
        System.out.println(t5);
    }
}
