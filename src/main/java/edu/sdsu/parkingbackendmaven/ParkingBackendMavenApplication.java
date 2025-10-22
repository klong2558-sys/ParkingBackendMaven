package edu.sdsu.parkingbackendmaven;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@SpringBootApplication

public class ParkingBackendMavenApplication {

    private static final Logger log = LoggerFactory.getLogger(ParkingBackendMavenApplication.class);

    public static void main(String[] args) {
        SpringApplication.run(ParkingBackendMavenApplication.class, args);
        log.info("Parking Backend started successfully.");
    }
}