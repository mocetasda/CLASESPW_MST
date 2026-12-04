package model;

public class Partido {
    private Equipo equipoLocal, equipoVisitante;
    private int golesLocal, golesVisitante;
    private String fecha;

    public Partido (){}

    public Partido (Equipo equipoLocal, Equipo equipoVisitante){
        this.equipoLocal=equipoLocal;
        this.equipoVisitante=equipoVisitante;
    }

    public void disputar(){}
    //TODO
    // cada vez que se juega un partido es random (0-3) -> a cada equipo
    // local:3 Visitante:2 -> EL +3 puntos
    // local:2 Visitante:3 -> Ev +3 puntos
    // local:2 Visitante:2 -> Ev/eL +1puntos
    public Equipo getEquipoLocal() {
        return equipoLocal;
    }

    public void setEquipoLocal(Equipo equipoLocal) {
        this.equipoLocal = equipoLocal;
    }

    public Equipo getEquipoVisitante() {
        return equipoVisitante;
    }

    public void setEquipoVisitante(Equipo equipoVisitante) {
        this.equipoVisitante = equipoVisitante;
    }

    public int getGolesLocal() {
        return golesLocal;
    }

    public void setGolesLocal(int golesLocal) {
        this.golesLocal = golesLocal;
    }

    public int getGolesVisitante() {
        return golesVisitante;
    }

    public void setGolesVisitante(int golesVisitante) {
        this.golesVisitante = golesVisitante;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }
}
