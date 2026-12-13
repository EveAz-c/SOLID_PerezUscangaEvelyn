# Bridge (TypeScript)

Separa una abstracción de su implementación para que cambien por separado. `ControlRemoto` (abstracción) trabaja con cualquier `Dispositivo` (implementación: `Tv`, `Radio`). `ControlRemotoAvanzado` agrega `mute()` sin tocar los dispositivos.

## Cómo ejecutar

Desde esta carpeta:

```bash
npx tsc --outDir dist index.ts && node dist/index.js
```
