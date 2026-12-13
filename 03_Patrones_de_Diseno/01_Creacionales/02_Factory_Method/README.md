# Factory Method (Java)

*Expuso: Pame (sin patrón) y Alexa (con patrón)*

Delega en subclases la decisión de qué objeto crear.

**1_Sin_Patron:** `Nivel` decide con `if/else` qué enemigo crear; un nivel nuevo obliga a modificarlo.

**2_Con_Patron:** `Nivel` declara el método fábrica `crearEnemigo()` y cada subclase (`NivelBosque`, `NivelCastillo`, `NivelVolcan`) crea su propio enemigo.

## Cómo ejecutar

Desde esta carpeta:

```bash
cd 1_Sin_Patron   # o 2_Con_Patron
javac -encoding UTF-8 -d bin src/*.java
java -cp bin App
```
