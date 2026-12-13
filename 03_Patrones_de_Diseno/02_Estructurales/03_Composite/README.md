# Composite (C#)

Trata igual a objetos simples y a grupos de objetos. `Producto` (hoja) y `Box` (compuesto) implementan `IComponente`; el precio total de una caja suma lo que contiene, aunque haya cajas dentro de cajas. Diagrama: `diagramaCajas.png`.

## Cómo ejecutar

Desde esta carpeta:

```bash
dotnet run
```

> Requiere el SDK de .NET 10 (`TargetFramework` = `net10.0` en el `.csproj`).
