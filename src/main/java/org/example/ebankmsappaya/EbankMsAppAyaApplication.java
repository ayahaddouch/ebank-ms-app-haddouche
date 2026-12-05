package org.example.ebankmsappaya;

import org.example.ebankmsappaya.entities.Customer;
import org.example.ebankmsappaya.service.CustomerService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.List;

@SpringBootApplication
public class EbankMsAppAyaApplication {

    public static void main(String[] args) {
        SpringApplication.run(EbankMsAppAyaApplication.class, args);
    }

    @Bean
    CommandLineRunner commandLineRunner(CustomerService customerService){
        return args -> {
            List<String> names = List.of("Aya", "Youssra", "Farah");
            names.forEach(name->{
                customerService.saveCustomer(Customer.builder()
                                .name(name).email(name+"@gmail.com")
                        .build());
                    });
        };
    }

}


