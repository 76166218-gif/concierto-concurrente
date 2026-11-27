import java.util.concurrent.CyclicBarrier;


public class Comprador extends Thread {


    private String nombre;
    private VentaEntradas venta;


    private int comprasIniciales;
    private int devoluciones;
    private int segundaCompra;


    private int comprasExitosas = 0;


    private CyclicBarrier barreraFase1;
    private CyclicBarrier barreraFase2;
    private CyclicBarrier barreraFase3;


    // Constructor para la nueva simulación.
    public Comprador(
        String nombre,
        VentaEntradas venta,
        int comprasIniciales,
        int devoluciones,
        int segundaCompra,
        CyclicBarrier barreraFase1,
        CyclicBarrier barreraFase2,
        CyclicBarrier barreraFase3
    ) {
        this.nombre = nombre;
        this.venta = venta;
        this.comprasIniciales = comprasIniciales;
        this.devoluciones = devoluciones;
        this.segundaCompra = segundaCompra;


        this.barreraFase1 = barreraFase1;
        this.barreraFase2 = barreraFase2;
        this.barreraFase3 = barreraFase3;
    }


    // Constructor compatible con las pruebas anteriores.
    public Comprador(String nombre, VentaEntradas venta) {
        this.nombre = nombre;
        this.venta = venta;
    }


    @Override
    public void run() {


        // Compatibilidad con la simulación anterior.
        if (barreraFase1 == null) {
            while (venta.comprarEntrada(nombre)) {
                comprasExitosas++;
            }
            return;
        }


        try {


            // FASE 1: Compras iniciales.
            for (int i = 0; i < comprasIniciales; i++) {
                if (venta.comprarEntrada(nombre)) {
                    comprasExitosas++;
                }
            }


            barreraFase1.await();


            // FASE 2: Cancelaciones.
            if (devoluciones > 0) {
                venta.cancelarCompra(nombre, devoluciones);
            }


            barreraFase2.await();


            // FASE 3: Segunda compra.
            for (int i = 0; i < segundaCompra; i++) {
                if (venta.comprarEntrada(nombre)) {
                    comprasExitosas++;
                }
            }


            barreraFase3.await();


        } catch (Exception e) {
            System.out.println(nombre +
                ": error durante la simulación: " + e.getMessage());
        }
    }


    public int getComprasExitosas() {
        return comprasExitosas;
    }
}