package platzi.play.exepcion;

public class PeliculaExistenteExeption extends RuntimeException{

    public PeliculaExistenteExeption(String titulo) {
        super(" la pelicula  " + titulo + " ya existe ");
    }
}
