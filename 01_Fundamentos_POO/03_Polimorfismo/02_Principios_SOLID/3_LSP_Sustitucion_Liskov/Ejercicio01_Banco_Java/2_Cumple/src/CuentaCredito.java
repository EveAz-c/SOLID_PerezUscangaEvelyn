
public class CuentaCredito extends CuentaBancaria implements OperacionesCredito{
    private double limiteCredito;
    private double deuda;
    private double tasaInteres;

    public CuentaCredito(String numeroCuenta, double limiteCredito){
        super(numeroCuenta, 0);
        if (limiteCredito <= 0){
            throw new IllegalArgumentException("El limite debe ser mayor a 0");
        }
        this.limiteCredito = limiteCredito;
        this.deuda = 0;
        this.tasaInteres = 0.03;
    }
    @Override 
    public void retirar(double cantidad){
        validarCantidad(cantidad);
        if (deuda + cantidad > limiteCredito){
            throw new IllegalArgumentException("La operacion excede el limite");
        }
        deuda += cantidad;
    }
    /*
     * Un depósito en la tarjeta es un abono a la deuda.
     * No lanza excepción si no hay deuda, para respetar el contrato
     * de CuentaBancaria.depositar (LSP).
     */
    @Override 
    public void depositar(double cantidad){
        validarCantidad(cantidad);
        deuda -= Math.min(cantidad, deuda);
    }
    @Override 
    public double consultarSaldo(){
        return limiteCredito - deuda;
    }
    @Override 
    public double calcularIntereses(){
        if(deuda == 0){
            return 0;
        }
        return deuda * tasaInteres;
    }
    @Override 
    public void pagarDeuda(double cantidad){
        validarCantidad(cantidad);
        if (deuda == 0){
            throw new IllegalArgumentException("No existe una deuda pendiente");
        }
        if(cantidad > deuda){
            cantidad = deuda;
        }
        deuda -= cantidad;
    }
    @Override
    public double consultarDeuda(){
        return deuda;
    }
    @Override
    public double consultarCreditoDisponible(){
        return limiteCredito - deuda;
    }
}
