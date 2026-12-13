# SRP: suscripciones de un club deportivo (TypeScript)

*Expuso: Omar*

**1_No_Cumple:** `Cliente` valida datos, guarda en la base de datos, envía el correo y genera el ticket.

**2_Cumple:** cada tarea se separa en su propia clase (`Validadora`, `RepositorioBD`, `ServicioCorreo`, `Facturadora`) y `ServicioDeportivo` las coordina.

## Cómo ejecutar

Desde esta carpeta:

```bash
npx tsc --outDir dist 1_No_Cumple/srp.ts && node dist/srp.js
npx tsc --outDir dist 2_Cumple/srp_refactorizado.ts && node dist/srp_refactorizado.js
```
