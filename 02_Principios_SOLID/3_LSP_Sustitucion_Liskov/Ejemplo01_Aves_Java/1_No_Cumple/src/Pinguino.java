public class Pinguino extends Ave {
    public Pinguino(String nombre, int edad) {
        super(nombre, edad);
    }

    // Un pingüino no vuela: la subclase no puede cumplir el contrato de Ave.
    @Override
    public String volar() {
        throw new UnsupportedOperationException("Los pingüinos no pueden volar");
    }
}
