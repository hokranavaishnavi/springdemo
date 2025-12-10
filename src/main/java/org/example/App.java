package org.example;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args ) {
//        System.out.println( "Hello World!" );

        //-------xml nased ------//

//        ApplicationContext context=
//                new ClassPathXmlApplicationContext("applicationContext.xml");
//
//        Student student = context.getBean("student", Student.class);
//        System.out.println(student);



        //-------Java-Based------//

       /* ApplicationContext context=new AnnotationConfigApplicationContext(AppConfig.class);
        Student student = context.getBean("student", Student.class);
        Address address = context.getBean("address", Address.class);
        address.setCity("Bidar");
        System.out.println(student);
        System.out.println(address);
        student.setId(111);
        student.setName("vaish");
        student.setAddress(address);*/

        //-------Annotation-based-----------//

        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext(AppConfig.class);



       /* Student student = context.getBean("student", Student.class);
        student.setId(200);
        student.setName("vaish");                    //setter injection
        student.setAddress(new Address("Bidar"));

        Address address = context.getBean("address", Address.class);
        System.out.println(student+" "+address);
*/

        Student student = context.getBean("student", Student.class);
        System.out.println(student);                    //Constructor Injection in AppConfig

    }
}
