package duocuc.Biblioteca.service;

import duocuc.Biblioteca.model.Prestamo;
import duocuc.Biblioteca.repository.PrestamoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PrestamoService {

    @Autowired
    private PrestamoRepository prestamoRepository;

    public Prestamo savePrestamo(Prestamo prestamo){
        return prestamoRepository.guardar(prestamo);
    }

    public Prestamo getPrestamoPorId(int id){
        return prestamoRepository.buscarPorId(id);
    }

    public List<Prestamo> getPrestamo(){
        return prestamoRepository.obtenerPrestamos();
    }

    public Prestamo updatePrestamo(int id, Prestamo prestamo){
        return prestamoRepository.actualizar(id, prestamo);
    }

    public boolean deletePrestamo(int id){
        return prestamoRepository.eliminar(id);
    }
}
