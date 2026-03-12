package dragonsCompendium.dragonsCompendium;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class DragonsCompendiumApplication {

	record HealthStatus(String status, String message){}

	public static void main(String[] args) {
		SpringApplication.run(DragonsCompendiumApplication.class, args);
	}

	@GetMapping("/")
	public HealthStatus healthCheck() {
		return new HealthStatus("Ok", "Vai corinthians");
	}
}
