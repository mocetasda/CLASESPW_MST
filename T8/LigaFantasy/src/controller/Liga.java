package controller;

import model.Equipo;
import model.Jugador;
import model.Partido;

import java.lang.reflect.Array;
import java.util.ArrayList;

public class Liga {
    private String nombre;
    private ArrayList<Equipo> equipos;
    private ArrayList<Jugador> jugadores;

    private Equipo campeon;

    private ArrayList<Partido> partidos;

    public Liga(){}

    public Liga (String nombre){
        this.nombre=nombre;
    }

    //equipos.add(new Equipo ())

    //TODO
    /*
     inscribir equipo
     inscribir jugador
     fichar jugador
     realizar calendario -> 4 equipos [A,B,C,D]
     a-b, a-c, a-d, b-c, b-d, c-d
     */

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public ArrayList<Equipo> getEquipos() {
        return equipos;
    }

    public void setEquipos(ArrayList<Equipo> equipos) {
        this.equipos = equipos;
    }

    public ArrayList<Jugador> getJugadores() {
        return jugadores;
    }

    public void setJugadores(ArrayList<Jugador> jugadores) {
        this.jugadores = jugadores;
    }

    public Equipo getCampeon() {
        return campeon;
    }

    public void setCampeon(Equipo campeon) {
        this.campeon = campeon;
    }

    public ArrayList<Partido> getPartidos() {
        return partidos;
    }

    public void setPartidos(ArrayList<Partido> partidos) {
        this.partidos = partidos;
    }
}
