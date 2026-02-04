package com.example.LibrosAPI.principal;

import com.example.LibrosAPI.model.*;
import com.example.LibrosAPI.repository.AutorRepository;
import com.example.LibrosAPI.repository.LibroRepository;
import com.example.LibrosAPI.service.ConsumoAPI;
import com.example.LibrosAPI.service.ConvierteClase;

import java.util.*;
import java.util.stream.Collectors;

public class Principal {

    private Scanner teclado = new Scanner(System.in);
    private ConsumoAPI consumoAPI = new ConsumoAPI();
    private ConvierteClase conversor = new ConvierteClase();
    private final String URL_BASE = "https://gutendex.com/books?search=";
    private List<DatosLibros> datosLibros = new ArrayList<>();
    private LibroRepository libroRepository;
    private AutorRepository autorRepository;

    public Principal(LibroRepository libroRepository, AutorRepository autorRepository) {
        this.libroRepository = libroRepository;
        this.autorRepository = autorRepository;
    }


    public void muestraElMenu() {
        var opcion = -1;
        while (opcion != 0) {
            try {
                var menu = """
                        1 - Buscar libros por Titulo
                        2 - Lista de libros registrados
                        3 - Lista de autores registrados
                        4-  Busca Autores vivos en un periodo de tiempo
                        5-  Lista de libros por idioma
                        6- Top 5 libros descargados
                        7- Buscar Autores en la Web
                        
                        0 - Salir
                        """;
                System.out.println(menu);
                var lectura = teclado.nextLine();
                opcion = Integer.parseInt(lectura);
                switch (opcion) {
                    case 1:
                        buscarLibroPorTitulo();
                        break;
                    case 2:
                        muestraLibrosRegistrados();
                        break;

                    case 3:
                        listaAutoresRegistrados();
                        break;
                    case 4:
                        buscaAutoresAnhos();
                        break;

                    case 5:
                        listaLibrosIdioma();
                        break;

                    case 6:
                        top5LibrosDescargados();
                        break;

                    case 7:
                        buscarPorNombreAutor();
                        break;

                    case 0:
                        System.out.println("Cerrando la aplicación...");
                        break;

                    default:
                        System.out.println("Opción inválida");
                }
            } catch (NumberFormatException e) {
                System.out.println("""
                        *****************************************************
                        ¡ERROR! Por favor, ingresa solo números, no letras.
                        *****************************************************
                        """);
                opcion = -1;
            }
        }
    }

    private void buscarLibroPorTitulo() {
        System.out.println("Escribe el nombre del libro que deseas buscar:");
        var nombreLibro = teclado.nextLine();
        var json = consumoAPI.obtenerDatos(URL_BASE + nombreLibro.replace(" ", "%20"));
        var datosBusqueda = conversor.obtenerDatos(json, RespuestaAPI.class);

        Optional<DatosLibros> libroBuscado = datosBusqueda.resultados().stream()
                .filter(l -> l.titulo().toUpperCase().contains(nombreLibro.toUpperCase()))
                .findFirst();
        if (libroBuscado.isEmpty()) {
            System.out.println("Libro no encontrado");
        } else {
            DatosLibros datos = libroBuscado.get();
            // 1. Verificamos si el libro ya está en nuestra base de datos
            if (datos.autor() != null && !datos.autor().isEmpty()) {
                String nombreAutor = datos.autor().get(0).nombre();
                boolean yaExiste = libroRepository.existsByTitulo(datos.titulo());
                Optional<Autor> autor = autorRepository.findByNameContainsIgnoreCase(nombreAutor);
                if (yaExiste) {
                    System.out.println("El libro ya se encuentra registrado");
                } else {
                    Libro libro = new Libro(datos);
                    if (autor.isPresent()) {
                        Autor autorRecuperado = autor.get();
                        libro.setAutor(autorRecuperado);
                        libroRepository.save(libro);
                        System.out.println("El libro se ha registrado con exito y vinculado con su autor");
                    } else {
                        Autor autorNuevo = new Autor(datos.autor().get(0));
                        autorRepository.save(autorNuevo);
                        libro.setAutor(autorNuevo);
                        libroRepository.save(libro);
                        System.out.println("El libro y el nuevo autor se han registrado con exito");

                    }
                }
            } else {
                System.out.println("El libro no tiene autores registrados");
            }
        }
    }


    private void muestraLibrosRegistrados() {
        List<Libro> libros = libroRepository.findAll();
        if (libros.isEmpty()) {
            System.out.println("No hay libros registrados en la base de datos");
        } else {
            libros.stream().sorted(Comparator.comparing(Libro::getTitulo)).forEach(System.out::println);
        }

    }

    private void listaAutoresRegistrados() {
        List<Autor> autores = autorRepository.findAll();
        autores.forEach(System.out::println);
    }

    private void buscaAutoresAnhos() {
        System.out.println("Por favor escribe un año para buscar autores vivos. Ejemplo: 1999");
        var anhoAutor = Integer.parseInt(teclado.nextLine());
        List<Autor> autors = autorRepository.buscarAutoresVivosEnDeterminadoAnho(anhoAutor);
        if (autors.isEmpty()) {
            System.out.println("Lo siento, no se encontraron autores vivos para esa época");
        } else {
            autors.stream().map(a -> "Autor" + a.getName() + a.getFechaNacimiento()).
                    forEach(System.out::println);

        }
    }

    private void listaLibrosIdioma() {
        System.out.println("Por favor escriba el código de idioma para buscar");
        System.out.println("""
                "es" para Español
                "en" para Inglés
                "pt" para Portugués
                "fr" para frances
                """);
        var idioma = teclado.nextLine().toLowerCase();
        List<Libro> libros = libroRepository.findByIdioma(idioma);
        if (libros.isEmpty()) {
            System.out.println("Lo siento no se encontraron libros en " + idioma);
        } else {
            System.out.println("(----- Libros encontrados para " + idioma + "----)");
            libros.forEach(System.out::println);
        }

    }

    private void top5LibrosDescargados() {
        List<Libro> top5 = libroRepository.findTop5ByOrderByNumeroDescargasDesc();
        top5.forEach(t -> System.out.println("Nombre " + " " + t.getTitulo() + ",  " + "Numero de descargas: " + " " + t.getNumeroDescargas()));
    }

    private void buscarPorNombreAutor() {
        System.out.println("Por favor escribe el nombre del Autor que desea buscar");
        var nombreAutor = teclado.nextLine();
        var json = consumoAPI.obtenerDatos(URL_BASE + nombreAutor.replace(" ", "%20"));
        var datosBusqueda = conversor.obtenerDatos(json, RespuestaAPI.class);
        Optional<DatosAutor> autorBuscado = datosBusqueda.resultados().stream()
                .flatMap(l -> l.autor().stream().filter(a -> a.nombre().toUpperCase().contains(nombreAutor.toUpperCase())))
                .findFirst();
        if (autorBuscado.isPresent()) {
            var a = autorBuscado.get();
            System.out.println("\n--- Autor Encontrado en la API ---");
            System.out.println("Nombre: " + a.nombre());
            System.out.println("Año de Nacimiento: " + a.fechaNacimiento());
            System.out.println(" Año de Fallecimiento: " + a.fechaFallecimiento() + "\n");

            // Aquí podrías preguntar: ¿Desea guardar este autor?
        } else {
            System.out.println("No se encontró información de ese autor en la API.");
        }
    }
}








