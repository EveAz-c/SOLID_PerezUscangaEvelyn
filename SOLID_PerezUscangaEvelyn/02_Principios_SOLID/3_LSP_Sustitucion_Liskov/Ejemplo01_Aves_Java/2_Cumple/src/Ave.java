public abstract class Ave {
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

    // Comportamiento que SÍ comparten todas las aves.
    public abstract String moverse();
}
