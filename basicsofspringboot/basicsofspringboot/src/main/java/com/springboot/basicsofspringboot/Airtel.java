package com.springboot.basicsofspringboot;

import org.springframework.stereotype.Component;

@Component

public class Airtel implements Sim{

public void calling(){
System.out.println("Airtel calling");
}

public void data(){
System.out.println("Airtel data");
}
}