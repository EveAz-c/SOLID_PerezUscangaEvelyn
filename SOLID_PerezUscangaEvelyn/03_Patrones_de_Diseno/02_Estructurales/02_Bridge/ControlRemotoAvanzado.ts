import { ControlRemoto } from "./ControlRemoto";

// Abstracción refinada: agrega funciones sin tocar los dispositivos.
export class ControlRemotoAvanzado extends ControlRemoto {
    mute(): void {
        console.log("Silenciando...");
        this.dispositivo.cambiarVolumen(0);
    }
}
