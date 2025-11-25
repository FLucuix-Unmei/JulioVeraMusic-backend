package com.example.FranLucuixProyectoIntegrado;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import io.github.cdimascio.dotenv.Dotenv;

@SpringBootApplication
public class FranLucuixProyectoIntegradoApplication {

	public static void main(String[] args) {

		Dotenv dotenv = Dotenv.configure()
				.directory(System.getProperty("user.dir"))
				.ignoreIfMissing()
				.load();

		dotenv.entries().forEach(e -> System.setProperty(e.getKey(), e.getValue()));
/*
		String brevoKey = dotenv.get("BREVO_API_KEY");

		if (brevoKey != null && !brevoKey.isEmpty()) {
			System.out.println("✅ .env cargado correctamente. BREVO_API_KEY comienza con: " + brevoKey.substring(0, 6));
		} else {
			System.out.println("⚠️ No se encontró BREVO_API_KEY en el .env. Verifica la ruta y el nombre del archivo.");
		}
		*/
		SpringApplication.run(FranLucuixProyectoIntegradoApplication.class, args);
	}
}
