import { Dispositivo } from "./Dispositivo";

// Implementación concreta del puente
export class Radio implements Dispositivo {
    private estaEncendido = false;
    private volumenActual = 10;

    encender(): void {
        if (this.estaEncendido) {
            console.log("La radio ya está encendida");
            return;
        }
        console.log("Encendiendo la radio");
        this.estaEncendido = true;
    }

    apagar(): void {
        if (!this.estaEncendido) {
            console.log("La radio ya está apagada");
            return;
        }
        console.log("Apagando la radio");
        this.estaEncendido = false;
    }

    cambiarVolumen(volumen: number): void {
        if (!this.estaEncendido) {
            console.log("No se puede cambiar el volumen: la radio está apagada");
            return;
        }
        this.volumenActual = volumen;
        console.log("Volumen de la radio: " + this.volumenActual);
    }
}
