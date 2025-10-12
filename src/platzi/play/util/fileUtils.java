package platzi.play.util;

import platzi.play.contenido.Contenido;
import platzi.play.contenido.Documental;
import platzi.play.contenido.Genero;
import platzi.play.contenido.Pelicula;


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
        String lineaFinal ;
        if(contenido instanceof Documental documental){
            lineaFinal = "Documental" + SEPARADOR + linea + SEPARADOR + documental.getNarrador();
        }else{
            lineaFinal = "PELICULA " + SEPARADOR + linea ;
        }
        try{
            Files.writeString(Paths.get(NOMBRE_ARCHIVO),
                    lineaFinal+System.lineSeparator(),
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

                    String tipoContenido = datos[0];

                    if(("PELICULA".equals(tipoContenido) && datos.length == 6) || ("DOCUMENTAL".equals(tipoContenido) && datos.length == 7)){

                        String titulo = datos[1];
                        int duracion = Integer.parseInt(datos[2]);
                        Genero genero = Genero.valueOf(datos[3].toUpperCase());
                        Double calificacion = datos[4].isBlank()? 0 : Double.parseDouble(datos[4]);


                        Contenido contenido;

                        if("PELICULA".equals(tipoContenido)){
                            contenido = new Pelicula(titulo,duracion,genero,calificacion);
                        }else {

                            String narrador = datos[6];
                            contenido = new Documental(titulo,duracion,genero,calificacion,narrador);
                        }

                        LocalDate fechaInicio = LocalDate.parse(datos[5]);
                        peliculasDesdeArchivo.add(contenido);
                    }
                });

            }catch (IOException e){
                System.out.println(" Error al leer el archivo " + e.getMessage());
            }
            return peliculasDesdeArchivo;
        }
    }
