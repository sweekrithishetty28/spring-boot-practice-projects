package com.springboot.basicsofspringboot;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.jdbc.autoconfigure.DataSourceAutoConfiguration;

@SpringBootApplication(exclude = {DataSourceAutoConfiguration.class})
public class BasicsofspringbootApplication implements CommandLineRunner{


        @Autowired

        Phone phone;



    public static void main(String[] args) {
        SpringApplication.run(BasicsofspringbootApplication.class,args);
    }
    @Override
    public void run(String... args){
        phone.makeCall();
    }


}
