import platzi.play.contenido.Pelicula;
import platzi.play.plataforma.Usuario;
import platzi.play.plataforma.plataforma;
import platzi.play.util.ScannerUtils;

import java.util.List;

public class Main {

    public static final String NOMBRE_PLATAFORMA =  "PLATZI PLAY";
    public static final String VERSION = "1.0.0" ;
    public static final int SALIR = 6;
    public static final int AGREGAR = 1;
    public static final int MOSTRARTODO = 2;
    public static final int BUSCAR_POR_NOMBRE = 3;
    public static final int ELIMINAR=4;
    public static final int VER_POPULARES=5;

    public static void main (String[] args){
        plataforma Miplataforma = new plataforma(NOMBRE_PLATAFORMA);
        System.out.println("PLATZI PLAY " +  VERSION);

        cargarPeliculas(Miplataforma);
        System.out.println("MAS DE " + Miplataforma.getDuracionTotal() + " DE MINUTOS DE CONTENIDO\n");

        while(true){

            int opc = ScannerUtils.capturarNumero(" INGRESE LA OPCION DESEADA\n" +
                    "1. Agregar Contenido\n" +
                    "2. Mostrar todo el contenido\n" +
                    "3. Buscar por título\n" +
                    "4. Eliminar\n" +
                    "5  Ver peliculas populares\n"+
                    "6. Salir");

            switch (opc){

                case  AGREGAR ->{
                    String nombre = ScannerUtils.capturarTexto("cual es el nombre del contenido");
                    String genero = ScannerUtils.capturarTexto("cual es el genero");
                    int duracion = ScannerUtils.capturarNumero("duracion de la pelicual");
                    double calificacion = ScannerUtils.capturarDecimal("calificacion del contenido");
                    Pelicula miPelicula = new Pelicula(nombre,duracion,genero,calificacion);
                    Miplataforma.agregarPelicula(miPelicula);
                }
                case MOSTRARTODO->{
                    List<String> titulos = Miplataforma.getTitulos();
                    titulos.forEach(System.out::println);
                }

                case BUSCAR_POR_NOMBRE-> {
                  String nombreBuscado = ScannerUtils.capturarTexto("Ingres el nombre de la pelicula");
                  Pelicula pelicula = Miplataforma.buscarPorTitulo(nombreBuscado);
                  if(pelicula != null){
                      System.out.println(pelicula.obtenerFichaTecnica());
                  }else {
                      System.out.println(nombreBuscado+ " Pelicula no encontrada en la " + NOMBRE_PLATAFORMA);
                  }
                }
                case VER_POPULARES -> {
                    int cantidadRegistros = ScannerUtils.capturarNumero("Que cantidad de titulos quieres ver ");
                    List<Pelicula> Populares = Miplataforma.getPeliculasPopulares(cantidadRegistros);
                    Populares.forEach(pelicula -> System.out.println(pelicula.obtenerFichaTecnica()));
                }
                case ELIMINAR -> {
                    String nombreEliminar = ScannerUtils.capturarTexto("Ingres el nombre de la pelicula que quiere eliminar");
                    Pelicula pelicula = Miplataforma.buscarPorTitulo(nombreEliminar);

                    if (pelicula != null){
                        Miplataforma.eliminarPelicula(pelicula);
                        System.out.println(pelicula.getTitulo()+" se ha eliminado correctamente");
                    }else {
                        System.out.println(nombreEliminar+ " Pelicula no encontrada en la " + NOMBRE_PLATAFORMA);
                    }
                }
                case SALIR -> {
                    System.exit(0);
                }
            }
        }
    }
    private static void cargarPeliculas(plataforma miplataforma) {
        miplataforma.agregarPelicula(new Pelicula("Shrek", 90, "Animada"));
        miplataforma.agregarPelicula(new Pelicula("Inception", 148, "Ciencia Ficción"));
        miplataforma.agregarPelicula(new Pelicula("Titanic", 195, "Drama", 4.6));
        miplataforma.agregarPelicula(new Pelicula("John Wick", 101, "Acción"));
        miplataforma.agregarPelicula(new Pelicula("El Conjuro", 112, "Terror", 3.0));
        miplataforma.agregarPelicula(new Pelicula("Coco", 105, "Animada", 4.7));
        miplataforma.agregarPelicula(new Pelicula("Interstellar", 169, "Ciencia Ficción", 5));
        miplataforma.agregarPelicula(new Pelicula("Joker", 122, "Drama"));
        miplataforma.agregarPelicula(new Pelicula("Toy Story", 81, "Animada", 4.5));
        miplataforma.agregarPelicula(new Pelicula("Avengers: Endgame", 181, "Acción", 3.9));
    }
}
