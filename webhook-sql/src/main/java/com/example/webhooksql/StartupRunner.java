package com.example.webhooksql;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class StartupRunner implements CommandLineRunner {

    private final HiringClient hiringClient;

    public StartupRunner(HiringClient hiringClient) {
        this.hiringClient = hiringClient;
    }

    @Override
    public void run(String... args) throws Exception {
        hiringClient.startProcess();
    }
}
