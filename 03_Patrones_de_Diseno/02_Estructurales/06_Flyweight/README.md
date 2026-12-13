# Flyweight (C++)

Comparte el estado común entre muchos objetos para ahorrar memoria. Muchos `Arbol` comparten un mismo `TipoArbol` (nombre, color y textura) y cada uno guarda únicamente su posición.

## Cómo ejecutar

Desde esta carpeta:

```bash
g++ -std=c++17 Flyweight.cpp -o flyweight
./flyweight
```
