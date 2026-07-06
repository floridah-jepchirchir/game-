package ie.spectre.game;

import org.springframework.boot.WebApplicationType;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;

@SpringBootApplication
public class GameApplication {

    public static void main(String[] args) {
        new SpringApplicationBuilder(GameApplication.class)
                .headless(false)
                .web(WebApplicationType.NONE)
                .run(args);
    }
}