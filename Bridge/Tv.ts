export class Tv{
    private estaEncendido = false;
    private volumenActual = 10;

    encender() : void
    if(!this.estaEncendido){
        console.log("El televisor ya está encendido");
        return;
    {
        console.log("Televisor encendido");
        this.estaEncendido = true;
    }
}
}