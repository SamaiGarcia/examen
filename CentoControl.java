import java.util.Scanner;

public class CentoControl {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        //  Mostrar menú
        System.out.println("=== CENTRO DE CONTROL ===");
        System.out.println("1. Mostrar saludo");
        System.out.println("2. Calcular descuento");
        System.out.println("3. Evaluar temperatura");
        System.out.print("Elige una opción (1-3): ");

        int opcion = sc.nextInt();

        
        switch (opcion) {
            case 1:
                mostrarSaludo();
                break;
            case 2:
                calcularDescuento(sc);
                break;
            case 3:
                evaluarTemperatura(sc);
                break;
            default:
                System.out.println("Opción no válida");
        }

        sc.close();
    }

    //  opción 1
    public static void mostrarSaludo() {
        System.out.println("¡Hola gente bonita!");
    }

    //  opción 2
    public static void calcularDescuento(Scanner sc) {
        System.out.print("Introduce el precio en euros: ");
        double precio = sc.nextDouble();

        double descuento = precio * 0.10;
        double precioFinal = precio - descuento;

        System.out.println("Se aplica un descuento del 10%: " + descuento + "€");
        System.out.println("El precio final es: " + precioFinal + "€");
    }

    //  opción 3
    public static void evaluarTemperatura(Scanner sc) {
        System.out.print("Introduce la temperatura: ");
        int temperatura = sc.nextInt();

        if (temperatura <= 15) {
            System.out.println("Hace frío");
        } else if (temperatura >= 16 && temperatura <= 25) {
            System.out.println("No hace ni frío ni calor");
        } else {
            System.out.println("Hace calor");
        }
    }
}
