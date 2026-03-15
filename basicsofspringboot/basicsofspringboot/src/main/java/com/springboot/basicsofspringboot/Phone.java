package com.springboot.basicsofspringboot;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class Phone {
    @Autowired

    Sim sim;
    public void makeCall(){
        sim.calling();
    }
}
