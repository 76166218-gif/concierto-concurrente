import java.util.concurrent.CyclicBarrier;


public class Main {


    public static void mostrarEstado(
        String fase, VentaEntradas venta) {


        System.out.println("\n================================");
        System.out.println(fase);
        System.out.println("================================");


        System.out.println("Stock disponible: " +
            venta.getEntradasDisponibles());


        System.out.println("Ventas netas: " +
            venta.getEntradasVendidas());


        System.out.println("================================\n");
    }


    public static void main(String[] args) {


        // STOCK INICIAL.
        VentaEntradas venta = new VentaEntradas(6);


        // CANTIDADES CONFIGURADAS ANTES DE INICIAR.
        int compraInicial1 = 3;
        int compraInicial2 = 2;
        int compraInicial3 = 1;


        int devolucion1 = 2;
        int devolucion2 = 1;
        int devolucion3 = 0;


        int segundaCompra1 = 1;
        int segundaCompra2 = 1;
        int segundaCompra3 = 1;


        // Barreras para coordinar las tres fases.
        CyclicBarrier barreraFase1 = new CyclicBarrier(3, () -> {
            mostrarEstado("FASE 1: COMPRAS INICIALES", venta);
        });


        CyclicBarrier barreraFase2 = new CyclicBarrier(3, () -> {
            mostrarEstado("FASE 2: CANCELACIONES", venta);
        });


        CyclicBarrier barreraFase3 = new CyclicBarrier(3, () -> {
            mostrarEstado("FASE 3: SEGUNDA COMPRA", venta);


            System.out.println("RESULTADO FINAL");
            System.out.println("Compras realizadas: " +
                venta.getTotalCompras());


            System.out.println("Entradas canceladas: " +
                venta.getTotalCancelaciones());


            System.out.println("Entradas vendidas netas: " +
                venta.getEntradasVendidas());


            System.out.println("Entradas disponibles: " +
                venta.getEntradasDisponibles());


            System.out.println("\nENTRADAS ADQUIRIDAS POR COMPRADOR");


            System.out.println("Comprador 1: " +
                venta.getEntradasAdquiridas("Comprador 1"));


            System.out.println("Comprador 2: " +
                venta.getEntradasAdquiridas("Comprador 2"));


            System.out.println("Comprador 3: " +
                venta.getEntradasAdquiridas("Comprador 3"));
        });


        // CREACIÓN DE LOS TRES COMPRADORES.
        Comprador comprador1 = new Comprador(
            "Comprador 1", venta,
            compraInicial1, devolucion1, segundaCompra1,
            barreraFase1, barreraFase2, barreraFase3
        );


        Comprador comprador2 = new Comprador(
            "Comprador 2", venta,
            compraInicial2, devolucion2, segundaCompra2,
            barreraFase1, barreraFase2, barreraFase3
        );


        Comprador comprador3 = new Comprador(
            "Comprador 3", venta,
            compraInicial3, devolucion3, segundaCompra3,
            barreraFase1, barreraFase2, barreraFase3
        );


        // INICIAR LOS TRES HILOS.
        comprador1.start();
        comprador2.start();
        comprador3.start();


        try {
            comprador1.join();
            comprador2.join();
            comprador3.join();


        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Simulación interrumpida.");
        }
    }
}