
/*
@Configuration, @EnableAutoConfiguration, @ComponentScan added by above annotation
Spring Boot wires your entire app together automatically. You focus on business logic.
*/
package mil.sentinel.sentinel_api;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@EnableAsync                // ← Add this so @Async in AuditService works
public class SentinelApiApplication {
    public static void main(String[] args) {
        SpringApplication.run(SentinelApiApplication.class, args);
    }
}
