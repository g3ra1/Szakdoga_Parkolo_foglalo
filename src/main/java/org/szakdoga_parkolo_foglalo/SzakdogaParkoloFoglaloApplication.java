
package org.szakdoga_parkolo_foglalo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class SzakdogaParkoloFoglaloApplication {

	public static void main(String[] args) {
		SpringApplication.run(SzakdogaParkoloFoglaloApplication.class, args);
	}

}
