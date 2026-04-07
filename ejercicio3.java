import java.util.Scanner;

public class ejercicio3 {

    public static void main(String[] args) {
        // Obtenemos nombre de clientes
        Scanner sc = new Scanner(System.in);

        System.out.println("Por favor , ingrese tu nombre");

        String nombreCliente = sc.nextLine();

        System.out.println("Bienvenido a nuestra tienda señor " + nombreCliente +
        " !");
        // Obtenemos cantidad de Productos
        System.out.println("Cuantos productos queres comprar? ");

        int cantidadProductos = sc.nextInt();

        System.out.println("Vas a comprar " + cantidadProductos + " productos ?");

    }
}
