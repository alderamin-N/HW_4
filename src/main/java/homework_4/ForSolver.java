package homework_4;

import java.util.Scanner;

public class ForSolver {

    public static void main (String[] args){
       // printNumber();
       // printSum();
       // multiplyNumber();
        //checkSimpleNumber();
        //printNum();
    }


    public static void printNumber(){
        for(int i = 1; i < 101; i++){
            if (i % 3 == 0){
                System.out.println(i);
            }
        }
    }

    public static void printSum(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите любое целое число: ");
        int number = scanner.nextInt();
        int sum = 0;
        for (int i = 1; i <= number; i++){
            sum += i;
        }
        System.out.println(sum);
    }

    public static void multiplyNumber(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Ввведите любое число: ");
        int num = scanner.nextInt();
        for (int i = 1; i < 11; i++){
            System.out.println(num + " * " + i + " = " + num * i);
        }
    }

    public static void checkSimpleNumber(){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите целое число: ");
        int num = scanner.nextInt();
        boolean isPrime = true;

        if(num == 2){
            System.out.println("Число простое");
            return;
        }
        else{
            for(int i = 2; i < num - 1; i++){
                if (num % i == 0){
                    isPrime = false;
                    break;
                }
            }
        }

        if(isPrime){
            System.out.println("Число простое.");
        }
        else {
            System.out.println("Число непростое");
        }
    }

    public static void printNum(){
        for(int i = 1; i < 11; i++){
            System.out.println(i);
        }
    }

}
