package parqueadero.roles;

import java.time.LocalDateTime;

public interface RegistradorSalida {

    void registrarSalida(String identificador, LocalDateTime hora, String medioPago);
}
