import java.util.Scanner;

public class GeneradorContrasena {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Introduce tu nombre: ");
        String nombre = sc.nextLine();

        System.out.print("Introduce tu ciudad: ");
        String ciudad = sc.nextLine();

        System.out.print("Introduce tu número de la suerte: ");
        int numeroSuerte = sc.nextInt();

        // Generar la contraseña
        // Tomar las 3 primeras letras del nombre 
        String primerasLetrasNombre = nombre.length() >= 3 ? nombre.substring(0, 3) : nombre;

        // Tomar las 2 últimas letras de la ciudad (si tiene menos, se toma lo que haya)
        String ultimasLetrasCiudad = ciudad.length() >= 2 ? ciudad.substring(ciudad.length() - 2) : ciudad;

        // la contraseña
        String contrasena = primerasLetrasNombre + numeroSuerte + ultimasLetrasCiudad;

        
        System.out.println("Tu contraseña generada es: " + contrasena);

        sc.close();
    }
}

