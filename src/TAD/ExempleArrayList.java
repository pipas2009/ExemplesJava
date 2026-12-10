package TAD;

import java.util.ArrayList;

public class ExempleArrayList {

    public static void main(String[] args) {
        ArrayList<Cotxe> parking;
        parking = new ArrayList<>();

        System.out.print("Is empty?" + parking.isEmpty());
        System.out.print("Is empty?" + parking.size());

        parking.add(new Cotxe("3456789",7));
        parking.add(new Cotxe("9835843",5));
        parking.add(new Cotxe("6798345",3));

        parking.remove(1);

        System.out.print("Is empty?" + parking.isEmpty());
        System.out.print("Is empty?" + parking.size());

        for(int i=0; i<parking.size(); i++){
            System.out.println(parking.get(i).matricula);
        }

    }

    public static class Cotxe{
        String matricula;
        int numPortes;

        public Cotxe(String m, int np){
            this.matricula=m; this.numPortes=np;
        }
    }

}
