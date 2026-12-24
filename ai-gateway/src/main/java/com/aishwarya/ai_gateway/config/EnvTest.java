package com.aishwarya.ai_gateway.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.env.Environment;

@Configuration
public class EnvTest implements CommandLineRunner {

    private final Environment environment;

    public EnvTest(Environment environment) {
        this.environment = environment;
    }

    @Override
    public void run(String... args) {
        System.out.println(
                "Groq model: " +
                        environment.getProperty("GROQ_MODEL")
        );

        System.out.println(
                "Groq API key loaded: " +
                        (environment.getProperty("GROQ_API_KEY") != null)
        );
    }
}