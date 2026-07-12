public class Coversor {
    public static void main (String[] args){
       final double valorPolegada = 39.37;

        for(int i = 1; i<41; i++){
            double poleg = i * valorPolegada;
            poleg = Math.round(poleg * 100.0)/100.0;
            System.out.println(i+" Metro(s) = " + poleg + " Polegadas");
            if(i % 12 == 0) {
                System.out.println("");
            }

        }

    }
}
