package com.example.LibrosAPI.model;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;

    @JsonIgnoreProperties(ignoreUnknown = true)
    public record DatosLibros(
        @JsonAlias ("title") String titulo,
        Integer id,
        @JsonAlias("authors") List <DatosAutor> autor,
        @JsonAlias ("languages") List <String> lenguajes,
        @JsonAlias ("download_count") double numeroDescargas){

        @Override
        public String toString() {
            return "Título del Libro: " + titulo +
                    "Autor: " + autor +
                    "Idioma: " + lenguajes +
                    "Número de descargas: " + numeroDescargas;
        }
    }



