package com.boot.pom;

import com.boot.pom.beans.Toy;
import com.seperate.Tank;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

//@SpringBootApplication
@Configuration
@EnableAutoConfiguration
//@ComponentScan(basePackages = {" com.seperate.* "})
@ComponentScan(basePackages = {" com.boot.pom.* "})
public class SpringBootPomApplication {
    public static void main(String[] args) {
        ApplicationContext context = SpringApplication.run(SpringBootPomApplication.class,args);
        Toy toy = context.getBean("toy",Toy.class);
        toy.play();

       // Tank tank = context.getBean("tank", Tank.class);
       // tank.fill();
    }


}
