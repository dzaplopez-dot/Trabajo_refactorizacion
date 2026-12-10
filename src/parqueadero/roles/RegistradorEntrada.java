package parqueadero.roles;

import java.time.LocalDateTime;

import parqueadero.modelo.Cliente;
import parqueadero.modelo.Vehiculo;

public interface RegistradorEntrada {

    void registrarEntrada(Vehiculo vehiculo, Cliente cliente, LocalDateTime hora);
}
