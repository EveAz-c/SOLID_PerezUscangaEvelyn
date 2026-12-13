# Prototype (Java)

Crea copias de un objeto existente clonándolo.

**1_Sin_Patron:** las "copias" de la nave comparten el mismo motor, núcleo y lista de armas (copia superficial); al cambiar la potencia de una, cambian todas. Las identidades impresas lo muestran.

**2_Con_Patron:** cada clase implementa `Prototype` con `clonar()` y hace copia profunda; cada nave tiene sus propios objetos.

## Cómo ejecutar

Desde esta carpeta:

```bash
cd 1_Sin_Patron   # o 2_Con_Patron
javac -encoding UTF-8 -d bin src/*.java
java -cp bin App
```
