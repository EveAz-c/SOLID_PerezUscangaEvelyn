# Interpreter (C#)

Define una gramática y un intérprete para ella. El `Analizador` lee expresiones en notación postfija (por ejemplo `5 3 + 2 -`) y arma un árbol de `Numero`, `Variable`, `Suma`, `Resta` y `Multiplicacion` que se evalúa con un `Contexto`.

## Cómo ejecutar

Desde esta carpeta:

```bash
dotnet run
```

> Requiere el SDK de .NET 10 (`TargetFramework` = `net10.0` en el `.csproj`).
