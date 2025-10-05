package platzi.play.plataforma;

import platzi.play.contenido.Pelicula;

import java.util.ArrayList;
import java.util.List;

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

    public void mostrarTitulos(){

        for (Pelicula pelicula : contenido) {
            System.out.println(pelicula.getTitulo());
        }
    }

    public void eliminarPelicula(Pelicula elemento){

        this.contenido.remove(elemento);

    }

    public Pelicula buscarPorTitulo(String titulo) {
        for (Pelicula pelicula : contenido) {
            if (pelicula.getTitulo().equalsIgnoreCase(titulo)) {
                return pelicula;
            }
        }
        return null;
    }


    public List<Pelicula> getContenido() {
        return contenido;
    }

    public String getNombre() {
        return nombre;
    }
}
