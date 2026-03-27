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

// Recorrer el arreglo para mostrar los datos
estudiantes.forEach(est => {
    console.log(`Nombre: ${est.nombre}, Edad: ${est.edad}, Promedio: ${est.promedio}`);
});
