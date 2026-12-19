package com.mycompany.gestionriesgosinformaticos;
import java.util.Scanner;

public class GestionRiesgosInformaticos {

    static Scanner teclado = new Scanner(System.in);

    public static void main(String[] args) {

        int opcion;

        do {

            System.out.println("\n=========================================");
            System.out.println("     GESTIÓN DE RIESGOS INFORMÁTICOS");
            System.out.println("=========================================");
            System.out.println("1. Análisis de riesgos");
            System.out.println("2. Modelado de amenazas");
            System.out.println("3. Análisis de redes");
            System.out.println("4. Salir");
            System.out.print("Seleccione una opción: ");

            opcion = teclado.nextInt();

            switch (opcion) {

                case 1:
                    analisisRiesgos();
                    break;

                case 2:
                    modeladoAmenazas();
                    break;

                case 3:
                    analisisRedes();
                    break;

                case 4:
                    System.out.println("\nPrograma finalizado.");
                    break;

                default:
                    System.out.println("\nOpción no válida.");
            }

        } while (opcion != 4);
    }

    // =========================================
    // A) ANÁLISIS DE RIESGOS
    // =========================================

    public static void analisisRiesgos() {

        System.out.println("\n=========================================");
        System.out.println("        ANÁLISIS DE RIESGOS");
        System.out.println("=========================================");

        String[] riesgos = {
            "Pérdida de información",
            "Caída del servidor",
            "Acceso no autorizado",
            "Falla de hardware",
            "Error del usuario"
        };

        int[] probabilidad = {
            4, 4, 3, 3, 3
        };

        int[] impacto = {
            5, 5, 5, 4, 3
        };

        for (int i = 0; i < riesgos.length; i++) {

            int valor = probabilidad[i] * impacto[i];

            System.out.println("\nRiesgo: " + riesgos[i]);
            System.out.println("Probabilidad: " + probabilidad[i]);
            System.out.println("Impacto: " + impacto[i]);
            System.out.println("Valor del riesgo: " + valor);
            System.out.println("Nivel: " + clasificarRiesgo(valor));
        }
    }

    // Clasificación del riesgo

    public static String clasificarRiesgo(int valor) {

        if (valor >= 20) {
            return "MUY GRAVE";
        } else if (valor >= 10) {
            return "IMPORTANTE";
        } else if (valor >= 5) {
            return "APRECIABLE";
        } else {
            return "MARGINAL";
        }
    }

    // =========================================
    // B) MODELADO DE AMENAZAS
    // =========================================

    public static void modeladoAmenazas() {

        System.out.println("\n=========================================");
        System.out.println("          MODELADO DE AMENAZAS");
        System.out.println("=========================================");

        String[] amenazas = {
            "Ransomware",
            "Acceso no autorizado",
            "Malware"
        };

        String[] vulnerabilidades = {
            "Falta de actualizaciones",
            "Contraseñas débiles",
            "Software sin protección"
        };

        String[] consecuencias = {
            "Pérdida de información",
            "Robo de información",
            "Daño en los sistemas"
        };

        String[] medidas = {
            "Actualizar sistemas y realizar respaldos",
            "Utilizar contraseñas seguras y MFA",
            "Utilizar antivirus y mantener el software actualizado"
        };

        for (int i = 0; i < amenazas.length; i++) {

            System.out.println("\nAmenaza: " + amenazas[i]);
            System.out.println(
                "Vulnerabilidad: " + vulnerabilidades[i]
            );
            System.out.println(
                "Consecuencia: " + consecuencias[i]
            );
            System.out.println(
                "Medida: " + medidas[i]
            );
        }
    }

    // =========================================
    // C) ANÁLISIS DE REDES
    // =========================================

    public static void analisisRedes() {

        System.out.println("\n=========================================");
        System.out.println("            ANÁLISIS DE REDES");
        System.out.println("=========================================");

        String[] equipos = {
            "PC-01",
            "PC-02",
            "PC-03",
            "PC-04",
            "SERVIDOR"
        };

        int[] conexiones = {
            15, 20, 18, 95, 30
        };

        int limite = 50;

        for (int i = 0; i < equipos.length; i++) {

            System.out.println("\nEquipo: " + equipos[i]);
            System.out.println(
                "Número de conexiones: " + conexiones[i]
            );

            if (conexiones[i] > limite) {

                System.out.println(
                    "⚠ ALERTA: Actividad sospechosa"
                );

            } else {

                System.out.println(
                    "✓ Actividad normal"
                );
            }
        }
    }
}