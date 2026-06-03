package es1;

import java.util.Scanner;

public class Main {

    public static boolean stringaPariDispari (String PariDispari){
        if (PariDispari.length()%2 == 0){
            return true;
        }else{
            return false;
        }
    }

    public static boolean annoBisestile (int Anno){
        if (Anno%4!=0){
            return false;
        }else if(Anno%100!=0){return true;
        }else if(Anno%100==0 && Anno%400==0){return true;
        }else{return false;}
    }


    public static void main(String[] args) {

    Scanner scanner = new Scanner(System.in);

//    PariDispari
    System.out.println("Inserisci una frase:");
    String PariDispari = scanner.nextLine();
    boolean Risultato = stringaPariDispari(PariDispari);
    System.out.println(Risultato);

//    AnnoBisestile
    System.out.println("Inserisci un anno:");
    int Anno = Integer.parseInt(scanner.nextLine());
    boolean Risultato2 = annoBisestile(Anno);
    System.out.println(Risultato2);

    }

}
