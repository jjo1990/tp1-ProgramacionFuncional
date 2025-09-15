package org.example;

public class Alumno {
    public String nombre;
    public double nota;
    public String curso;

    public Alumno() {
    }

    public Alumno(String nombre, double nota, String curso) {
        this.nombre = nombre;
        this.nota = nota;
        this.curso = curso;
    }

    public String getNombre() {
        return nombre;
    }

    public double getNota() {
        return nota;
    }

    public String getCurso() {
        return curso;
    }
    public String toString() {
        return "Nombre: " + nombre + ", Nota: " + nota + ", Curso: " + curso;
    }
}
