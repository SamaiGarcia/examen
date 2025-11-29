import java.util.Scanner;

public class CalculoJubilacion {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        
        System.out.print("Introduce tu edad actual: ");
        int edadActual = sc.nextInt();

        System.out.print("Introduce la edad de jubilación: ");
        int edadJubilacion = sc.nextInt();

        
        if (edadActual < edadJubilacion) {
            int añosFaltan = edadJubilacion - edadActual;
            System.out.println("Faltan " + añosFaltan + " años para tu jubilación.");
        } else if (edadActual == edadJubilacion) {
            System.out.println("¡Ya has alcanzado la edad de jubilación!");
        } else {
            System.out.println("Ya has superado la edad de jubilación.");
        }

        sc.close();
    }
}

