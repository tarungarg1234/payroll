package com.payroll.gateway;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.WebApplicationType;
import org.springframework.context.annotation.Bean;
import org.springframework.web.client.RestTemplate;
@SpringBootApplication
public class GatewayCliApplication {
    public static void main(String[] args){ SpringApplication app=new SpringApplication(GatewayCliApplication.class); app.setWebApplicationType(WebApplicationType.NONE); app.run(args); }
    @Bean public RestTemplate restTemplate(){ return new RestTemplate(); }
}
