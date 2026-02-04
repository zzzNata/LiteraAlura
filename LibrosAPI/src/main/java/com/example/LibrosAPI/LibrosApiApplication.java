package com.example.LibrosAPI;
import com.example.LibrosAPI.principal.Principal;
import com.example.LibrosAPI.repository.AutorRepository;
import com.example.LibrosAPI.repository.LibroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class LibrosApiApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(LibrosApiApplication.class, args);
	}

    @Autowired
    private LibroRepository libroRepository;
    @Autowired
    private AutorRepository autorRepository;

    @Override
    public void run(String... args) throws Exception {
        Principal principal = new Principal(libroRepository, autorRepository);
        principal.muestraElMenu();

    }


}
