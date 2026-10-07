package com.finsec.accounting.ui;

import com.finsec.accounting.FinSecApplication;
import org.springframework.boot.SpringApplication;
import org.springframework.context.ConfigurableApplicationContext;

public class MainLauncher {

    public static ConfigurableApplicationContext springContext;

    public static void main(String[] args) {
        // 1. Start Spring Boot backend in a thread and save the context
        new Thread(() -> {
            springContext = SpringApplication.run(FinSecApplication.class, args);
        }).start();

        // 2. Launch JavaFX Frontend
        JavaFxApp.main(args);
    }
}