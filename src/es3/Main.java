package es3;

import java.util.Scanner;

public class Main {

     static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        String stringa = "";

        while(true){

            System.out.println("Scrivi una frase:");
            stringa = scanner.nextLine();

//     ferma il while se la stringa è uguale a :q e non entrare nel for
            if(stringa.equals(":q")){break;
            }else{
            for (int i = 0; i < stringa.length(); i++) {

                char carattere = stringa.charAt(i);

//        evito gli spazi
             if(carattere != ' ') {
//        evito di mettere la "," alla fine
               if (i < stringa.length() - 1)
                 System.out.print(stringa.charAt(i) + ",");
               else System.out.print(stringa.charAt(i));
               }
            }
//            vai a capo alla fine del for
                System.out.println();

            }

        }

    }

}
