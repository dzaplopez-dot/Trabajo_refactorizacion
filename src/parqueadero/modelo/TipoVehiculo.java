package parqueadero.modelo;

public class TipoVehiculo {

    private final String nombre;
    private final String etiqueta;

    public TipoVehiculo(String nombre, String etiqueta) {
        this.nombre = nombre;
        this.etiqueta = etiqueta;
    }

    public String getNombre() {
        return nombre;
    }

    public String getEtiqueta() {
        return etiqueta;
    }
}
