//Definicion de un struct para un estudiante en C++

#include <iostream>
#include <string>

using namespace std;

struct Estudiante {
    string nombre;
    int edad;
    float promedio;
};

int main() {
    // Arreglo de instancias
    Estudiante lista[] = {
        {"Ana García", 20, 9.5f},
        {"Luis Pérez", 22, 8.7f},
        {"María López", 19, 9.1f}
    };

    // Recorrido del arreglo para mostrar los datos
    for (int i = 0; i < 3; i++) {
        cout << "Nombre: " << lista[i].nombre 
             << ", Edad: " << lista[i].edad 
             << ", Promedio: " << lista[i].promedio << endl;
    }

    return 0;
}

