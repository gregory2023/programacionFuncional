package platzi.play.exepcion;

public class PeliculaExistenteExeption extends RuntimeException{

    public PeliculaExistenteExeption(String titulo) {
        super(" El contenido  " + titulo + " ya existe ");
    }
}
