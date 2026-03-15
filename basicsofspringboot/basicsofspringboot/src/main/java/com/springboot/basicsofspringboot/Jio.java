package com.springboot.basicsofspringboot;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class Jio implements Sim{

    public void calling(){
        System.out.println("Jio calling");
    }

    public void data(){
        System.out.println("Jio data");
    }
}
