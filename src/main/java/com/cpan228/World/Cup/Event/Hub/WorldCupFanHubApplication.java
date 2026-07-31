package com.cpan228.World.Cup.Event.Hub;

import com.cpan228.World.Cup.Event.Hub.config.SecurityConfig;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Import;

@SpringBootApplication
@Import(SecurityConfig.class)
public class WorldCupFanHubApplication {

    public static void main(String[] args) {
        SpringApplication.run(WorldCupFanHubApplication.class, args);
    }
}