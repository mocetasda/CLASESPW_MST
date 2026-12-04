import Util.Posicion;
import model.Equipo;
import model.Jugador;
import model.Partido;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        int id=0;
        ArrayList<Jugador> lista;
        String [] posiciones = new String[]{"POR","DEF","MED","DEL"};
        Jugador vinicius = new Jugador(1,89,100000,"Vinicius", Posicion.DEL);
        Jugador pedri = new Jugador(2,95,200000,"Pedri",Posicion.MED);
        Jugador arbeloa = new Jugador(3,50000,"Alvaro",Posicion.DEF);
        Jugador lamine = new Jugador(4,350000,"Lamine",Posicion.DEL);
        Equipo madrid = new Equipo ("Real Madrid",900000);
        Equipo barsa = new Equipo("Barsa", 800000);

        Partido partido = new Partido(madrid,barsa);
        partido.disputar();
        //pedri.mostrarDatos();
        //madrid.getPlantilla().add(vinicius);
        //madrid.getPlantilla().add(lamine);
        //madrid.getPlantilla().add(pedri);
        madrid.ficharJugador(vinicius);
        madrid.ficharJugador(pedri);
        madrid.ficharJugador(lamine);
       //madrid.ficharJugador(arbeloa);
        madrid.venderJugador(1);
        madrid.mostrarDatos();
        //madrid.mostrarJugadoresEstrella();

    }
}
