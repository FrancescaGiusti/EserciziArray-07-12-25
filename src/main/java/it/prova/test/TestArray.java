package it.prova.test;

import it.prova.utility.Esercizi;

public class TestArray {

    public static void main(String[] args) {
        Esercizi esercizi = new Esercizi();
        //Test per vedere se i due array sono multipli tra loro
        int[] numeri = {1, 2, 3, 4, 5, 6};
        int[] multipli = {4, 5, 8, 9, 10, 55};
        int[] multipli2 = {1, 4, 6, 8, 10, 12};
        boolean result1 = esercizi.verficaSeMultipliTraLoro(numeri, multipli);
        System.out.println("I due array sono tra di loro multipli? " + result1);
        boolean result2 = esercizi.verficaSeMultipliTraLoro(multipli2, numeri);
        System.out.println("I due array sono tra di loro multipli? " + result2);

        //Test per vedere se la quantità di numeri pari e dispari in un array è uguale
        int[] numeri3 = {4, 5, 8, 9, 10, 56};
        boolean result3 = esercizi.calcolaSeTantiDispariQuantiPari(numeri3);
        System.out.println("La quantità di numeri pari e dispari è uguale? " + result3);

        //Test per vedere se la differenza tra numeri che si trovano in posizione pari e dispari di un array è maggiore di zero
        int[] numeri4 = {4, 5, 8, 2, 3, 7};
        boolean result4 = esercizi.verificaSeDifferenzaPosizioniPariConDispariRisultaPositivo(numeri4);
        System.out.println("La quantità di numeri pari e dispari è uguale? " + result4);

        //Test per vedere quanti numeri sono divisibili per un altro
        int[] numeri5 = {4, 5, 8, 2, 3, 7};
        int divisore = 3;
        int result5 = esercizi.quantiSonoDivisibiliPer(numeri5, divisore);
        System.out.println("Quanti numeri dell'array sono divisibili per " + divisore + "? " + result5);






    }
}
