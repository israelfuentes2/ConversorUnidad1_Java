import java.util.Scanner;

public class ConversorBaseNumerica {

    public static String convertirBase(int numero, int base) {
        if (numero == 0) return "0";
        boolean negativo = numero < 0;
        if (negativo) numero = -numero;

        int[] digitos = new int[32];
        int idx = 0;
        while (numero > 0) {
            digitos[idx++] = numero % base;
            numero /= base;
        }

        StringBuilder sb = new StringBuilder();
        if (negativo) sb.append('-');
        for (int i = idx - 1; i >= 0; i--) {
            int d = digitos[i];
            if (d >= 10) sb.append((char) ('A' + (d - 10)));
            else sb.append(d);
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese un número en base 10: ");
        int numero = sc.nextInt();

        System.out.println("Binario     : " + convertirBase(numero, 2));
        System.out.println("Octal       : " + convertirBase(numero, 8));
        System.out.println("Hexadecimal : " + convertirBase(numero, 16));
        sc.close();
    }
}
