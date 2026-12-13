import { Dispositivo } from "./Dispositivo";

// Implementación concreta del puente
export class Tv implements Dispositivo {
    private estaEncendido = false;
    private volumenActual = 10;

    encender(): void {
        if (this.estaEncendido) {
            console.log("El televisor ya está encendido");
            return;
        }
        console.log("Encendiendo el televisor");
        this.estaEncendido = true;
    }

    apagar(): void {
        if (!this.estaEncendido) {
            console.log("El televisor ya está apagado");
            return;
        }
        console.log("Apagando el televisor");
        this.estaEncendido = false;
    }

    cambiarVolumen(volumen: number): void {
        if (!this.estaEncendido) {
            console.log("No se puede cambiar el volumen: el televisor está apagado");
            return;
        }
        this.volumenActual = volumen;
        console.log("Volumen del televisor: " + this.volumenActual);
    }
}
