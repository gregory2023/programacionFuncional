package platzi.play.exepcion;

public class ContenidoExistenteExeption extends RuntimeException{

    public ContenidoExistenteExeption(String titulo) {
        super(" El contenido  " + titulo + " ya existe ");
    }
}
