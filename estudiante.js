//Definicion de un struct para un estudiante en JavaScript

class Estudiante {
    constructor(nombre, edad, promedio) {
        this.nombre = nombre;
        this.edad = edad;
        this.promedio = promedio;
    }
}

// Arreglo de instancias con datos ficticios
const estudiantes = [
    new Estudiante("Ana García", 20, 9.5),
    new Estudiante("Luis Pérez", 22, 8.7),
    new Estudiante("María López", 19, 9.1)
];

// Función de búsqueda lineal por nombre
function buscarEstudiante(arreglo, nombreBuscado) {
    for (let i = 0; i < arreglo.length; i++) {
        if (arreglo[i].nombre === nombreBuscado) {
            return arreglo[i]; // Retorna el objeto encontrado
        }
    }
    return null; // Retorna null si no se encuentra
}

// Ejemplo de búsqueda
const nombreABuscar = "Luis Pérez";
const encontrado = buscarEstudiante(estudiantes, nombreABuscar);

if (encontrado) {
    console.log(`\nEstudiante encontrado: ${encontrado.nombre}, Edad: ${encontrado.edad}`);
} else {
    console.log(`\nEstudiante "${nombreABuscar}" no encontrado.`);
}

