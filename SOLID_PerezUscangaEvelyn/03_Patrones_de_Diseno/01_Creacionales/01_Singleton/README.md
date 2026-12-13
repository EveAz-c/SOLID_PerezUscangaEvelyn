# Singleton (C#)

Garantiza una sola instancia compartida de una clase.

**1_Sin_Patron:** `Instancia` crea un almacén nuevo cada vez; el producto registrado no se encuentra al vender y `ReferenceEquals` da `False`.

**2_Con_Patron:** `AlmacenCentral` tiene constructor privado y una única instancia; inventario y ventas comparten el mismo almacén. Ver [APUNTES.md](APUNTES.md).

## Cómo ejecutar

Desde esta carpeta:

```bash
cd 1_Sin_Patron   # o 2_Con_Patron
dotnet run
```

> Requiere el SDK de .NET 10 (`TargetFramework` = `net10.0` en el `.csproj`).
