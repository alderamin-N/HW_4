package homework_4;

import java.util.Scanner;

public class WhileSolver {

    public static void main(String[] args){
       // faktorial();
        //printEvenNumber();
      //  printBackNumbers();
    }




    public static void faktorial(){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите любое целое число: ");
        int n = scanner.nextInt();
        int result = 1;
        int i = 1;
        while(i <= n){
            result = i * result;
            i ++;
        }
        System.out.println(result);
    }

    public static void printEvenNumber(){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите целое число: ");
        int number = scanner.nextInt();
        int i = 1;
        while(i <= number){
            if(i % 2 == 0){
                System.out.println(i);
            }
            i++;
        }
    }

    public static void printBackNumbers(){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите целое положительное число: ");
        int number = scanner.nextInt();
        while(number > 0){
            System.out.println(number);
            number--;
        }
    }
}
