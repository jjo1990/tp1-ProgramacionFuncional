package org.example;


import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {

        List<Alumno>alumnos = new ArrayList<>();

        Alumno a1=new Alumno("juan",3.6,"matematica");
        Alumno a2=new Alumno("pedro",8.6,"programacion");
        Alumno a3=new Alumno("carlos",9.0,"base de datos");
        Alumno a4=new Alumno("rodrigo",7.7,"metodologia");

        alumnos.add(a1);
        alumnos.add(a2);
        alumnos.add(a3);
        alumnos.add(a4);

        List<String> aprobados = alumnos.stream()
                .filter(a -> a.getNota()>=7)
                .map(a-> a.getNombre().toUpperCase())
                .sorted()
                .toList();
        System.out.println(aprobados);

        double promedio= alumnos.stream()
                .mapToDouble(Alumno::getNota)
                .average()
                .orElse(0.0);
        System.out.println(promedio);

        //resumen
        //groupingBy clasifica a los alumnos en grupos (por curso).
        //
        //El resultado es un diccionario (Map) donde cada curso tiene asociada la lista de alumnos que pertenecen a él.
        //
        //Después los imprimís con un forEach.
        Map<String, List<Alumno>> alumnosPorCurso = alumnos.stream()
                .collect(Collectors.groupingBy(Alumno::getCurso));

        alumnosPorCurso.forEach((curso, lista) ->
                System.out.println(curso + " -> " + lista));

        //obtiene los mejores 3 promedios

        List<Alumno> top3 = alumnos.stream()
                .sorted(Comparator.comparingDouble(Alumno::getNota).reversed()) // sorted() ordena la stream
                                                                                // Comparator.comparingDouble(Alumno::getNota) dice: “ordená según la nota del alumno (double)”.
                                                                                //.reversed() invierte el orden → de mayor a menor.
                .limit(3) // tomar los primeros 3
                .toList();

        System.out.println("Top 3: " + top3);

    }
}