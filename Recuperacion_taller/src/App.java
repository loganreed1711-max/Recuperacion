import bibliotecas.Matematicas;
import bibliotecas.Texto;
import bibliotecas.Estadistica;
import bibliotecas.Fechas;
import java.time.LocalDate;
import java.util.Arrays;

public class App {
    public static void main(String[] args) {

        // MATEMATICAS
        System.out.println(Matematicas.sumar(5, 3));
        System.out.println(Matematicas.restar(8, 3));
        System.out.println(Matematicas.multiplicar(4, 5));
        System.out.println(Matematicas.dividir(10, 2));
        System.out.println(Matematicas.potencia(2, 3));
        System.out.println(Matematicas.raiz(25));

        // TEXTO
        String texto = "Hola mundo";

        System.out.println(Texto.mayusculas(texto));
        System.out.println(Texto.minusculas(texto));
        System.out.println(Texto.contarCaracteres(texto));
        System.out.println(Texto.invertir(texto));

        // ESTADISTICA
        int[] notas = Estadistica.generarNotas(10);

        System.out.println(Arrays.toString(notas));
        System.out.println(Estadistica.promedio(notas));
        System.out.println(Estadistica.maximo(notas));
        System.out.println(Estadistica.minimo(notas));
        System.out.println(Estadistica.aprobados(notas));
        System.out.println(Arrays.toString(Estadistica.ordenar(notas)));

        // FECHAS
        LocalDate fecha = LocalDate.of(2006, 5, 15);

        System.out.println(Fechas.calcularEdad(fecha));
        System.out.println(Fechas.diasVividos(fecha));
        System.out.println(Fechas.diaSemana(fecha));
        System.out.println(Fechas.formatear(fecha));
        System.out.println(Fechas.sumarDias(fecha, 5));
    }
}