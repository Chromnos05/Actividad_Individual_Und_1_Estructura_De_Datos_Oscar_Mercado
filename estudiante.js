//Definicion de un struct para un estudiante en JavaScript

class Estudiante {
    constructor(nombre, edad, promedio) {
        this.nombre = nombre;
        this.edad = edad;
        this.promedio = promedio;
    }
}

// Instancias con datos ficticios
const estudiante1 = new Estudiante("Ana García", 20, 9.5);
const estudiante2 = new Estudiante("Luis Pérez", 22, 8.7);
const estudiante3 = new Estudiante("María López", 19, 9.1);