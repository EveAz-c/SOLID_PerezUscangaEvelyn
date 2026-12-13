import { ControlRemoto } from "./ControlRemoto";
import { ControlRemotoAvanzado } from "./ControlRemotoAvanzado";
import { Radio } from "./Radio";
import { Tv } from "./Tv";

const television = new Tv();
const radio = new Radio();

console.log("--- Control básico con TV ---");
const controlTv = new ControlRemoto(television);
controlTv.encender();
controlTv.cambiarVolumen(70);
controlTv.apagar();

console.log("\n--- Control avanzado con radio ---");
const controlRadioPro = new ControlRemotoAvanzado(radio);
controlRadioPro.encender();
controlRadioPro.cambiarVolumen(85);
controlRadioPro.mute();
controlRadioPro.apagar();
