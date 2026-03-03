package es.studium.practica4psp;

public class Main {

    public static void main(String[] args) {

        Modelo modelo = new Modelo();
        Vista vista = new Vista();
        new Controlador(vista, modelo);

    }
}