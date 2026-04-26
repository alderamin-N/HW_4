package homework_4;

import java.util.Scanner;

public class BreakContinue {

    public static void main(String[] args){
        //sumPositiveNumbers();
        //missNumber();
        //printPositiveNumbers();
        //closeStop();
    }



    public static void sumPositiveNumbers(){
        Scanner scanner = new Scanner(System.in);
        int sum = 0;
        while(true){
            System.out.print("Введите число: ");
            int number = scanner.nextInt();

            if(number < 0){
                break;
            }
            sum += number;
        }
        System.out.println(sum);
    }

    public static void missNumber(){
        for( int i = 1; i < 21; i++){
            if(i % 3 == 0){
                continue;
            }
            System.out.println(i);
        }
    }

    public static void printPositiveNumbers(){
        Scanner scanner = new Scanner(System.in);

        while(true){
            System.out.print("Введите целое положительное число: ");
            int number = scanner.nextInt();

            if (number == 0){
                break;
            }
            if(number < 0){
                continue;
            }
            System.out.println(number);
        }
    }

    public static void closeStop(){
        Scanner scanner = new Scanner(System.in);

        while(true){
            System.out.print("Введите любую строку: ");
            String line = scanner.nextLine();

            if(line.equals("stop")){
                break;
            }
            System.out.println(line);
        }
    }
}
