package backend_java.localhost;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication // Esta anotación le dice a Java: "Oye, esto es un proyecto Spring Boot"
public class LocalhostApplication {

    public static void main(String[] args) {
        // Esta línea es la que enciende el motor y busca todas tus otras carpetas
        SpringApplication.run(LocalhostApplication.class, args);
        
        System.out.println("----------------------------------------------");
        System.out.println("¡EL BACKEND DE NICOLÁS ESTÁ CORRIENDO!");
        System.out.println("----------------------------------------------");
    }
}