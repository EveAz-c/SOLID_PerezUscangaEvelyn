# Herencia simple y múltiple (C++)

*Expuso: Ferrer*

`Perro` hereda de `Animal` (herencia simple) y sobrescribe `andar()`. `Pato` hereda de `Volador` y `Nadador` (herencia múltiple); ambas usan `virtual public Animal` para que solo exista un `Animal` (el problema del diamante).

## Cómo ejecutar

Desde esta carpeta:

```bash
g++ -std=c++17 herencia.cpp -o herencia
./herencia
```
