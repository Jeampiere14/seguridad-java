# Seguridad informática en Java

Dos programas del curso Gestión de Riesgos Informáticos, Universidad Tecnológica del Perú, 2026.

## generador-hash

Aplicación de escritorio (Swing) que calcula el hash SHA-1 y SHA-256 de un texto.

![Generador de hash](captura-hash.png)

Clase principal: `com.mycompany.aplicacionencriptacion.AplicacionEncriptacion`

SHA-1 se incluye para comparar: ya no se considera seguro. Un hash tampoco es cifrado, porque no se puede revertir.

## gestion-riesgos

Programa de consola con tres opciones:

1. Análisis de riesgos: calcula probabilidad por impacto y clasifica el nivel.
2. Modelado de amenazas: relaciona amenaza, vulnerabilidad, consecuencia y medida.
3. Análisis de redes: alerta cuando un equipo supera el límite de conexiones.

Trabaja con datos de ejemplo incluidos en el código.

Clase principal: `com.mycompany.gestionriesgosinformaticos.GestionRiesgosInformaticos`

## Requisitos

JDK 22 o superior. Cada carpeta es un proyecto Maven que se abre directo en NetBeans o IntelliJ.

Autor: Jeampiere Rojas Gárate
