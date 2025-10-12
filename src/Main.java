import platzi.play.contenido.*;
import platzi.play.exepcion.ContenidoExistenteExeption;
import platzi.play.plataforma.plataforma;
import platzi.play.util.ScannerUtils;
import platzi.play.util.fileUtils;

import java.util.List;

public class Main {

    //constantes para nombre y version de la plataforma
    public static final String NOMBRE_PLATAFORMA =  "PLATZI PLAY";
    public static final String VERSION = "1.0.0" ;

    //opciones de menu con numeros constantes lo utilizo para este proyecto porque es pequeñito sino me inclino por enums
    public static final int SALIR = 11;
    public static final int AGREGAR = 1;
    public static final int MOSTRARTODO = 2;
    public static final int BUSCAR_POR_NOMBRE = 3;
    public static final int ELIMINAR=4;
    public static final int VER_POPULARES=5;
    public static final int VER_PELICULA_POR_DURACION =6;
    public static final int VER_PELICULA_POR_CAlIFICACION =7;
    public static final int VER_PELICULA_POR_GENERO =8;
    public static final int REPRODUCIR=10;
    public static final int VER_POR_TIPO_CONTENIDO=9;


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
                    "9. Ver pòr tipo de contenido\n" +
                    "10. Reproducir\n" +
                    "11. Salir");

            switch (opc){

                case  AGREGAR ->{
                    int opcionContenido = ScannerUtils.capturarNumero("Que tipo de contenido quiere agregar\n1.Peliculas\n2.Documental");
                    Genero genero = ScannerUtils.capturarGenero("cual es el genero ");
                    int duracion = ScannerUtils.capturarNumero("duracion del contenido");
                    double calificacion = ScannerUtils.capturarDecimal("calificacion del contenido");


                        try{
                            if(opcionContenido == 1) {
                                String nombrePelicula = ScannerUtils.capturarTexto("cual es el nombre de la pelicula");
                                Pelicula pelicula = new Pelicula(nombrePelicula, duracion, genero, calificacion);
                                Miplataforma.agregarPelicula(pelicula);
                            }else {
                                String nombreDocumental = ScannerUtils.capturarTexto("cual es el nombre del documental");
                                String narradorDocumental = ScannerUtils.capturarTexto("cual es el narrador documental");
                                Documental documental = new Documental(nombreDocumental,duracion,genero,calificacion,narradorDocumental);
                                Miplataforma.agregarPelicula(documental);
                            }
                        }catch (ContenidoExistenteExeption e){
                            System.out.println(e.getMessage());
                        }
                    }

                case MOSTRARTODO->{
                    List<ResumenContenido> peliculasResumen = Miplataforma.getResumenes();
                    peliculasResumen.forEach(resumenContenido -> System.out.println(resumenContenido.titulo()));
                }

                case BUSCAR_POR_NOMBRE-> {
                  String nombreBuscado = ScannerUtils.capturarTexto("Ingres el nombre de la contenido");
                  Contenido contenido = Miplataforma.buscarPorTitulo(nombreBuscado);
                  if(contenido != null){
                      System.out.println(contenido.obtenerFichaTecnica());
                  }else {
                      System.out.println(nombreBuscado+ " Contenido no encontrada en la " + NOMBRE_PLATAFORMA);
                  }
                }
                case VER_POPULARES -> {
                    int cantidadRegistros = ScannerUtils.capturarNumero("Que cantidad de titulos quieres ver ");
                    List<Contenido> Populares = Miplataforma.getPeliculasPopulares(cantidadRegistros);
                    Populares.forEach(pelicula -> System.out.println(pelicula.obtenerFichaTecnica()));
                }
                case VER_PELICULA_POR_DURACION -> {
                    int minimo = ScannerUtils.capturarNumero("Ingrese en minutos la duracion mimina");
                    int maxima = ScannerUtils.capturarNumero("ingrese en minutos la duracion maxima");

                    List<Contenido> randoDuracion = Miplataforma.getRangoPelicula(minimo,maxima);
                    randoDuracion.forEach(pelicula-> System.out.println(pelicula.obtenerFichaTecnica()));

                }
                case VER_PELICULA_POR_CAlIFICACION->{
                    Contenido mejorContenido = Miplataforma.MejorPeliculaCalificacion();
                    System.out.println("Mejor pelicula : " + mejorContenido.titulo + " con la calificacion de " + mejorContenido.calificacion);
                    Contenido peorContenido = Miplataforma.peorPeliculaCalificacion();
                    System.out.println("Peor pelicula : " + peorContenido.titulo + " con la calificacion de " + peorContenido.calificacion);

                }
                case VER_PELICULA_POR_GENERO->{
                    Genero genero = Genero.valueOf(ScannerUtils.capturarTexto("ingrese el genero que quiero ver"));
                    List<Contenido> contenidoGenero =  Miplataforma.buscarPorGenero(genero);
                    contenidoGenero.forEach(Pelicula -> System.out.println(Pelicula.obtenerFichaTecnica()));
                }

                case VER_POR_TIPO_CONTENIDO ->{
                    int opcionContenido = ScannerUtils.capturarNumero("Que tipo de contenido quiere agregar\n1.Peliculas\n2.Documental");
                    if (opcionContenido==1){
                        List<Pelicula> Peliculas = Miplataforma.getPeliculas();
                        Peliculas.forEach(pelicula ->  System.out.println(pelicula.obtenerFichaTecnica()));
                    }else {
                        List<Documental> documentals = Miplataforma.getDocumentales();
                        documentals.forEach(pelicula ->  System.out.println(pelicula.obtenerFichaTecnica()));
                    }
                }
                case  REPRODUCIR->{
                    String nombre = ScannerUtils.capturarTexto("Ingrese el nombre del contenido");
                    Contenido contenidoReproducir = Miplataforma.buscarPorTitulo(nombre);
                    if(contenidoReproducir != null){
                        Miplataforma.reproducir(contenidoReproducir);
                    }else{
                        System.out.printf("Contenido no encontrada en la " + NOMBRE_PLATAFORMA);
                    }
                }
                case ELIMINAR -> {
                    String nombreEliminar = ScannerUtils.capturarTexto("Ingres el nombre de la contenido que quiere eliminar");
                    Contenido contenido = Miplataforma.buscarPorTitulo(nombreEliminar);

                    if (contenido != null){
                        Miplataforma.eliminarPelicula(contenido);
                        System.out.println(contenido.getTitulo()+" se ha eliminado correctamente");
                    }else {
                        System.out.println(nombreEliminar+ " Contenido no encontrada en la " + NOMBRE_PLATAFORMA);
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
