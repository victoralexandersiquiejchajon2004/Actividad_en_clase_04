/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package main;


import java.util.*;

public class main {
    public static void main(String[] args) {
        
        Estudiante e1 = new Estudiante("A001", "Luis", 20);
        Estudiante e2 = new Estudiante("A002", "Ana", 22);
        Estudiante e3 = new Estudiante("A003", "Carlos", 21);
        Estudiante e4 = new Estudiante("A001", "Luis", 20); 
        Estudiante e5 = new Estudiante("A004", "Beatriz", 19);

        // Repositorio
        Repositorio<Estudiante> repo = new Repositorio<>();
        List<Estudiante> todos = Arrays.asList(e1, e2, e3, e4, e5);
        todos.forEach(repo::agregar);

        System.out.println("=== Listado inicial del repositorio ===");
        repo.listar().forEach(System.out::println);

        // HashMap: búsqueda por carnet
        Map<String, Estudiante> mapa = new HashMap<>();
        repo.listar().forEach(e -> mapa.put(e.getCarnet(), e));

        System.out.println("\n=== Búsqueda en HashMap ===");
        String carnetBuscar = "A002";
        System.out.println(mapa.containsKey(carnetBuscar)
            ? "Encontrado: " + mapa.get(carnetBuscar)
            : "No existe");

        // HashSet: control de duplicados
        Set<Estudiante> conjunto = new HashSet<>(repo.listar());
        System.out.println("\n=== HashSet (únicos) === Tamaño: " + conjunto.size());
        conjunto.forEach(System.out::println);

        // Ordenar por nombre (Comparable)
        List<Estudiante> porNombre = new ArrayList<>(repo.listar());
        Collections.sort(porNombre);
        System.out.println("\n=== Ordenados por nombre ===");
        porNombre.forEach(e -> System.out.println(e.getNombre()));

        // Ordenar por edad (Comparator)
        porNombre.sort(Comparator.comparingInt(Estudiante::getEdad));
        System.out.println("\n=== Ordenados por edad ===");
        porNombre.forEach(e -> System.out.println(e.getNombre() + " - " + e.getEdad()));

        // TreeMap: claves ordenadas
        TreeMap<String, Estudiante> tree = new TreeMap<>(mapa);
        System.out.println("\n=== TreeMap: keySet() ===");
        tree.keySet().forEach(System.out::println);

        System.out.println("\n=== TreeMap: entrySet() ===");
        tree.forEach((k, v) -> System.out.println(k + " → " + v.getNombre()));
    }
}
