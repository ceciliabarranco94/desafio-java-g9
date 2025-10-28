import java.util.Scanner;

public class Desafio {

    public static void main(String[] args) {
        String nombreUsuario = "Deborah Vance";
        String tipoDeCuenta = "Corriente";
        double saldo = 1599.99;
        int opcion = 0;

        System.out.println("**********************************************");
        System.out.println("\nNombre del cliente: " + nombreUsuario);
        System.out.println("Su tipo de cuenta es: " + tipoDeCuenta);
        System.out.println("Su saldo disponible es: " + "$" + saldo);
        System.out.println("\n**********************************************");

        String menu = """
                *** Escribe el número de la opción deseada ***
                1 - Consultar saldo
                2 - Retirar
                3 - Depositar
                9 - Salir
                """;
        Scanner teclado = new Scanner(System.in);
        while (opcion != 9){
            System.out.println(menu);
            opcion = teclado.nextInt();

            switch (opcion){
                case 1:
                    System.out.println("Su saldo actualizado es: " + "$" + saldo);
                    break;
                case 2:
                    System.out.println("¿Cuál es el valor que deseas retirar?");
                    double valorRetirado = teclado.nextDouble();
                    if (valorRetirado > saldo){
                        System.out.println("Saldo insuficiente");
                    } else {
                        saldo = saldo - valorRetirado;
                        System.out.println("Su saldo actualizado es: " + "$" + saldo);
                    }
                    break;
                case 3:
                    System.out.println("¿Cuál es el valor que deseas depositar?");
                    double valorDepositado = teclado.nextDouble();
                    saldo += valorDepositado;
                    System.out.println("Su saldo actualizado es: " + "$" + saldo);
                    break;
                case 9:
                    System.out.println("Saliendo del programa, gracias por utilizar nuestros servicios");
                    break;
                default:
                    System.out.println("Opción no valida");
            }
        }
    }
}
