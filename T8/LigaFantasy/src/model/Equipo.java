package model;

import java.util.ArrayList;
import java.util.function.Predicate;

public class Equipo {

    private String nombre;
    private int presupuesto, calidad, puntos;

    private ArrayList<Jugador> plantilla;

    public Equipo (){};
    public Equipo (String nombre, int presupuesto){
        this.nombre = nombre;
        this.presupuesto = presupuesto>10000000 ? 1000000 : presupuesto;
        this.plantilla = new ArrayList<>();
        // this.punto = 0
        // this calidad
    }
    public Equipo (String nombre, int presupuesto, ArrayList<Jugador> plantilla){
        this.nombre = nombre;
        this.presupuesto = presupuesto>1000000 ? 1000000 : presupuesto;
        this.plantilla = plantilla;
        // this.punto = 0
        for (Jugador item:plantilla){
            calidad+= item.getCalidad();
        }
        calidad /= plantilla.size();
    }
    //TODO -> completar los métodos del equipo
    // fichar
    //vender
    //mostrarJugadores
    // mostrarEstrellañ

    public void venderJugador(int id){
        boolean borrado=plantilla.removeIf(new Predicate<Jugador>() {
            @Override
            public boolean test(Jugador jugador) {
                return jugador.getId() == id;
            }
        });
        /*for (Jugador item:plantilla){
            if(item.getId() == id){
                presupuesto += item.getPrecio();
                plantilla.remove(item);
                System.out.println("Jugador vendido por "+item.getPrecio());
                return;
            }
        }*/
        System.out.println(borrado ? "Borrado correctamente" : "No se encuentra");

    }
    public void ficharJugador (Jugador jugador){
        if(presupuesto>jugador.getPrecio() && plantilla.size()<3){
        this.presupuesto -= jugador.getPrecio();
        this.plantilla.add(jugador);
            System.out.println("Fichado!!");
        }else{
            System.out.println("No tienes suficiente dinero");
        }
    };

    public void mostrarJugadoresEstrella(){
        for(Jugador item:plantilla){
            if(item.isEstrella()){
                item.mostrarDatos();
            }
        }
    }

    public void mostrarJugadores (){
        for (Jugador item:plantilla){
            System.out.println("Mostrando datos de " +item.getNombre());
            item.mostrarDatos();
        }
    }

    //TODO->cOMPLETAR EL MODELO DE LA LIGA
    /*
    clase -> liga
    nombre : string
    equipos : ArrayList<equipo>
    ganador : Equipo
    ?¿-> atributo

     */

    public void mostrarDatos(){
        System.out.println("nombre = " +nombre);
        System.out.println("presupuesto = " +presupuesto);
    }
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getPresupuesto() {
        return presupuesto;
    }

    public void setPresupuesto(int presupuesto) {
        this.presupuesto = presupuesto;
    }

    public ArrayList<Jugador> getPlantilla() {
        return plantilla;
    }

    public void setPlantilla(ArrayList<Jugador> plantilla) {
        this.plantilla = plantilla;
    }

    public int getCalidad() {
        return calidad;
    }

    public void setCalidad(int calidad) {
        this.calidad = calidad;
    }

    public int getPuntos() {
        return puntos;
    }

    public void setPuntos(int puntos) {
        this.puntos = puntos;
    }
}
