/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package registrodeUsuarios.model;

/**
 *
 * @author USUARIO
 */
public class GenerarCredenciales {

    public static String generarUsername(String nombre, String apellido) {
        String base = nombre.toLowerCase().trim() + "." + apellido.toLowerCase().trim();
        int numero = (int) (Math.random() * 900) + 100;
        return base + numero;
    }

    public static String generarContraseña() {
        String minusculas = "abcdefghijklmnopqrstuvwxyz";
        String mayusculas = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        String simbolos = "@#$%&*!";
        String numeros = "0123456789";
        String todos = mayusculas + minusculas + numeros + simbolos;

        StringBuilder pass = new StringBuilder();
        pass.append(mayusculas.charAt((int) (Math.random() * mayusculas.length())));
        pass.append(minusculas.charAt((int) (Math.random() * minusculas.length())));
        pass.append(numeros.charAt((int) (Math.random() * numeros.length())));
        pass.append(simbolos.charAt((int) (Math.random() * simbolos.length())));

        for (int i = 0; i < 6; i++) {
            pass.append(todos.charAt((int) (Math.random() * todos.length())));
        }
        return pass.toString();
    }
}

