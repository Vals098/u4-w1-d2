package es3;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        String stringa = "";

        while(!stringa.equals(":q")){
            System.out.println("Scrivi una frase:");
            stringa = scanner.nextLine();

            if(stringa.equals(":q")){break;
            }else{
            for (int i = 0; i < stringa.length(); i++) {
                if(i<stringa.length()-1)
                    System.out.println(stringa.charAt(i) + ",");
                else System.out.println(stringa.charAt(i));
            }}

        }

    }

}
