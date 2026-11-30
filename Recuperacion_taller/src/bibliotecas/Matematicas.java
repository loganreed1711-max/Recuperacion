package bibliotecas;
public class Matematicas {
public static double sumar(double a, double b) {
return a + b;
}
public static double restar(double a, double b) {
return a - b;
}
public static double multiplicar(double a, double b) {
return a * b;
}
public static double dividir(double a, double b) {
if (b == 0) {
return 0;
}
return a / b;
}
public static double potencia(double base, double exponente) {
return Math.pow(base, exponente);
}
public static double raiz(double numero) {
return Math.sqrt(numero);
}

// METODOS ADICIONALES
//FACTORIAL
public static int factorial(int n) {
    if (n < 0) {
        return -1;
        
    }
    int resultado = 1;
    for (int i = 2; i <= n; i++) {
        resultado *= i;
    }
    return resultado;
}
// Valor absoluto
public static int valorAbsoluto(int n) {
    if (n < 0) {
    return -n;
    }
    return n;
 }
 }