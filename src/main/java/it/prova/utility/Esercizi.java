package it.prova.utility;

public class Esercizi {

    public boolean verficaSeMultipliTraLoro(int[] valori, int[] multipli) {
        for (int i = 0; i < valori.length; i++) {
            if (valori[i] % multipli[i] != 0) {
                return false;
            }
        }
        return true;
    }

    public boolean calcolaSeTantiDispariQuantiPari(int[] input) {
        int valoriPari = 0;
        int valoriDispari = 0;
        for (int i = 0; i < input.length; i++) {
            if (input[i] % 2 == 0) {
                valoriPari++;
            } else {
                valoriDispari++;
            }
        }
       return valoriPari == valoriDispari;
    }

    public boolean verificaSeDifferenzaPosizioniPariConDispariRisultaPositivo(int [] input){
        int sommaPosizionePari = input[0];
        int sommaPosizioneDispari = 0;
        for (int i = 1; i < input.length; i++) {
            if (i % 2 == 0) {
                sommaPosizionePari += input[i];
            } else {
                sommaPosizioneDispari += input[i];
            }
        }
        return sommaPosizionePari - sommaPosizioneDispari > 0;
    }

   public int quantiSonoDivisibiliPer(int[] valori, int divisore) {
        int result = 0;
        for (int i = 0; i < valori.length; i++) {
            if (valori[i] % divisore == 0) {
                result++;
            }
        }
        return result;
   }
}
