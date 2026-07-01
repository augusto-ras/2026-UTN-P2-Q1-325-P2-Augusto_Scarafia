package Biblioteca_Digital;
import java.util.ArrayList;
import java.util.Scanner;


public class Main {
        private static ArrayList<> flota = new ArrayList<>();
        private static Scanner scanner = new Scanner(System.in);

        public static void main (String[]args){

            int opcion = 0;
            do {
                System.out.println("\n=== MENU  ===");
                System.out.println("1 Registrar nuevos socios de la biblioteca");
                System.out.println("2 Registrar nuevos libros");
                System.out.println("3 Listar socios registrados");
                System.out.println("4 Listar libros disponibles");
                System.out.println("5 Buscar libros utilizando algún criterio definido por el grupo.");// tipo de libro
                System.out.println("6 Registrar préstamos de libros.");
                System.out.println("7 Registrar devoluciones");
                System.out.println("8 Mostrar préstamos activos");
                System.out.println("9 Generar un informe institucional en un archivo de texto");
                System.out.println("10 Guardar la información y finalizar el programa");
                System.out.print("Seleccione una opcion: ");

                String input = scanner.nextLine();
                try {
                    opcion = Integer.parseInt(input);
                    procesarOpcion(opcion);
                } catch (NumberFormatException e) {
                    System.out.println("Opcion invalida. Ingrese un número.");
                }
            } while (opcion != 10);




        }

    private static void procesarOpcion(int opcion) {
        int num = 0;

        switch (opcion){

            case 1:
                //int num = 0;
                System.out.println("Registrar nuevos socios");
                System.out.print("nombre del socio: ");
                String NOM = scanner.nextLine();
                System.out.print("numero del socio: ");
                String numS = scanner.nextLine();
                num = Integer.parseInt(numS);
                if (num > 0){
                    Registrar_nuevos_socios(NOM, num);}
                break;
            case 2:
                int numl = 0;
                System.out.println("Registrar nuevos Libor");
                System.out.print("nombre del Libor: ");
                String NOMl =  scanner.nextLine();
                System.out.print("tipo del Libor: ");
                String tipo = scanner.nextLine();
                System.out.print("numero del Libor: ");
                String num2 = scanner.nextLine();
                num = Integer.parseInt(num2);
                if (num > 0){
                    Registrar_nuevos_libros(NOMl, tipo, numl);
                }


                break;
            case 3:

                break;
            case 4:

            case 5:

                break;
            case 6:

                break;
            case 7:

                break;
            case 8:

                break;

            case 9:

                break;
            case 10:

                break;
            default:
                System.out.println("Opción no válida.");
        }
    }
    private static void Registrar_nuevos_socios (String nom,int num){
        setNombre(nom);
        setNumeroSocio(num);

    }
    private static void Registrar_nuevos_libros (String Titulo,String Tipo,int Numero ){
        setTitulo(Titulo);
        setTipodeLibro(Tipo);
        setNumeroIdentificador(Numero);
    }
}

