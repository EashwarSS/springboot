package com.spring.config;

import com.spring.Alien;
import com.spring.Computer;
import com.spring.Desktop;
import com.spring.Laptop;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.*;

@Configuration
@ComponentScan("com.spring")
public class AppConfig {

//    @Bean
////    public Alien Alien(@Qualifier("desktop") Computer com){
//    public Alien Alien(Computer com){
//        Alien obj = new Alien();
//        obj.setAge(25);
//        obj.setCom(com);
//        return obj;
//    }
//
////    @Bean(name = {"des", "desktop"})
//    @Bean
////    @Scope("prototype")
//    public Desktop desktop()
//    {
//        return new Desktop();
//    }
//
//    @Bean
//    @Primary
//    public Laptop laptop()
//    {
//        return new Laptop();
//    }
}
