package duocuc.Biblioteca.controller;

import duocuc.Biblioteca.model.Libro;
import duocuc.Biblioteca.model.Prestamo;
import duocuc.Biblioteca.service.LibroService;
import duocuc.Biblioteca.service.PrestamoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.util.PathMatcher;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/prestamos")
public class PrestamoController {

    @Autowired
    private PrestamoService prestamoService;

    @Autowired
    private LibroService libroService;
    @Autowired
    private PathMatcher pathMatcher;

    @PostMapping
    public ResponseEntity<Prestamo> guardarPrestamo(@RequestBody Prestamo prestamo){
        Prestamo nuevoPrestamo = prestamoService.savePrestamo(prestamo);
        Libro libro = libroService.getLibroid(nuevoPrestamo.getIdLibro());
        if(libro != null){
            nuevoPrestamo.setTituloLibro(libro.getTitulo());
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevoPrestamo);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> obtenerPrestamo(@PathVariable int id){
        Prestamo prestamo = prestamoService.getPrestamoPorId(id);
        if(prestamo == null){
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Prestamo no encontrado");
        }
        Libro libro = libroService.getLibroid(prestamo.getIdLibro());
        if(libro != null){
            prestamo.setTituloLibro(libro.getTitulo());
        }
        return ResponseEntity.ok(prestamo);
    }

    @GetMapping
    public ResponseEntity<List<Prestamo>> listarPrestamos(){
        List<Prestamo> listaPrestamos = prestamoService.getPrestamo();
        for(Prestamo prestamo : listaPrestamos){
            Libro libro = libroService.getLibroid(prestamo.getIdLibro());
            if(libro != null){
                prestamo.setTituloLibro(libro.getTitulo());
            }
        }
        return ResponseEntity.ok(listaPrestamos);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> actualizarPrestamo(@PathVariable int id, @RequestBody Prestamo prestamo){
        Prestamo prestamoActualizado = prestamoService.updatePrestamo(id, prestamo);
        if(prestamoActualizado == null){
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Prestamo no encontrado.");
        }
        Libro libro = libroService.getLibroid(prestamoActualizado.getIdLibro());
        if(libro != null){
            prestamoActualizado.setTituloLibro(libro.getTitulo());
        }
        return ResponseEntity.ok(prestamoActualizado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarPrestamo(@PathVariable int id){
        boolean eliminado = prestamoService.deletePrestamo(id);
        if(!eliminado){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }
}
