package platzi.play.util;

import java.util.Scanner;

public class ScannerUtils {

    public static Scanner SC = new Scanner(System.in);

    public static String capturarTexto(String mensaje){
        System.out.println(mensaje + " : ");
        return SC.nextLine();
    }

    public static int capturarNumero(String mensaje){
        System.out.println(mensaje + " : ");

        while(!SC.hasNextInt()){

            System.out.println("OPCION INVALIDA " + mensaje);
            SC.next();

        }
        int dato = SC.nextInt();
        SC.nextLine();

        return dato;
    }

    public static double capturarDecimal(String mensaje){
        System.out.println(mensaje + " : ");

        while(!SC.hasNextDouble()){

            System.out.println("OPCION INVALIDA " + mensaje);
            SC.next();

        }

        double dato = SC.nextDouble();
        return dato;
    }
}
