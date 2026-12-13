// Implementación: interfaz que deben cumplir todos los dispositivos.
export interface Dispositivo {
    encender(): void;
    apagar(): void;
    cambiarVolumen(volumen: number): void;
}
