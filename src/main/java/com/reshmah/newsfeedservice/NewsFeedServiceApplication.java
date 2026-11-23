package com.reshmah.newsfeedservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@EnableAsync
public class NewsFeedServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(NewsFeedServiceApplication.class, args);
    }

}
