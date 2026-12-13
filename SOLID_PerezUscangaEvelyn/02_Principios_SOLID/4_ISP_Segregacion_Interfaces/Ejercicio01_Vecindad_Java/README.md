# ISP: la vecindad del Chavo (Java)

*Expuso: Angel (no cumple) y Mar (cumple)*

**1_No_Cumple:** una sola interfaz gorda, `AccionesPersonaje`, obliga a todos a implementar golpear, pagar y cobrar renta, jugar y llorar; muchos métodos lanzan excepción.

**2_Cumple:** se divide en interfaces pequeñas (`Habitante`, `Inquilino`, `Nino`, `Educador`) y cada personaje implementa solo las que usa. Ver [APUNTES.md](../APUNTES.md).

## Cómo ejecutar

Desde esta carpeta:

```bash
cd 1_No_Cumple   # o 2_Cumple
javac -encoding UTF-8 -d bin src/*.java
java -cp bin App
```
