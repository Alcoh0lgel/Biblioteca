package duocuc.Biblioteca.controller;


import duocuc.Biblioteca.model.Libro;
import duocuc.Biblioteca.service.LibroService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/libros")
public class LibroController {

    @Autowired
    private LibroService libroService;

    @GetMapping("/todos")
    public List<Libro> listarLibros(){
        return libroService.getLibros();
    }

    @PostMapping
    public String agregarLibro(@RequestBody Libro libro){
        libroService.saveLibro(libro);
        return "Libro ingresado correctamente: "+libro.getTitulo();
    }

    @GetMapping("{id}")
    public Libro buscarLibro(@PathVariable int id){
        return libroService.getLibroid(id);
    }

    @PutMapping("{id}")
    public Libro actualizarLibro(@PathVariable int id, @RequestBody Libro libro){
        return libroService.updateLibro(libro);
    }

    @DeleteMapping("{id}")
    public String eliminarLibro(@PathVariable int id){
        return libroService.deleteLibro(id);
    }

    @GetMapping("/total")
    public int totalLibros(){
        return libroService.totalLibros();
    }

    @GetMapping("/isbn")
    public Libro buscarLibroPorIsbn(@RequestParam String isbn){
        return libroService.getLibroPorIsbn(isbn);
    }

    @GetMapping("/ano/{ano}/cantidad")
    public int buscarCantidadLibrosPorAno(@PathVariable int ano){
        return libroService.getCantidadLibrosPorAno(ano);
    }

    @GetMapping("/autor")
    public List<Libro> buscarlibrosPorAutor(@RequestParam String autor){
        return libroService.getLibrosPorAutor(autor);
    }

    @GetMapping("/mas-antiguo")
    public Libro buscarLibroMasAntiguo(){
        return libroService.getLibroMasAntiguo();
    }

    @GetMapping("/mas-nuevo")
    public Libro buscarLibroMasNuevo(){
        return libroService.getLibroMasNuevo();
    }

    @GetMapping("/ordenados/ano")
    public List<Libro> listarLibrosOrdenadosPorAno(){
        return libroService.getLibrosOrdenadosPorAno();
    }

}
