public class Main {
    public static void main(String[] args) {
        Ave[] aves = {
            new Aguila("Águila Real", 5),
            new Pinguino("Pingüino Emperador", 3)
        };

        for (Ave ave : aves) {
            try {
                System.out.println(ave.getNombre() + " " + ave.volar());
            } catch (UnsupportedOperationException e) {
                System.out.println("LSP VIOLADO con " + ave.getNombre() + ": " + e.getMessage());
            }
        }
    }
}
