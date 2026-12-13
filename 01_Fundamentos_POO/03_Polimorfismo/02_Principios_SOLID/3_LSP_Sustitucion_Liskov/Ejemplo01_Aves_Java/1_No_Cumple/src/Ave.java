public class Ave {
    protected String nombre;
    protected int edad;

    public Ave(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }

    public String getNombre() {
        return nombre;
    }

    public int getEdad() {
        return edad;
    }

    // PROBLEMA DE LSP: la clase base asume que todas las aves vuelan.
    public String volar() {
        return "está volando";
    }
}
