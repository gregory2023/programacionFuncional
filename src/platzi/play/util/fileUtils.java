package platzi.play.util;

import com.sun.source.tree.TryTree;
import platzi.play.contenido.Genero;
import platzi.play.contenido.Pelicula;
import platzi.play.plataforma.plataforma;


import java.io.File;
import java.io.IOException;
import java.nio.file.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class fileUtils {

    public static final String NOMBRE_ARCHIVO = "contenido.txt";
    public static final String SEPARADOR = "|";


    public static void escribirContenido(Pelicula pelicula){
        String linea = String.join(SEPARADOR,
                pelicula.getTitulo(),
                String.valueOf(pelicula.getDuracion()),
                pelicula.getGenero().name(),
                String.valueOf(pelicula.getCalificacion()),
                pelicula.getFechaEstreno().toString()
        );

        try{
            Files.writeString(Paths.get(NOMBRE_ARCHIVO),
                    linea+System.lineSeparator(),
                    StandardOpenOption.CREATE,
                    StandardOpenOption.APPEND);

        }catch (Exception e){
            System.out.println("Error al escribir el archivo" + e.getMessage());
        }
    }
    public static List<Pelicula> leerFichero(){
        List<Pelicula> peliculasDesdeArchivo = new ArrayList<>();
            try{
                List<String>lineas = Files.readAllLines(Path.of(NOMBRE_ARCHIVO));
                lineas.forEach(line->{
                    String[] datos  = line.split("\\"+SEPARADOR);

                    if(datos.length==5){
                        String titulo = datos[0];
                        int duracion = Integer.parseInt(datos[1]);
                        Genero genero = Genero.valueOf(datos[2].toUpperCase());
                        Double calificacion = datos[3].isBlank()? 0 : Double.parseDouble(datos[3]);
                        LocalDate fechaInicio = LocalDate.parse(datos[4]);

                        Pelicula pelicula = new Pelicula(titulo,duracion,genero,calificacion);
                        pelicula.setFechaEstreno(fechaInicio);

                        peliculasDesdeArchivo.add(pelicula);
                    }
                });

            }catch (IOException e){
                System.out.println(" Error al leer el archivo " + e.getMessage());
            }
            return peliculasDesdeArchivo;
        }
    }
