package duocuc.Biblioteca.repository;

import duocuc.Biblioteca.model.Libro;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class LibroRepository {

    //Creación de la lista en la memnoria "ram" del codigo.
    private List<Libro> listaLibros = new ArrayList<>();

    //creamos una pequeña biblioteca predeterminada
    public LibroRepository(){
        listaLibros.add(new Libro(1,"97829192929398","Ruki y sus aventuras","RukiEdit",2019,"Rukito"));
        listaLibros.add(new Libro(2, "9789563494150", "Quique Hache: El Mall Embrujado y Otras Historias", "Sm Ediciones", 2014, "Sergio Gomez"));
        listaLibros.add(new Libro(3, "9781484256251", "Spring Boot Persistence Best Practices", "Apress", 2020, "Anghel Leonard"));
        listaLibros.add(new Libro(4, "9789566075752", "Harry Potter y la piedra filosofal", "Salamandra", 2024, "J. K. Rowling"));
        listaLibros.add(new Libro(5, "9780439139601", "Harry Potter y el prisionero de Azkaban", "Scholastic", 1999, "J. K. Rowling"));
        listaLibros.add(new Libro(6, "9780439136365", "Harry Potter y el cáliz de fuego", "Scholastic", 2000, "J. K. Rowling"));
        listaLibros.add(new Libro(7, "9780321127426", "Effective Java", "Addison-Wesley", 2008, "Joshua Bloch"));
        listaLibros.add(new Libro(8, "9780134685991", "Clean Architecture", "Prentice Hall", 2017, "Robert C. Martin"));
        listaLibros.add(new Libro(9, "9780201633610", "Design Patterns", "Addison-Wesley", 1994, "Erich Gamma, Richard Helm, Ralph Johnson, John Vlissides"));
        listaLibros.add(new Libro(10, "9780132350884", "Clean Code", "Prentice Hall", 2008, "Robert C. Martin"));
    }

    //Metodo listar libros
    public List<Libro> obtenerLibros(){
        return listaLibros;
    }

    //Buscar por id
    public Libro buscarPorId(int id){
        for(Libro libro : listaLibros){
            if (libro.getId() == id){
                return libro;
            }
        }
        return null;
    }

    //guardar un libro
    public Libro guardar(Libro lib){
        listaLibros.add(lib);
        return lib;
    }

    //actualizar libro existente
    public Libro actualizar(Libro lib){
        int id = 0;
        int idPosicion = 0;
        for (int i = 0; i < listaLibros.size(); i++){
            if(listaLibros.get(i).getId() == lib.getId()){
                id = lib.getId();
                idPosicion = i;
            }
        }
        Libro libro1 = new Libro();
        libro1.setId(id);
        libro1.setTitulo(lib.getTitulo());
        libro1.setAutor(lib.getAutor());
        libro1.setFechaPublicacion(lib.getFechaPublicacion());
        libro1.setEditorial(lib.getEditorial());
        libro1.setIsbn(lib.getIsbn());
        listaLibros.set(idPosicion, libro1);
        return libro1;
    }

    //eliminar
    public void eliminar(int id){
        listaLibros.removeIf(x-> x.getId() == id);
    }

    //Cantidad de libros
    public int totalLibros(){
        return listaLibros.size();
    }

    //buscar por ISBN
    public Libro buscarLibroPorIsbn(String isbn){
        for(Libro libro : listaLibros){
            if(libro.getIsbn().equals(isbn)){
                return libro;
            }
        }
        return null;
    }

    //buscar cantidad por año
    public int contarLibrosPorAno(int ano){
        int contador = 0;
        for(Libro libro : listaLibros){
            if(libro.getFechaPublicacion() == ano){
                contador++;
            }
        }
        return contador;
    }

    //Buscar por autor
    public List<Libro> buscarLibrosPorAutor(String autor){
        List<Libro> librosAutor = new ArrayList<>();
        for(Libro libro : listaLibros){
            if(libro.getAutor().equalsIgnoreCase(autor)){
                librosAutor.add(libro);
            }
        }
        return librosAutor;
    }

    //Buscar el libro más antiguo+
    public Libro buscarLibroMasAntiguo(){
        if(listaLibros.isEmpty()){
            return null;
        }
        Libro libroMasAntiguo = listaLibros.get(0);

        for(Libro libro : listaLibros){
            if(libro.getFechaPublicacion() < libroMasAntiguo.getFechaPublicacion()){
                libroMasAntiguo = libro;
            }
        }
        return libroMasAntiguo;
    }

    public Libro buscarLibroMasNuevo(){
        if(listaLibros.isEmpty()){
            return null;
        }
        Libro listaLibroNuevo = listaLibros.get(0);
        for (Libro libro : listaLibros){
            if(libro.getFechaPublicacion() > listaLibroNuevo.getFechaPublicacion()){
                listaLibroNuevo = libro;
            }
        }
        return listaLibroNuevo;
    }

    public List<Libro> listarLibrosOrdenadosPorAno(){
        List<Libro> librosOrdenados = new ArrayList<>(listaLibros);
        for (int i = 0; i < librosOrdenados.size() - 1; i++){
            for(int j = i + 1; j < librosOrdenados.size(); j++){
                if (librosOrdenados.get(i).getFechaPublicacion() > librosOrdenados.get(j).getFechaPublicacion()){
                    Libro temporal = librosOrdenados.get(i);
                    librosOrdenados.set(i, librosOrdenados.get(j));
                    librosOrdenados.set(j, temporal);
                }
            }
        }
        return librosOrdenados;
    }
}//fin
