# OCP: caja de bebidas (Java)

*Expuso: Justin*

**1_No_Cumple:** la caja usa `if` por tipo de bebida y de descuento; cada variante nueva obliga a editar clases existentes.

**2_Cumple:** `Bebida` y `Descuento` son abstracciones; para agregar una bebida o un descuento se crea una clase nueva. Ver [APUNTES.md](APUNTES.md).

## Cómo ejecutar

Desde esta carpeta:

```bash
cd 1_No_Cumple   # o 2_Cumple
javac -encoding UTF-8 -d bin src/*.java
java -cp bin App
```
