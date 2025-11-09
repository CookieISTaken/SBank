package com.IND.GovSchemes;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;

@SpringBootApplication(exclude = {DataSourceAutoConfiguration.class})
public class GovSchemesApplication {


	public static void main(String[] args) {
        SpringApplication.run(GovSchemesApplication.class, args);
        Bank bank = new Bank();
	}

//    private static class Payment{
//        public Payment(int money){
//            System.out.println(money + " " + "has be transfered");
//        }
//    }

}


