package com.example.literalura;

import com.example.literalura.dto.LibroDTO;
import com.example.literalura.dto.ResponseDTO;
import com.example.literalura.model.Autor;
import com.example.literalura.model.Libro;
import com.example.literalura.service.ApiService;
import com.example.literalura.service.LibroService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.List;
import java.util.Scanner;

@SpringBootApplication
public class LiteraluraApplication implements CommandLineRunner {
	@Autowired
	private LibroService libroService;

	@Autowired
	private ApiService service;

	public static void main(String[] args) {
		SpringApplication.run(LiteraluraApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		Scanner teclado = new Scanner(System.in);
		int opc = -1;

		do {
			System.out.println("=== BASES DE DATOS LIBRERIA ===");
			System.out.println("""
					1. Buscar libro por titulo
					2. Listar libros registrados
					3. Listar autores registrados
					4. Listar autores vivos en determinado anio
					5. Listar libros por idioma
					0. Salir
					""");
			System.out.print("Elija una opcion: ");
			opc = Integer.parseInt(teclado.nextLine());

			switch (opc){
				case 1 -> buscarLibro(teclado);
				case 2 -> listarLibros();
				case 3 -> listarAutores();
				case 4 -> listarAutoresAnio(teclado);
				case 5 -> listarLibrosPorIdiomas(teclado);
				case 0 -> System.out.println("Nos vemos pronto!");
				default -> System.out.println("Opcion invalida");
			}
		}while (opc!=0);
	}

	public void buscarLibro(Scanner teclado){
		System.out.print("Ingrese el titulo del libro que desea registrar: ");
		String titulo = teclado.nextLine();
		ResponseDTO respuesta = service.buscarLibrosPorTitulo(titulo);
		if (respuesta.getResults() == null || respuesta.getResults().isEmpty()){
			System.out.println("No se han encontrado libros con dicho titulo.");
			return;
		}
		System.out.println("\nLibros encontrados.");
		for (int i = 0; i < respuesta.getResults().size(); i++) {
			LibroDTO libro = respuesta.getResults().get(i);
			System.out.println(i+1 + ". " + libro.getTitle());
			if (!libro.getAuthors().isEmpty()){
				System.out.println(" Autor: " + libro.getAuthors().getFirst().getName());
			}
		}

		System.out.println("Cual libro desearia guradar?(numero): ");
		int libroSeleccionado = Integer.parseInt(teclado.nextLine())-1;

		if (libroSeleccionado>=0 && libroSeleccionado<=respuesta.getResults().size()){
			LibroDTO libroElegido = respuesta.getResults().get(libroSeleccionado);
			boolean guardado = libroService.guardarLibro(libroElegido);
			if (guardado){
				System.out.println("Libro guardado exitosamente!");
			}else {
				System.out.println("No se ha podido guardar el libro");
				System.out.println("No se puede guardar un mismo libro dos veces.");
			}
		}
	}

	public void listarLibros(){
		List<Libro> libros = libroService.listarLibros();
		if (libros.isEmpty()){
			System.out.println("No hay libros registrados.");
			return;
		}

		System.out.println("\nLibros guardados");
		libros.forEach(libro -> {
			System.out.println("- " + libro.getTitulo());
			System.out.println(" Autor: " + libro.getAutor().getNombre());
			System.out.println(" Idioma: " + libro.getIdioma());
			System.out.println(" Descargas: " + libro.getDescargas());
			System.out.println("==========================");
		});
	}

	public void listarAutores(){
		List<Autor> autores = libroService.listarAutores();
		if (autores.isEmpty()){
			System.out.println("No hay autores registrados.");
		}

		System.out.println("Autores registrados");
		autores.forEach(autor -> {
			System.out.println(" - Autor: " + autor.getNombre());
			System.out.println(" Nacimiento: " + autor.getNacimiento());
			System.out.println(" Muerte: " + autor.getMuerte());
			System.out.println("==========================");
		});
	}

	public void listarAutoresAnio(Scanner teclado){
		System.out.println("Ingrese el anio del que desea conocer autores: ");
		int anio = Integer.parseInt(teclado.nextLine());

		List<Autor> autores = libroService.listarAutoresAnio(anio);
		if (autores.isEmpty()){
			System.out.println("No se han encontrado autores en dicho anio");
			return;
		}

		System.out.println("Autores encontrados: ");
		autores.forEach(autor -> {
			System.out.println(" - Autor: " + autor.getNombre());
			System.out.println(" Nacimiento: " + autor.getNacimiento());
			System.out.println(" Muerte: " + autor.getMuerte());
			System.out.println("==========================");
		});
	}

	public void listarLibrosPorIdiomas(Scanner teclado){
		System.out.println("""
				Idiomas disponibles
				- ES(espaniol)
				- EN(ingles)
				- FR(frances)
				- PT(portugues)
				""");
		System.out.println("Seleccione un idioma: ");
		String idioma = teclado.nextLine();

		List<Libro> libros = libroService.lsitarLibrosPorIdioma(idioma.toLowerCase());

		if (libros.isEmpty()){
			System.out.println("No se han encontrado libros con ese idioma.");
			return;
		}

		System.out.println("Libros encontrados: ");
		libros.forEach(libro -> {
			System.out.println("- " + libro.getTitulo());
			System.out.println(" Autor: " + libro.getAutor().getNombre());
			System.out.println(" Idioma: " + libro.getIdioma());
			System.out.println(" Descargas: " + libro.getDescargas());
			System.out.println("==========================");
		});
	}
}
