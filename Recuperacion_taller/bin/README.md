1. ¿Qué es un paquete ( package ) en Java y por qué los programadores agrupan sus clases en
paquetes? Menciona tres razones.

RESPUESTA:
Sirve para: 
1) mantener el código ordenado, 
2) evitar que dos clases con el mismo nombre choquen  
3) controlar qué clases pueden verse entre sí.

fuente: https://docs.oracle.com/javase/tutorial/java/package/packages.html



2. ¿Cuál es la diferencia entre una biblioteca estándar (API de Java) y un paquete propio? Da un
ejemplo de cada uno tomado del código base.

RESPUESTA:
La biblioteca estándar ya viene hecha con Java como por ejemplo: java.util.Arrays. 
Un paquete propio lo haces tú para tu programa como por ejemplo: matematicas.Matematicas.

fuente: https://docs.oracle.com/javase/tutorial/java/package/createpkgs.html


3. ¿Por qué Math y String no necesitan import , pero Arrays , Random y LocalDate sí lo
necesitan?

RESPUESTA:

Java siempre abre java.lang solo, y ahí viven Math y String. Arrays y Random viven en java.util, por eso hay que avisarle a Java dónde buscarlos.

fuente: https://docs.oracle.com/javase/8/docs/api/java/time/LocalDate.html

4. ¿Qué significa que un método sea public static ? ¿Por qué podemos escribir
Matematicas.sumar(2, 3) sin crear nada antes?

RESPUESTA:
public es que todos lo pueden usar; static es que es de la clase y no hace falta armar un objeto con new. Por eso lo llamas directo usando el nombre de la clase.

fuente: https://docs.oracle.com/javase/tutorial/java/javaOO/classvars.html