/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.lecturaarchivodetexto.java;

/**
 *
 * @author ALEX
 */
import java.io.*;
public class LecturaArchivoDeTextoJava {
    
   public static void main(String[] args) {
        String nombreArchivo = "mis_notas.txt";
        escribirArchivo(nombreArchivo);
        leerArchivo(nombreArchivo);
    }
    /**
     * Crear el archivo de texto
     */
     public static void escribirArchivo(String nombreArchivo) {
       try (FileWriter fileWriter = new FileWriter(nombreArchivo);
             PrintWriter printWriter = new PrintWriter(fileWriter)) {
            
            printWriter.println("La práctica constante ayuda a dominar la programación.");
            printWriter.println("Hoy aprendí algo en Java.");
            printWriter.println("Podría organizar mis calendario con java.");
            printWriter.println("Se aproximan los examenes.");
            
            System.out.println("Archivo '" + nombreArchivo + "' creado.");
            
        } catch (IOException e) {
            System.err.println("Error al escribir en el archivo: " + e.getMessage());
        }
        }
    
    /**
     * Leer el archivo de texto y mostrar su contenido
     */
    public static void leerArchivo(String nombreArchivo) {
        System.out.println("\nLeyendo contenido de archivo '" + nombreArchivo + "':");
                
        try (FileReader fileReader = new FileReader(nombreArchivo);
             BufferedReader bufferedReader = new BufferedReader(fileReader)) {
            
            String linea;
            int numeroLinea = 1;
            
           while ((linea = bufferedReader.readLine()) != null) {
                System.out.println("Nota " + numeroLinea + ": " + linea);
                numeroLinea++;
            }
            
            System.out.println("Lectura completada.");
            
        } catch (FileNotFoundException e) {
            System.err.println("Error: Archivo '" + nombreArchivo + "' no encontrado.");
        } catch (IOException e) {
            System.err.println("Error al leer el archivo: " + e.getMessage());
        }
        }
}