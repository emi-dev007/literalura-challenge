package com.example.literalura.service;

import com.example.literalura.dto.AutorDTO;
import com.example.literalura.dto.LibroDTO;
import com.example.literalura.model.Autor;
import com.example.literalura.model.Libro;
import com.example.literalura.repository.AutorRepository;
import com.example.literalura.repository.LibroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class LibroService {
    @Autowired
    private LibroRepository libroRepository;

    @Autowired
    private AutorRepository autorRepository;

    public boolean guardarLibro(LibroDTO libroDTO) {
        String titulo = libroDTO.getTitle();

        Optional<Libro> libroExistente = libroRepository.findByTituloIgnoreCase(titulo);
        if (libroExistente.isPresent()) {
            System.out.println("El libro " + titulo + " ya se encuentra registrado en la base de datos.");
            return false;
        }
        AutorDTO autorDTO = libroDTO.getAuthors().getFirst();

        Autor autor = new Autor(autorDTO.getName(),
                autorDTO.getBirth_year(), autorDTO.getDeath_year());
        autor = autorRepository.save(autor);

        Libro libro = new Libro();
        libro.setTitulo(libroDTO.getTitle());
        libro.setIdioma(libroDTO.getLanguages().getFirst());
        libro.setDescargas(libroDTO.getDownload_count());
        libro.setAutor(autor);

        libroRepository.save(libro);
        System.out.println("Libro guardado exitosamente.");
        return true;
    }


    public List<Libro> listarLibros() {
        return libroRepository.findAll();
    }

    public List<Autor> listarAutores() {
        return autorRepository.findAll();
    }

    public List<Autor> listarAutoresAnio(int anio) {
        return autorRepository.autoresVivosEnAnio(anio);
    }

    public List<Libro> lsitarLibrosPorIdioma(String idioma) {
        return libroRepository.findByIdioma(idioma);
    }
}


