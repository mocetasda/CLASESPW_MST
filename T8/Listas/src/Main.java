import java.util.ArrayList;
import java.util.Scanner;
import java.util.function.Predicate;

public class Main {
    public static void main(String[] args) {
        ArrayList<String> listaNombre = new ArrayList<>();
        listaNombre.add("Joaquin");
        listaNombre.add("Sebastian");
        listaNombre.add("Monica");
        listaNombre.add("Cecilia");
        listaNombre.add("Roberto");
        listaNombre.add("Manuel");
        //obtiene elementos -> get
        //System.out.println("Primero " +listaNombre.getFirst());
        //System.out.println("Ultimo " + listaNombre.getLast());
        //cambia un valor por otro -> set
        //listaNombre.set(1,"Juana");
        //System.out.println("En posición 1 " +listaNombre.get(1));
        /*for (String item:listaNombre){
            System.out.println(item);
        }*/
        /*for (int i = 0; i < listaNombre.size(); i++) {
            System.out.println(listaNombre.get(i));
        }*/
        // borrar elementos -> remove (pos) remove (elemento)
        // [Joaquin, Sebastian, Monica, Cecilia, Roberto, Manuel]
        //System.out.println("eliminado el elemento, ya no cuentes con "+ listaNombre.remove(2));
        //System.out.println("eliminado el elemento, ya no cuentes con "+ listaNombre.remove("Juana"));
        // NO SE MODIFICA EL TAMAÑO DE LA LISTA CON UN FOR EACH
        // Eliminar los nombre sque empiecen con M
        //Joaquin, Sebastian, Monica, Cecilia, Roberto, Manuel]
        /*listaNombre.removeIf(new Predicate<String>() {
            @Override
            public boolean test(String item) {
                // true -> el elemento se borra
                // false -> el elemento no se borra
                //return item.charAt(0) == 'M' && item.charAt(item.length()-1)=='l';
                return item.length() != 7;

            }
        });*/
        //listaNombre.clear();

        for (int i = 0; i < listaNombre.size(); i++) {
            if (listaNombre.get(i).equals("Monica")){
                listaNombre.set(i,"Juana");
            }
        }

        if (listaNombre.isEmpty()){
                System.out.println("No hay nombres en la lista");
            }

        System.out.println(listaNombre);
        System.out.println("El tamaño de la lista es " + listaNombre.size());


    }
}
