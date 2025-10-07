package com.yaninaconejeros.peliculas_y_directores_spring_boot;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import java.util.HashMap;

@RestController
public class ControladorPeliculas {

    private static HashMap<String, String> listaPeliculas = new HashMap<>();

    public ControladorPeliculas() {
        listaPeliculas.put("Winnie the Pooh", "Don Hall");
        listaPeliculas.put("El zorro y el sabueso", "Ted Berman");
        listaPeliculas.put("Tarzán", "Kevin Lima");
        listaPeliculas.put("Mulán", "Barry Cook");
        listaPeliculas.put("Oliver", "Kevin Lima");
        listaPeliculas.put("Big Hero 6", "Don Hall");
    }

    @GetMapping("/peliculas")
    public String obtenerTodasLasPeliculas() {
        StringBuilder resultado = new StringBuilder("Películas disponibles:\n");
        for (String pelicula : listaPeliculas.keySet()) {
            resultado.append(pelicula).append(" - Director: ").append(listaPeliculas.get(pelicula)).append("\n");
        }
        return resultado.toString();
    }

    @GetMapping("/peliculas/{nombre}")
    public String obtenerPeliculaPorNombre(@PathVariable String nombre) {
        if (listaPeliculas.containsKey(nombre)) {
            return "Película: " + nombre + ", Director: " + listaPeliculas.get(nombre);
        } else {
            return "La película no se encuentra en nuestra lista.";
        }
    }

    @GetMapping("/peliculas/director/{nombre}")
    public String obtenerPeliculasPorDirector(@PathVariable String nombre) {
        StringBuilder resultado = new StringBuilder();
        boolean encontrado = false;

        for (String pelicula : listaPeliculas.keySet()) {
            if (listaPeliculas.get(pelicula).equals(nombre)) {
                resultado.append(pelicula).append(" - ").append(nombre).append("\n");
                encontrado = true;
            }
        }

        if (!encontrado) {
            return "No contamos con películas con ese director en nuestra lista.";
        }

        return "Películas del director " + nombre + ":\n" + resultado.toString();
    }
}
