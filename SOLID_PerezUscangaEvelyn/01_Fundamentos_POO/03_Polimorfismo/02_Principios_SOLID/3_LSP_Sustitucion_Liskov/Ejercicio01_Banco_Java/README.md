# LSP: sistema bancario (Java)

*Expuso: Evelyn*

**1_No_Cumple:** `CuentaBancaria` declara `pagarDeuda()`, pero solo `CuentaCredito` puede hacerlo; `CuentaAhorro` y `CuentaCorriente` lanzan `UnsupportedOperationException`. El programa lo demuestra al final.

**2_Cumple:** `CuentaBancaria` es abstracta y solo tiene lo que todas las cuentas pueden hacer (depositar, retirar, consultar saldo, calcular intereses). Las operaciones de deuda se mueven a la interfaz `OperacionesCredito`, que solo implementa `CuentaCredito`. El método `probarCuenta()` recibe cualquier cuenta y funciona con las tres.

| Cuenta | Interés | Regla de retiro |
| :-- | :-- | :-- |
| Ahorro | 5 % sobre saldo | no puede quedar en negativo |
| Corriente | 2 % sobre el sobregiro | hasta el límite de sobregiro |
| Crédito | 3 % sobre la deuda | hasta el límite de crédito |

## Cómo ejecutar

Desde esta carpeta:

```bash
cd 1_No_Cumple   # o 2_Cumple
javac -encoding UTF-8 -d bin src/*.java
java -cp bin SistemaBancario
```
