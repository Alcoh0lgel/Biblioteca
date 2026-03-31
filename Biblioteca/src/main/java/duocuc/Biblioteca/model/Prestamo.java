package duocuc.Biblioteca.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class Prestamo {

    private int idPrestamo;
    private int idLibro;
    private String runSolicitado;
    private LocalDate fechaSolicitud;
    private LocalDate fechaEntrega;
    private int cantidadDias;
    private int multas;
    private String tituloLibro;
}
