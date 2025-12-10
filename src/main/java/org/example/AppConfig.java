package org.example;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan("org.Example")
public class AppConfig {

//    @Bean
//    Student student(){
//        return new Student();
//    }
//
//    @Bean
//    Address address(){
//        return new Address();
//    }


    @Bean                             //constructor injection in annotation based
    Student student(){
        return new Student(1,"abc",new Address("jodhpur"));
    }
}
