package com.example.parcial1edwins.helpers;

import org.json.JSONException;
import org.json.JSONObject;

public class JsonHelper {

    public static String crearJSON(

            String nombre,

            String apellido,

            String cip,

            String cargo,

            String edificio,

            String dia,

            String hora,

            String descripcion,

            String foto1
    ){

        JSONObject json = new JSONObject();

        try {

            json.put("nombre", nombre);

            json.put("apellido", apellido);

            json.put("cip", cip);

            json.put("cargo", cargo);

            json.put("edificio", edificio);

            json.put("dia", dia);

            json.put("hora", hora);

            json.put("descripcion", descripcion);

            json.put("foto1", foto1);

        } catch (JSONException e) {

            e.printStackTrace();
        }

        return json.toString();
    }
}