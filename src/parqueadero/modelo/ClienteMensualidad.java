package parqueadero.modelo;

public class ClienteMensualidad extends Cliente {

    public ClienteMensualidad(String nombre, String correo) {
        super(nombre, correo, false);
    }

    @Override
    public double calcularTarifa(double valorBase) {
        return 0;
    }

    @Override
    public void pagar(double valor) {
    }

    @Override
    public String formatearValor(double valor) {
        return "Mensualidad";
    }
}
