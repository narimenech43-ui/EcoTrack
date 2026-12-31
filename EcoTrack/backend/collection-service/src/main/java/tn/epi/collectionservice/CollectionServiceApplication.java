package tn.epi.collectionservice;
import org.springframework.boot.SpringApplication;import org.springframework.boot.autoconfigure.SpringBootApplication;import org.springframework.cloud.openfeign.EnableFeignClients;
@SpringBootApplication @EnableFeignClients public class CollectionServiceApplication{public static void main(String[]a){SpringApplication.run(CollectionServiceApplication.class,a);}}