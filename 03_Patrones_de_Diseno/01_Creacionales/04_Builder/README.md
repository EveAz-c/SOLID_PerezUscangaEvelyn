# Builder (C#)

Construye objetos complejos paso a paso.

**1_Sin_Patron:** muestra los problemas de no usarlo: constructor telescópico, una subclase por cada combinación, casas inconsistentes (sin techo pero con alberca) y código de construcción duplicado.

**2_Con_Patron:** `ICasaBuilder` define los pasos, `CasaBuilder` y `CasaBuilderModerna` los implementan, y el `Director` arma casas predefinidas (básica y de lujo).

## Cómo ejecutar

Desde esta carpeta:

```bash
cd 1_Sin_Patron   # o 2_Con_Patron
dotnet run
```

> Requiere el SDK de .NET 10 (`TargetFramework` = `net10.0` en el `.csproj`).
