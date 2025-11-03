package shop.vyapaar_dost.Vyapaar_Dost_Orders;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import shop.vyapaar_dost.vyapaar_dost_base.entities.FirmRoles;

@SpringBootApplication
@EnableJpaRepositories(basePackages = {
        "shop.vyapaar_dost.vyapaar_dost_base.repositories",
        "shop.vyapaar_dost.iam.repository"
})
@EntityScan(basePackages = {
        "shop.vyapaar_dost.vyapaar_dost_base.entities",
        "shop.vyapaar_dost.iam.domain"
})
public class VyapaarDostOrdersApplication {

	public static void main(String[] args) {
		SpringApplication.run(VyapaarDostOrdersApplication.class, args);
	}
}
