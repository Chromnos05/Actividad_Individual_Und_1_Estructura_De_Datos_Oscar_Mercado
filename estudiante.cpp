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
    // Instancias con datos ficticios
    Estudiante e1 = {"Ana García", 20, 9.5f};
    Estudiante e2 = {"Luis Pérez", 22, 8.7f};
    Estudiante e3 = {"María López", 19, 9.1f};

    return 0;
}