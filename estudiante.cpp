//Definicion de un struct para un estudiante en C++

#include <iostream>
#include <string>

using namespace std;

struct Estudiante {
    string nombre;
    int edad;
    float promedio;
};

// Función de búsqueda lineal para encontrar un estudiante por su nombre
int buscarEstudiante(Estudiante arreglo[], int tam, string nombreBuscado) {
    for (int i = 0; i < tam; i++) {
        if (arreglo[i].nombre == nombreBuscado) {
            return i; // Retorna el índice si lo encuentra
        }
    }
    return -1; // Retorna -1 si no lo encuentra
}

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

    // Ejemplo de búsqueda lineal
    string nombreABuscar = "Luis Pérez";
    int indice = buscarEstudiante(lista, 3, nombreABuscar);

    if (indice != -1) {
        cout << "\nEstudiante encontrado: " << lista[indice].nombre 
             << ", Edad: " << lista[indice].edad << endl;
    } else {
        cout << "\nEstudiante \"" << nombreABuscar << "\" no encontrado." << endl;
    }

    return 0;
}

