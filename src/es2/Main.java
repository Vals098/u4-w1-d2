package es2;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Scrivi un numero intero:");
        int intero = Integer.parseInt(scanner.nextLine());

        switch(intero){
            case 0 -> System.out.println("zero");
            case 1 -> System.out.println("uno");
            case 2 -> System.out.println("due");
            case 3 -> System.out.println("tre");
            default -> System.out.println("Errore");
        }

    }


}
