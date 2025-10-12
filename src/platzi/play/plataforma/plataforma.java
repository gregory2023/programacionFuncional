package platzi.play.plataforma;

import platzi.play.contenido.*;
import platzi.play.exepcion.ContenidoExistenteExeption;
import platzi.play.util.fileUtils;

import java.util.*;

public class plataforma {
    private String nombre;
    private List<Contenido> contenido;
    private Map<Contenido,Integer> vizualizaciones;

    public plataforma(String nombre){
        this.nombre = nombre;
        this.contenido = new ArrayList<>(); //AGREGACION
        this.vizualizaciones = new HashMap<>();
    }

    public void agregarPelicula(Contenido elemento){
        Contenido contenido = this.buscarPorTitulo(elemento.getTitulo());
        if(contenido !=null){
            throw new ContenidoExistenteExeption(contenido.titulo);
        }
        fileUtils.escribirContenido(elemento);
        this.contenido.add(elemento);
    }

    public void reproducir(Contenido contenido){
        int conteoVisualizaciones = vizualizaciones.getOrDefault(contenido,0);
        System.out.println("la contenido " + contenido.getTitulo() + " ha sido reproducida " + conteoVisualizaciones + " de veces ");

        this.contadorVizualizaciones(contenido);
        contenido.reproducir();
    }
    public void contadorVizualizaciones(Contenido contenido){
        int conteoActual=vizualizaciones.getOrDefault(contenido,0);
        vizualizaciones.put(contenido,conteoActual+1);
    }

    public List<String> getTitulos(){
        return contenido.stream()
                .map(Contenido::getTitulo)
                .toList();
    }

    public List<ResumenContenido> getResumenes(){
        return contenido.stream()
                .map(c -> new ResumenContenido(c.getTitulo(),c.getDuracion(),c.getGenero()))
                .toList();
    }


    public void eliminarPelicula(Contenido elemento){

        this.contenido.remove(elemento);

    }

    public Contenido buscarPorTitulo(String titulo) {
        return  contenido.stream()
                .filter(Pelicula->Pelicula.getTitulo().equalsIgnoreCase(titulo))
                .findFirst()
                .orElse(null);
    }
    public List<Pelicula>  getPeliculas(){
        return contenido.stream()
                .filter(contenido -> contenido instanceof Pelicula)
                .map(cntenidoFiltrado ->(Pelicula)cntenidoFiltrado)
                .toList();
    }
    public List<Documental>  getDocumentales(){
        return contenido.stream()
                .filter(contenido -> contenido instanceof Documental)
                .map(cntenidoFiltrado ->(Documental)cntenidoFiltrado)
                .toList();
    }
    public int getDuracionTotal(){
        return contenido.stream()
                .mapToInt(Contenido::getDuracion)
                .sum();
    }

    public List<Contenido> getPeliculasPopulares(int limite){
        return contenido.stream()
                .sorted(Comparator.comparingDouble(Contenido::getCalificacion).reversed())
                .limit(limite)
                .toList();
    }

    public List<Contenido> getRangoPelicula(int mimimo , int maximo){
        return contenido.stream()
                .filter(pelicula -> pelicula.getDuracion() >= mimimo && pelicula.getDuracion() <= maximo)
                .toList();
    }

    public Contenido MejorPeliculaCalificacion(){
        return contenido.stream()
                .max(Comparator.comparing(Contenido::getCalificacion))
                .orElse(null);
    }

    public Contenido peorPeliculaCalificacion(){
        return contenido.stream()
                .min(Comparator.comparing(Contenido::getCalificacion))
                .orElse(null);
    }

    public List<Contenido> buscarPorGenero(Genero genero){
        return contenido.stream()
                .filter(contenido->contenido.getGenero().equals(genero))
                .toList();

    }

    public List<Contenido> getContenido() {
        return contenido;
    }

    

    public String getNombre() {
        return nombre;
    }
}
