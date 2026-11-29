package Util;

public enum Posicion {
    //arrays conjunto de objetos con tamaño fijo donde se pueden cambiar los valores
    //conjunto de objetos con tamaño dijo, con valores predifinidos
    POR ("Portero", "alta"), DEL ("delantero","alta"), DEF ("defensa","media"), MED ("Medio","media");

    private String nombre;
    private String incidencia;

    private Posicion (String nombre, String incidencia){
        this.nombre=nombre;
        this.incidencia=incidencia;
    }
    public String getNombre() {
        return nombre;
    }
}
