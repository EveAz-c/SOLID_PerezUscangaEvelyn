# Principios SOLID y Patrones de Diseño

Ejercicios de la materia **Tecnologías para la Construcción de Software**.

**Evelyn Pérez Uscanga** · Ingeniería de Software, grupo LIS-501 · Universidad Veracruzana, región Coatzacoalcos-Minatitlán

Cada carpeta tiene su propio `README.md` con la explicación y los comandos para ejecutarla. Cuando hay dos versiones, la primera muestra el problema y la segunda la solución:

- `1_No_Cumple/` y `2_Cumple/` en los principios SOLID.
- `1_Sin_Patron/` y `2_Con_Patron/` en los patrones.

---

## 01 · Fundamentos de POO

| Tema | Ejercicio | Lenguaje | Expuso |
| :-- | :-- | :-- | :-- |
| Clases abstractas e interfaces | [Personajes](01_Fundamentos_POO/01_Clases_Abstractas_e_Interfaces/Ejercicio01_Personajes_CSharp) | C# | Ezequiel |
| | [Minecraft](01_Fundamentos_POO/01_Clases_Abstractas_e_Interfaces/Ejercicio02_Minecraft_Java) | Java | Miguel |
| | [Personajes](01_Fundamentos_POO/01_Clases_Abstractas_e_Interfaces/Ejercicio03_Personajes_Python) | Python | Jessica |
| Herencia | [Herencia simple y múltiple](01_Fundamentos_POO/02_Herencia/Ejercicio01_Herencia_Simple_y_Multiple_Cpp) | C++ | Ferrer |
| | [Dispositivos con mixins](01_Fundamentos_POO/02_Herencia/Ejercicio02_Dispositivos_Mixins_Python) | Python | Omar |
| Polimorfismo | [Métodos de pago](01_Fundamentos_POO/03_Polimorfismo/Ejercicio01_Metodos_de_Pago_Java) | Java | Mateos |
| | [Contenedores (MiVector)](01_Fundamentos_POO/03_Polimorfismo/Ejercicio02_Contenedores_Cpp) | C++ | Altair |

## 02 · Principios SOLID

| Principio | Ejercicio | Lenguaje | Expuso |
| :-- | :-- | :-- | :-- |
| **S** · Responsabilidad única ([apuntes](02_Principios_SOLID/1_SRP_Responsabilidad_Unica/APUNTES.md)) | [Mario y los Goombas](02_Principios_SOLID/1_SRP_Responsabilidad_Unica/Ejercicio01_Ruby) | Ruby | Pako |
| | [Club deportivo](02_Principios_SOLID/1_SRP_Responsabilidad_Unica/Ejercicio02_TypeScript) | TypeScript | Omar |
| **O** · Abierto/cerrado | [Omnitrix](02_Principios_SOLID/2_OCP_Abierto_Cerrado/Ejercicio01_Omnitrix_CSharp) | C# | Harry |
| | [Caja de bebidas](02_Principios_SOLID/2_OCP_Abierto_Cerrado/Ejercicio02_Caja_Bebidas_Java) | Java | Justin |
| **L** · Sustitución de Liskov | [Aves](02_Principios_SOLID/3_LSP_Sustitucion_Liskov/Ejemplo01_Aves_Java) | Java | — |
| | [Subtipos T, S1, S2](02_Principios_SOLID/3_LSP_Sustitucion_Liskov/Ejemplo02_Subtipos_T_S1_S2_Java) | Java | — |
| | [Sistema bancario](02_Principios_SOLID/3_LSP_Sustitucion_Liskov/Ejercicio01_Banco_Java) | Java | Evelyn |
| **I** · Segregación de interfaces ([apuntes](02_Principios_SOLID/4_ISP_Segregacion_Interfaces/APUNTES.md)) | [La vecindad del Chavo](02_Principios_SOLID/4_ISP_Segregacion_Interfaces/Ejercicio01_Vecindad_Java) | Java | Angel y Mar |
| **D** · Inversión de dependencias ([apuntes](02_Principios_SOLID/5_DIP_Inversion_Dependencias/APUNTES.md)) | [Servicio de pagos](02_Principios_SOLID/5_DIP_Inversion_Dependencias/Ejercicio01_Pagos_Go) | Go | Kat y Sanji |

