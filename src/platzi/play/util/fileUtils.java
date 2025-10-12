package platzi.play.util;

import platzi.play.contenido.Contenido;
import platzi.play.contenido.Genero;


import java.io.IOException;
import java.nio.file.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class fileUtils {

    public static final String NOMBRE_ARCHIVO = "contenido.txt";
    public static final String SEPARADOR = "|";


    public static void escribirContenido(Contenido contenido){
        String linea = String.join(SEPARADOR,
                contenido.getTitulo(),
                String.valueOf(contenido.getDuracion()),
                contenido.getGenero().name(),
                String.valueOf(contenido.getCalificacion()),
                contenido.getFechaEstreno().toString()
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
    public static List<Contenido> leerFichero(){
        List<Contenido> peliculasDesdeArchivo = new ArrayList<>();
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

                        Contenido contenido = new Contenido(titulo,duracion,genero,calificacion);
                        contenido.setFechaEstreno(fechaInicio);

                        peliculasDesdeArchivo.add(contenido);
                    }
                });

            }catch (IOException e){
                System.out.println(" Error al leer el archivo " + e.getMessage());
            }
            return peliculasDesdeArchivo;
        }
    }
