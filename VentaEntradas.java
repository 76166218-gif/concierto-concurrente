import java.util.HashMap;
import java.util.Map;


public class VentaEntradas {


    private int entradasDisponibles;
    private int entradasVendidas;
    private int totalCompras;
    private int totalCancelaciones;


    // Entradas que cada comprador ha adquirido en total.
    private Map<String, Integer> entradasAdquiridas;


    // Entradas que cada comprador conserva actualmente.
    private Map<String, Integer> entradasEnPosesion;


    public VentaEntradas(int cantidadInicial) {


        if (cantidadInicial < 0) {
            throw new IllegalArgumentException(
                "La cantidad inicial no puede ser negativa."
            );
        }


        entradasDisponibles = cantidadInicial;
        entradasVendidas = 0;
        totalCompras = 0;
        totalCancelaciones = 0;


        entradasAdquiridas = new HashMap<>();
        entradasEnPosesion = new HashMap<>();
    }


    // Compra sincronizada.
    public synchronized boolean comprarEntrada(String comprador) {


        int adquiridas = entradasAdquiridas.getOrDefault(comprador, 0);


        // Cada comprador puede adquirir como máximo 4 entradas.
        if (adquiridas >= 4) {
            System.out.println(comprador +
                " alcanzó su límite de 4 entradas.");
            return false;
        }


        if (entradasDisponibles <= 0) {
            System.out.println(comprador +
                " no pudo comprar: no hay entradas disponibles.");
            return false;
        }


        entradasDisponibles--;
        entradasVendidas++;
        totalCompras++;


        entradasAdquiridas.put(comprador, adquiridas + 1);


        int posesion = entradasEnPosesion.getOrDefault(comprador, 0);
        entradasEnPosesion.put(comprador, posesion + 1);


        System.out.println(comprador + " compró 1 entrada.");


        return true;
    }


    // Método de compatibilidad con las pruebas anteriores.
    public synchronized boolean comprarEntrada() {
        return comprarEntrada("Comprador general");
    }


    // Devolución sincronizada.
    public synchronized boolean cancelarCompra(
        String comprador, int cantidad) {


        if (cantidad <= 0) {
            System.out.println("Cantidad de devolución inválida.");
            return false;
        }


        int posesion = entradasEnPosesion.getOrDefault(comprador, 0);


        // Impide devolver entradas que ya no conserva.
        if (cantidad > posesion) {
            System.out.println(comprador +
                " no puede devolver " + cantidad +
                " entradas. Solo conserva " + posesion + ".");
            return false;
        }


        entradasEnPosesion.put(comprador, posesion - cantidad);


        entradasDisponibles += cantidad;
        entradasVendidas -= cantidad;
        totalCancelaciones += cantidad;


        System.out.println(comprador +
            " devolvió " + cantidad + " entrada(s).");


        return true;
    }


    public synchronized int getEntradasDisponibles() {
        return entradasDisponibles;
    }


    // Representa las ventas netas.
    public synchronized int getEntradasVendidas() {
        return entradasVendidas;
    }


    public synchronized int getTotalCompras() {
        return totalCompras;
    }


    public synchronized int getTotalCancelaciones() {
        return totalCancelaciones;
    }


    public synchronized int getEntradasAdquiridas(String comprador) {
        return entradasAdquiridas.getOrDefault(comprador, 0);
    }
}