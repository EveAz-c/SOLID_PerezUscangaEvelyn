# SRP: Mario y los Goombas (Ruby)

*Expuso: Pako*

**1_No_Cumple:** las clases mezclan lógica de juego, impresión y sonido.

**2_Cumple:** cada clase tiene una sola razón para cambiar: `SistemaDeAudio`, `SistemaDePoderes`, `SistemaDePuntuacion` y `SistemaDeSalud` se separan de los datos (`Jugador`, `Moneda`, `Hongo`, `Goomba`, `Bowser`).

## Cómo ejecutar

Desde esta carpeta:

```bash
ruby 1_No_Cumple/srp.rb
ruby 2_Cumple/srp_corregido.rb
```
