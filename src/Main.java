import platzi.play.contenido.Genero;
import platzi.play.contenido.Pelicula;
import platzi.play.contenido.ResumenContenido;
import platzi.play.exepcion.PeliculaExistenteExeption;
import platzi.play.plataforma.plataforma;
import platzi.play.util.ScannerUtils;
import platzi.play.util.fileUtils;

import java.io.File;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.List;

public class Main {

    //constantes para nombre y version de la plataforma
    public static final String NOMBRE_PLATAFORMA =  "PLATZI PLAY";
    public static final String VERSION = "1.0.0" ;

    //opciones de menu con numeros constantes lo utilizo para este proyecto porque es pequeñito sino me inclino por enums
    public static final int SALIR = 10;
    public static final int AGREGAR = 1;
    public static final int MOSTRARTODO = 2;
    public static final int BUSCAR_POR_NOMBRE = 3;
    public static final int ELIMINAR=4;
    public static final int VER_POPULARES=5;
    public static final int VER_PELICULA_POR_DURACION =6;
    public static final int VER_PELICULA_POR_CAlIFICACION =7;
    public static final int VER_PELICULA_POR_GENERO =8;
    public static final int REPRODUCIR=9;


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
                    "5. Ver peliculas populares\n"+
                    "6. Ver peliculas por duracion\n"+
                    "7. Ver por calificacion\n"+
                    "8. Ver por Genero\n" +
                    "9. Reproducir\n" +
                    "10. Salir");

            switch (opc){

                case  AGREGAR ->{
                    String nombre = ScannerUtils.capturarTexto("cual es el nombre del contenido");
                    Genero genero = ScannerUtils.capturarGenero("cual es el genero que quiere ver");
                    int duracion = ScannerUtils.capturarNumero("duracion de la pelicula");
                    double calificacion = ScannerUtils.capturarDecimal("calificacion del contenido");
                    try{
                        Pelicula miPelicula = new Pelicula(nombre,duracion,genero,calificacion);
                        Miplataforma.agregarPelicula(miPelicula);
                    }catch (PeliculaExistenteExeption e){
                        System.out.println(e.getMessage());
                    }

                }
                case MOSTRARTODO->{
                    List<ResumenContenido> peliculasResumen = Miplataforma.getResumenes();
                    peliculasResumen.forEach(resumenContenido -> System.out.println(resumenContenido.titulo()));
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
                case VER_PELICULA_POR_DURACION -> {
                    int minimo = ScannerUtils.capturarNumero("Ingrese en minutos la duracion mimina");
                    int maxima = ScannerUtils.capturarNumero("ingrese en minutos la duracion maxima");

                    List<Pelicula> randoDuracion = Miplataforma.getRangoPelicula(minimo,maxima);
                    randoDuracion.forEach(pelicula-> System.out.println(pelicula.obtenerFichaTecnica()));

                }
                case VER_PELICULA_POR_CAlIFICACION->{
                    Pelicula mejorPelicula = Miplataforma.MejorPeliculaCalificacion();
                    System.out.println("Mejor pelicula : " + mejorPelicula.titulo + " con la calificacion de " + mejorPelicula.calificacion);
                    Pelicula peorPelicula = Miplataforma.peorPeliculaCalificacion();
                    System.out.println("Peor pelicula : " + peorPelicula.titulo + " con la calificacion de " + peorPelicula.calificacion);

                }
                case VER_PELICULA_POR_GENERO->{
                    Genero genero = Genero.valueOf(ScannerUtils.capturarTexto("ingrese el genero que quiero ver"));
                    List<Pelicula> peliculaGenero =  Miplataforma.buscarPorGenero(genero);
                    peliculaGenero.forEach(Pelicula -> System.out.println(Pelicula.obtenerFichaTecnica()));
                }
                case  REPRODUCIR->{
                    String nombre = ScannerUtils.capturarTexto("Ingrese el nombre del contenido");
                    Pelicula peliculaReproducir = Miplataforma.buscarPorTitulo(nombre);
                    if(peliculaReproducir != null){
                        Miplataforma.reproducir(peliculaReproducir);
                    }else{
                        System.out.printf("Pelicula no encontrada en la " + NOMBRE_PLATAFORMA);
                    }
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

    public static void cargarPeliculas (plataforma plataforma) {
        plataforma.getContenido().addAll(fileUtils.leerFichero());

    }
}
