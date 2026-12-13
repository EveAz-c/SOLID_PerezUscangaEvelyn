# Minecraft: clases abstractas e interfaces (Java)

*Expuso: Miguel*

La interfaz `ActivablePorRedstone` la implementan objetos muy distintos (`Piston`, `Puerta`, `Lampara`, `BloqueMusical`), que se activan con la misma palanca. `MobHostil` es una clase abstracta para `Zombie` y `Esqueleto`, que comparten vida y reaccionan distinto a la lava.

## Cómo ejecutar

Desde esta carpeta:

```bash
javac -encoding UTF-8 -d bin src/*.java
java -cp bin Main
```
