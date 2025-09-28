/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.mavenproject1;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Tarea: Trabajando con Diccionarios (Map en Java)
 * @author mariuxi
 */
public class Mavenproject1 { 

    public static void main(String[] args) {
        
        // 1. Crear un Diccionario:
        // Usa Map<String, Object> para representar la información personal.
        Map<String, Object> informacionPersonal = new LinkedHashMap<>();
        
        // Inicialización con datos de Mariuxi Shingre
        informacionPersonal.put("nombre", "Mariuxi Shingre");
        informacionPersonal.put("edad", 29); 
        informacionPersonal.put("ciudad", "Quito");
        informacionPersonal.put("profesion", "Estudiante");
        
        System.out.println("--- Informacion Personal Inicial ---");
        System.out.println("Diccionario Inicial: " + informacionPersonal);


        // 2. Acceder y Modificar Valores:
        
        // Accede al valor asociado con la clave "ciudad"
        String ciudadActual = (String) informacionPersonal.get("ciudad"); 
        System.out.println("Ciudad actual (ValorOriginal): " + ciudadActual);
        
        // Modifica el valor de "ciudad" en este caso lo cambiaremos por "Riobamba".
        informacionPersonal.put("Nuevaciudad", "Riobamba"); 
        
        // Agrega una nueva clave-valor ("carrera").
        informacionPersonal.put("carrera", "Ingenieria Agroindustrial");
        System.out.println("Ciudad modificada y 'carrera' agregada.");
        
        // ---
        
        // Verificar Existencia de Claves:
        
        // Verifica si la clave "telefono" existe. Si no, agrégala.
        String claveTelefono = "telefono";
        if (!informacionPersonal.containsKey(claveTelefono)) {
            informacionPersonal.put(claveTelefono, "0984284093");
            System.out.println("Clave" + claveTelefono + "' no existIa, se agregO la clave telefono.");
        } 
        
        
        // 4. Eliminar una Clave:
        
        // Elimina la clave "edad" del diccionario.
        String claveEdad = "edad";
        if (informacionPersonal.containsKey(claveEdad)) {
            informacionPersonal.remove(claveEdad);
            System.out.println("La clave '" + claveEdad + " se ha eliminado.");
        } 
        
        // ---
        
        // 5. Imprimir el Diccionario Final:
        
        System.out.println("--- RESULTADO FINAL ---");
        System.out.println("Diccionario Final:");
        System.out.println(informacionPersonal);
    }
}