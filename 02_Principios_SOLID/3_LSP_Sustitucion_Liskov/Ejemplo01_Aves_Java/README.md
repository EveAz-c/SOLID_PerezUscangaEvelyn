# LSP: aves que vuelan y aves que no (Java)

**1_No_Cumple:** `Ave` tiene `volar()`, así que `Pinguino` hereda algo que no puede hacer y lanza una excepción cuando se usa como `Ave`.

**2_Cumple:** `Ave` solo define lo que comparten todas (`moverse()`). Las que vuelan heredan de `AveVoladora`; `Pinguino` nada. Cualquier `Ave` puede sustituir a la base sin romper nada.

## Cómo ejecutar

Desde esta carpeta:

```bash
cd 1_No_Cumple   # o 2_Cumple
javac -encoding UTF-8 -d bin src/*.java
java -cp bin Main
```
