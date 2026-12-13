# DIP: servicio de pagos (Go)

*Expuso: Kat (no cumple) y Sanji (cumple)*

**1_No_Cumple:** `ServicioPago` crea y usa directamente `ClienteStripe` y `NotificadorSengrid`; cambiar de proveedor obliga a modificar el servicio.

**2_Cumple:** el servicio depende de las interfaces `PasarelaPago` y `EmisorComprobante`. Los adaptadores (Mercado Pago, Twilio) o los simuladores de prueba se inyectan desde `main.go`. Ver [APUNTES.md](../APUNTES.md).

## Cómo ejecutar

Desde esta carpeta:

```bash
cd 1_No_Cumple && go run maloDIP.go
cd 2_Cumple && go run .
```
