package platzi.play.plataforma;

import platzi.play.contenido.Genero;
import platzi.play.contenido.Pelicula;
import platzi.play.contenido.ResumenContenido;
import platzi.play.exepcion.PeliculaExistenteExeption;
import platzi.play.util.fileUtils;

import java.util.*;

public class plataforma {
    private String nombre;
    private List<Pelicula> contenido;
    private Map<Pelicula,Integer> vizualizaciones;

    public plataforma(String nombre){
        this.nombre = nombre;
        this.contenido = new ArrayList<>(); //AGREGACION
        this.vizualizaciones = new HashMap<>();
    }

    public void agregarPelicula(Pelicula pelicula){
        Pelicula contenido = this.buscarPorTitulo(pelicula.getTitulo());
        if(contenido !=null){
            throw new PeliculaExistenteExeption(contenido.titulo);
        }
        fileUtils.escribirContenido(pelicula);
        this.contenido.add(pelicula);
    }

    public void reproducir(Pelicula pelicula){
        int conteoVisualizaciones = vizualizaciones.getOrDefault(pelicula,0);
        System.out.println("la pelicula " + pelicula.getTitulo() + " ha sido reproducida " + conteoVisualizaciones + " de veces ");

        this.contadorVizualizaciones(pelicula);
        pelicula.reproducir();
    }
    public void contadorVizualizaciones(Pelicula pelicula){
        int conteoActual=vizualizaciones.getOrDefault(pelicula,0);
        vizualizaciones.put(pelicula,conteoActual+1);
    }

    public List<String> getTitulos(){
        return contenido.stream()
                .map(Pelicula::getTitulo)
                .toList();
    }

    public List<ResumenContenido> getResumenes(){
        return contenido.stream()
                .map(c -> new ResumenContenido(c.getTitulo(),c.getDuracion(),c.getGenero()))
                .toList();
    }


    public void eliminarPelicula(Pelicula elemento){

        this.contenido.remove(elemento);

    }

    public Pelicula buscarPorTitulo(String titulo) {
        return  contenido.stream()
                .filter(Pelicula->Pelicula.getTitulo().equalsIgnoreCase(titulo))
                .findFirst()
                .orElse(null);
    }

    public int getDuracionTotal(){
        return contenido.stream()
                .mapToInt(Pelicula::getDuracion)
                .sum();
    }

    public List<Pelicula> getPeliculasPopulares(int limite){
        return contenido.stream()
                .sorted(Comparator.comparingDouble(Pelicula::getCalificacion).reversed())
                .limit(limite)
                .toList();
    }

    public List<Pelicula> getRangoPelicula(int mimimo , int maximo){
        return contenido.stream()
                .filter(pelicula -> pelicula.getDuracion() >= mimimo && pelicula.getDuracion() <= maximo)
                .toList();
    }

    public Pelicula MejorPeliculaCalificacion(){
        return contenido.stream()
                .max(Comparator.comparing(Pelicula::getCalificacion))
                .orElse(null);
    }

    public Pelicula peorPeliculaCalificacion(){
        return contenido.stream()
                .min(Comparator.comparing(Pelicula::getCalificacion))
                .orElse(null);
    }

    public List<Pelicula> buscarPorGenero(Genero genero){
        return contenido.stream()
                .filter(contenido->contenido.getGenero().equals(genero))
                .toList();

    }

    public List<Pelicula> getContenido() {
        return contenido;
    }

    

    public String getNombre() {
        return nombre;
    }
}
