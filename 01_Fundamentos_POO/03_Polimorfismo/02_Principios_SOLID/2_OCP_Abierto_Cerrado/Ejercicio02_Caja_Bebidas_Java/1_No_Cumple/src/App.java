public class App {
    public static void main(String[] args) throws Exception {
        Caja caja = new Caja();
        VerificadorEdad edad = new VerificadorEdad();
        GeneradorEtiqueta etiqueta= new GeneradorEtiqueta();
        CalculadoraDescuento descuento = new CalculadoraDescuento();

        String[] bebidas = {"agua", "refresco", "tepache", "cerveza"};
        double subtotal = 0;

        for(String bebida: bebidas){
            double precioBebida = caja.calcularPrecio(bebida, 25);
            System.out.println(etiqueta.generarEtiqueta(bebida)+ " -> $" + String.format("%.2f", precioBebida) +" | Requiere INE: "+ edad.requiereINE(bebida));
            subtotal += precioBebida;
        }
        System.out.println("Subtotal: $" + String.format("%.2f", subtotal));
        System.out.println("Descuento de navidad.");
        System.out.println("Total: $" + String.format("%.2f", descuento.aplicarDescuento("descuento navidad", subtotal)));
    }
}
