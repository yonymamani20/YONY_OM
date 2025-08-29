package pe.edu.upeu.asistencia.modelo;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class Estudiante {
    private StringProperty nombre;
    private BooleanProperty estado;


}