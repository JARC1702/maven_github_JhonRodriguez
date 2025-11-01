package org.example.cronometro;

import com.google.gson.Gson;

public class Datos {
    public static void main(String[] args) {

        Gson gson = new Gson();

        Usuario usuario = new Usuario("Juan", 30, "Madrid");

        String json = gson.toJson(usuario);

        System.out.println("Objeto Java creado: " + usuario);
        System.out.println("JSON generado: " + json);
    }
}