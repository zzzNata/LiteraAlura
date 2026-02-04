package com.example.LibrosAPI.repository;

import com.example.LibrosAPI.model.Autor;
import com.example.LibrosAPI.model.DatosAutor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface AutorRepository extends JpaRepository<Autor, Long> {
    Optional <Autor> findByNameContainsIgnoreCase (String nombre);

    @Query("SELECT a FROM Autor a WHERE a.fechaNacimiento <= :anho AND (a.fechaFallecimiento >= :anho OR a.fechaFallecimiento IS NULL)")
    List<Autor> buscarAutoresVivosEnDeterminadoAnho(int anho);

}
