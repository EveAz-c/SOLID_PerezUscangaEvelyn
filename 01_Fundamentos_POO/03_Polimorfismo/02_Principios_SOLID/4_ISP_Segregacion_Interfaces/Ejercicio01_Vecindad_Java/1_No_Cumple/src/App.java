public class App {
    // Llama a una acción y muestra el error si el personaje no puede hacerla.
    private static void intentar(Runnable accion) {
        try {
            accion.run();
        } catch (UnsupportedOperationException e) {
            System.out.println("   [ISP violado] " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        DonRamon ramon = new DonRamon();
        DonaFlorinda florinda = new DonaFlorinda();
        Nono nono = new Nono();

        System.out.println("=== LA VECINDAD DEL CHAVO ===");
        System.out.println("Todos implementan AccionesPersonaje, aunque no usen todos sus métodos:\n");

        System.out.println("-- Don Ramón --");
        intentar(ramon::darGolpe);
        intentar(ramon::pagarRenta);
        intentar(ramon::cobrarRenta);
        intentar(ramon::jugar);
        intentar(ramon::llorar);

        System.out.println("-- Doña Florinda --");
        intentar(florinda::darGolpe);
        intentar(florinda::pagarRenta);
        intentar(florinda::cobrarRenta);
        intentar(florinda::jugar);
        intentar(florinda::llorar);

        System.out.println("-- Ñoño --");
        intentar(nono::darGolpe);
        intentar(nono::pagarRenta);
        intentar(nono::cobrarRenta);
        intentar(nono::jugar);
        intentar(nono::llorar);
    }
}
