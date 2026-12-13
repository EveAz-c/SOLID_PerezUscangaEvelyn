#include <iostream>
#include <string>
using namespace std;

class Animal {
    public:
        string nombre;

        Animal(string nombre) : nombre(nombre) {
            cout << "Constructor de Animal (" << nombre << ")" << endl;
        }

        virtual void andar() {
            cout << nombre << " está andando" << endl;
        }

        virtual ~Animal() {}
};

// ===== Herencia simple =====
class Perro : public Animal {
    public:
        Perro(string nombre) : Animal(nombre) {}

        void ladrar() {
            cout << nombre << " está ladrando" << endl;
        }

        void andar() override {
            cout << nombre << " está corriendo" << endl;
        }
};

// ===== Herencia múltiple (herencia virtual para evitar el problema del diamante) =====
class Volador : virtual public Animal {
    public:
        Volador(string nombre) : Animal(nombre) {}

        void volar() {
            cout << nombre << " está volando" << endl;
        }
};

class Nadador : virtual public Animal {
    public:
        Nadador(string nombre) : Animal(nombre) {}

        void nadar() {
            cout << nombre << " está nadando" << endl;
        }
};

class Pato : public Volador, public Nadador {
    public:
        // Con herencia virtual, la clase más derivada construye a Animal una sola vez.
        Pato(string nombre) : Animal(nombre), Volador(nombre), Nadador(nombre) {}

        void graznar() {
            cout << nombre << " está graznando" << endl;
        }
};

int main() {
    cout << "--- Herencia simple ---" << endl;
    Perro perro1("Pako");
    perro1.ladrar();
    perro1.andar();

    cout << "\n--- Herencia múltiple ---" << endl;
    Pato pato1("Justin");
    pato1.andar();
    pato1.volar();
    pato1.nadar();
    pato1.graznar();

    cout << "\n--- Clases intermedias ---" << endl;
    Volador volador("Vane");
    Nadador nadador("Alexa");
    volador.volar();
    nadador.nadar();

    return 0;
}
