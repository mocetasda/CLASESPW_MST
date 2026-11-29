package model;

import Util.Posicion;

public class Jugador {
    private int id, calidad, precio;
    private String nombre;
    private boolean estrella;

    private Posicion posicion;

    public Jugador (){};

    public Jugador(int id, int calidad, int precio, String nombre, Posicion posicion) {
        this.id = id;
        this.calidad = calidad;
        this.precio = precio;
        this.nombre = nombre;
        this.posicion = posicion;
        this.estrella = this.calidad > 90;
    }

    public Jugador(int id, int precio, String nombre, Posicion posicion) {
        this.id = id;
        this.precio = precio;
        this.nombre = nombre;
        this.posicion = posicion;
        this.calidad = (int)  (Math.random()*21+60);// aleatorio entre 60 - 80
        
    }

    public void mostrarDatos (){
        System.out.println("id = " +id);
        System.out.println("nombre = " +nombre);
        System.out.println("calidad = " +calidad);
        System.out.println("precio = " +precio);
        System.out.println("posicion = " +posicion.getNombre());
        System.out.println("estrella = " +estrella);

    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getCalidad() {
        return calidad;
    }

    public void setCalidad(int calidad) {
        this.calidad = calidad;
    }

    public int getPrecio() {
        return precio;
    }

    public void setPrecio(int precio) {
        this.precio = precio;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Posicion getPosicion() {
        return posicion;
    }

    public void setPosicion(Posicion posicion) {
        this.posicion = posicion;
    }

    public boolean isEstrella() {
        return estrella;
    }

    public void setEstrella(boolean estrella) {
        this.estrella = estrella;
    }
}
