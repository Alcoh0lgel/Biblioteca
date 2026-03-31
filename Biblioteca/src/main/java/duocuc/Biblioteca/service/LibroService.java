package duocuc.Biblioteca.service;

import duocuc.Biblioteca.model.Libro;
import duocuc.Biblioteca.repository.LibroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LibroService {

    @Autowired
    private LibroRepository libroRepository;

    public List<Libro> getLibros(){
        return libroRepository.obtenerLibros();
    }

    public Libro saveLibro(Libro libro){
        return libroRepository.guardar(libro);
    }

    public Libro getLibroid(int id){
        return libroRepository.buscarPorId(id);
    }

    public Libro updateLibro(Libro libro){
        return libroRepository.actualizar(libro);
    }

    public String deleteLibro(int id){
        libroRepository.eliminar(id);
        return "Producto Eliminado";
    }

    public int totalLibros(){
        return libroRepository.totalLibros();
    }

    public Libro getLibroPorIsbn(String isbn){
        return libroRepository.buscarLibroPorIsbn(isbn);
    }

    public int getCantidadLibrosPorAno(int ano){
        return libroRepository.contarLibrosPorAno(ano);
    }

    public List<Libro> getLibrosPorAutor(String autor){
        return libroRepository.buscarLibrosPorAutor(autor);
    }

    public Libro getLibroMasAntiguo(){
        return libroRepository.buscarLibroMasAntiguo();
    }

    public Libro getLibroMasNuevo(){
        return libroRepository.buscarLibroMasNuevo();
    }

    public List<Libro> getLibrosOrdenadosPorAno(){
        return libroRepository.listarLibrosOrdenadosPorAno();
    }
}//Fin Service

