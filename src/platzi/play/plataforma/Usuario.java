package platzi.play.plataforma;

import platzi.play.contenido.Pelicula;

import java.time.LocalDateTime;

public class Usuario {

    public String nombre;
    public int edad;
    public String mail;



    public Usuario(String nombre, String mail) {
        this.nombre = nombre;
        this.mail = mail;
        this.FechaRegistro = LocalDateTime.now();
    }

    public LocalDateTime getFechaRegistro() {
        return FechaRegistro;
    }

    public void setFechaRegistro(LocalDateTime fechaRegistro) {
        FechaRegistro = fechaRegistro;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public String getMail() {
        return mail;
    }

    public void setMail(String mail) {
        this.mail = mail;
    }

    public LocalDateTime FechaRegistro;

    public void ver(Pelicula Mipelicula){
        System.out.println(nombre + " esta viendo");
        Mipelicula.reproducir();
    }
}
