package platzi.play.contenido;

import java.time.LocalDate;

public class Contenido {

    public String titulo;
    public String descripcion = "buen contenido";
    public int duracion;
    public LocalDate fechaEstreno;
    public double calificacion;
    public boolean disponible;
    public Genero genero;
    public Idioma idioma;
    public CalidadVideo calidadVideo;


    public Contenido(String titulo, int duracion, Genero genero) {
        this.titulo = titulo;
        this.duracion = duracion;
        this.genero = genero;
        this.fechaEstreno = LocalDate.now();
        this.disponible = true;
    }

    public Contenido(String titulo, int duracion, Genero genero, double calificacion) {
        this(titulo, duracion, genero);
        this.calificar(calificacion);
    }
    public void reproducir(){

        System.out.println("Reproduciendo pelicula " + titulo);
    }

    public String obtenerFichaTecnica(){

        return titulo + "\ncalificacion : " + calificacion + "\nAño de estreno ("+fechaEstreno+")" + "\nDescripcion : " + descripcion;
    }

    public void calificar(Double calificacion){

        if(calificacion>= 0 && calificacion<=5){
            this.calificacion = calificacion;
        }else {
            System.out.println("valor invalido");
        }
    }

    public boolean esPopular (Double calificacion){


        return calificacion>=4;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public int getDuracion() {
        return duracion;
    }

    public void setDuracion(int duracion) {
        this.duracion = duracion;
    }

    public LocalDate getFechaEstreno() {
        return fechaEstreno;
    }

    public void setFechaEstreno(LocalDate fechaEstreno) {
        this.fechaEstreno = fechaEstreno;
    }

    public double getCalificacion() {
        return calificacion;
    }

    public void setCalificacion(double calificacion) {
        this.calificacion = calificacion;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    public Genero getGenero() {
        return genero;
    }

    public void setGenero(Genero genero) {
        this.genero = genero;
    }
}
