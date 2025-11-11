package com.smkn4.gallery;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class GalleryApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(GalleryApplication.class, args);
	}

	@Override
	public void run(String... args) {
		System.out.println("=====================================================");
		System.out.println("✅ SMKN4 Gallery API started successfully on port 8080");
		System.out.println("=====================================================");
	}

}
