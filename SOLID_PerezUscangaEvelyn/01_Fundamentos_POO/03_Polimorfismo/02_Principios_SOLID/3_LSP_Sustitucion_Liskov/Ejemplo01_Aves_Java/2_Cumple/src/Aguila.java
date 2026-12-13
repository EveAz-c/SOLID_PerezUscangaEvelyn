public class Aguila extends AveVoladora {
    public Aguila(String nombre, int edad) {
        super(nombre, edad);
    }

    @Override
    public String volar() {
        return "está volando muy alto";
    }
}
