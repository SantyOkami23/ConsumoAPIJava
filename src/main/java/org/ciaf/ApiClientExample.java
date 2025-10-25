package org.ciaf;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

/**
 * Ejemplo básico de consumo de una API REST (Reqres)
 * desde Java con enfoque de desarrollo.
 *
 * Este programa hace una petición GET a la URL:
 * https://reqres.in/api/users?page=2
 * y muestra el JSON que devuelve el servidor.
 */
public class ApiClientExample {
    public static void main(String[] args) {
        try {
            //  1. Crear el objeto URL con el endpoint del servicio que queremos consumir
            URL url = new URL("https://reqres.in/api/users?page=2");

            //  2. Abrir una conexión HTTP a esa URL
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();

            //  3. Definir el método de la petición (GET, POST, PUT, DELETE, etc.)
            connection.setRequestMethod("GET");

            //  4. Obtener el código de respuesta HTTP (por ejemplo, 200 = OK)
            int status = connection.getResponseCode();
            System.out.println("Código de respuesta: " + status);

            //  5. Crear un lector para leer la respuesta enviada por el servidor
            BufferedReader in = new BufferedReader(
                    new InputStreamReader(connection.getInputStream()));

            //  6. Leer línea por línea la respuesta y construir el texto completo (JSON)
            String inputLine;
            StringBuilder content = new StringBuilder();
            while ((inputLine = in.readLine()) != null) {
                content.append(inputLine);
            }

            // 🔹 7. Cerrar el flujo de lectura
            in.close();

            //  8. Cerrar la conexión HTTP
            connection.disconnect();

            //  9. Imprimir en consola la respuesta completa en formato JSON
            System.out.println("Respuesta del servidor:\n" + content.toString());

        } catch (Exception e) {
            //  10. Capturar y mostrar cualquier error (por ejemplo, fallo de conexión)
            e.printStackTrace();
        }
    }
}
