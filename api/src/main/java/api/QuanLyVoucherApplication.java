package api;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication(scanBasePackages = {"application", "domain", "presentation", "infrastructure", "api"})
@EnableJpaRepositories(basePackages = "infrastructure.repositories")
@EntityScan(basePackages = "infrastructure.entities")
public class QuanLyVoucherApplication {
    public static void main(String[] args) {
        SpringApplication.run(QuanLyVoucherApplication.class, args);
    }
}
