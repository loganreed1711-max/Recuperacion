package bibliotecas;
public class Texto {
public static String mayusculas(String texto) {
return texto.toUpperCase();
}
public static String minusculas(String texto) {
return texto.toLowerCase();
}
public static int contarCaracteres(String texto) {
return texto.length();
}
public static String invertir(String texto) {
return new StringBuilder(texto).reverse().toString();
}
//METODOS ADICIONALES
static int contarPalabras(String texto) {
    int c = 0;
    for (int i = 0; i < texto.length(); i++)
        if (texto.charAt(i) != ' ' &&
           (i == 0 || texto.charAt(i-1) == ' '))
            c++;
    return c;
}
}