## 03 · Patrones de diseño

### Creacionales

| Patrón | Ejemplo | Lenguaje |
| :-- | :-- | :-- |
| [Singleton](03_Patrones_de_Diseno/01_Creacionales/01_Singleton) | Almacén central de una tienda | C# |
| [Factory Method](03_Patrones_de_Diseno/01_Creacionales/02_Factory_Method) | Niveles que crean su propio enemigo | Java |
| [Abstract Factory](03_Patrones_de_Diseno/01_Creacionales/03_Abstract_Factory) | Muebles modernos y victorianos | C# |
| [Builder](03_Patrones_de_Diseno/01_Creacionales/04_Builder) | Construcción de casas | C# |
| [Prototype](03_Patrones_de_Diseno/01_Creacionales/05_Prototype) | Clonación de naves espaciales | Java |
| [Object Pool](03_Patrones_de_Diseno/01_Creacionales/06_Object_Pool) | Pool de conexiones | C# |

### Estructurales

| Patrón | Ejemplo | Lenguaje |
| :-- | :-- | :-- |
| [Adapter](03_Patrones_de_Diseno/02_Estructurales/01_Adapter) | Pagos heredados → facturación | C++ y Python |
| [Bridge](03_Patrones_de_Diseno/02_Estructurales/02_Bridge) | Control remoto para TV y radio | TypeScript |
| [Composite](03_Patrones_de_Diseno/02_Estructurales/03_Composite) | Cajas dentro de cajas | C# |
| [Decorator](03_Patrones_de_Diseno/02_Estructurales/04_Decorator) | Taquería con extras | Python |
| [Facade](03_Patrones_de_Diseno/02_Estructurales/05_Facade) | Cine en casa · Sistema de seguridad | C# |
| [Flyweight](03_Patrones_de_Diseno/02_Estructurales/06_Flyweight) | Bosque de árboles | C++ |
| [Proxy](03_Patrones_de_Diseno/02_Estructurales/07_Proxy) | Videos · Reportes con permisos | C# y Dart |

### De comportamiento

| Patrón | Ejemplo | Lenguaje |
| :-- | :-- | :-- |
| [Chain of Responsibility](03_Patrones_de_Diseno/03_Comportamiento/01_Chain_of_Responsibility) | Aprobación de gastos | C# |
| [Command](03_Patrones_de_Diseno/03_Comportamiento/02_Command) | Control remoto con deshacer | C# |
| [Interpreter](03_Patrones_de_Diseno/03_Comportamiento/03_Interpreter) | Calculadora de expresiones | C# |
| [Iterator](03_Patrones_de_Diseno/03_Comportamiento/04_Iterator) | Playlist | C# |
| [Mediator](03_Patrones_de_Diseno/03_Comportamiento/05_Mediator) | Sala de chat | C# |
| [Observer](03_Patrones_de_Diseno/03_Comportamiento/06_Observer) | Precio de acciones | C# |
| [State](03_Patrones_de_Diseno/03_Comportamiento/07_State) | Estados de un pedido | C# |
| [Strategy](03_Patrones_de_Diseno/03_Comportamiento/08_Strategy) | Tipos de envío | C# |
| [Template Method](03_Patrones_de_Diseno/03_Comportamiento/09_Template_Method) | Preparar té y café | C# |
| [Visitor](03_Patrones_de_Diseno/03_Comportamiento/10_Visitor) | Impuestos y exportación | C# |

---

## Requisitos

| Lenguaje | Herramienta |
| :-- | :-- |
| C# | SDK de .NET 10 → `dotnet run` |
| Java | JDK 11 o superior → `javac` / `java` |
| Python | Python 3.10 o superior (Tkinter para el ejercicio de mixins) |
| C++ | `g++` con C++17 |
| TypeScript | Node.js y `npx tsc` |
| Ruby | Ruby 3 |
| Go | Go 1.21 o superior |
| Dart | Dart SDK 3 |
