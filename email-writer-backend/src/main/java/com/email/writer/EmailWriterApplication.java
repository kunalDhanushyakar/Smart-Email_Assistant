package com.email.writer;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@SpringBootApplication
public class EmailWriterApplication {

	public static void main(String[] args) {

		SpringApplication.run(EmailWriterApplication.class, args);
		System.out.println("App started ✅");

	}

}
