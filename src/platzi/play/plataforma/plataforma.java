package platzi.play.plataforma;

import platzi.play.contenido.Pelicula;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import static java.util.stream.Collectors.toList;

public class plataforma {
    private String nombre;
    private List<Pelicula> contenido;

    public plataforma(String nombre){
        this.nombre = nombre;
        this.contenido = new ArrayList<>(); //AGREGACION
    }

    public void agregarPelicula(Pelicula pelicula){
        this.contenido.add(pelicula);
    }

    public List<String> getTitulos(){
        return contenido.stream()
                .map(Pelicula::getTitulo)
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

    public List<Pelicula> getContenido() {
        return contenido;
    }

    

    public String getNombre() {
        return nombre;
    }
}
