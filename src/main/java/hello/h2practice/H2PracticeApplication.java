package hello.h2practice;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import javax.sql.DataSource;

@SpringBootApplication
public class H2PracticeApplication {

    public static void main(String[] args) {
        SpringApplication.run(H2PracticeApplication.class, args);
    }

}
