package duocuc.Biblioteca.repository;

import duocuc.Biblioteca.model.Prestamo;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class PrestamoRepository {

    private List<Prestamo> listaPrestamos = new ArrayList<>();
    private int ultimoId = 0;

    public Prestamo guardar(Prestamo prestamo){
        ultimoId++;
        prestamo.setIdPrestamo(ultimoId);
        listaPrestamos.add(prestamo);
        return prestamo;
    }

    public Prestamo buscarPorId(int id){
        for(Prestamo prestamo : listaPrestamos){
            if(prestamo.getIdPrestamo() == id){
                return prestamo;
            }
        }
        return null;
    }

    public List<Prestamo> obtenerPrestamos(){
        return listaPrestamos;
    }

    public Prestamo actualizar(int id, Prestamo prestamoActualizado){
        for (int i = 0; i < listaPrestamos.size(); i++){
            if(listaPrestamos.get(i).getIdPrestamo() == id){
                prestamoActualizado.setIdPrestamo(id);
                listaPrestamos.set(i, prestamoActualizado);
                return prestamoActualizado;
            }
        }
        return null;
    }

    public boolean eliminar(int id){
        for(int i = 0; i < listaPrestamos.size(); i++){
            if(listaPrestamos.get(i).getIdPrestamo() == id){
                listaPrestamos.remove(i);
                return true;
            }
        }
        return false;
    }
}
