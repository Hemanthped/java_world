package control;

import java.util.Scanner;

public class Dowhile {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String input;
        do{
            System.out.printf("Enter your name:");
            input = scanner.nextLine();
        }while (input.length()<2);
    }
}
