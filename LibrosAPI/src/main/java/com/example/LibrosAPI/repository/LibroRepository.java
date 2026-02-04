package com.example.LibrosAPI.repository;

import com.example.LibrosAPI.model.Libro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface LibroRepository extends JpaRepository <Libro, Long> {
    boolean existsByTitulo(String titulo);
    List <Libro> findByIdioma(String idioma);
    List <Libro> findTop5ByOrderByNumeroDescargasDesc();


}
