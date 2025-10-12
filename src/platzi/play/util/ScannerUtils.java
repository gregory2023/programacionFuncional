package platzi.play.util;

import platzi.play.contenido.Genero;

import java.util.Locale;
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
            SC.nextLine();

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
        SC.nextLine();
        return dato;
    }

   public static Genero capturarGenero(String mensaje){

        while (true){

            System.out.println(mensaje + "...opciones ");
            for(Genero genero: Genero.values()){
                System.out.println(genero.name());
            }

            System.out.println("cual quieres");
            String entrada = SC.nextLine();

            try {
                return Genero.valueOf(entrada.toUpperCase());

            }catch (Exception e){
                System.out.println("OPCION INVALIDA " + mensaje);
            }
        }
    }
}
