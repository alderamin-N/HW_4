package homework_4;

import java.util.Scanner;

public class DoWhileSolver {

    public static void main(String[] args){
        //findPositiveNumber();
        //checkPassword();
       // printNumberto10();
       // closeExit();
       // countNumber();
    }


    public static void findPositiveNumber(){
        Scanner scanner = new Scanner(System.in);
        int number;
        do{
            System.out.print("Введите целое число: ");
            number = scanner.nextInt();
        }
        while(number <= 0);
    }

    public static void checkPassword(){
        Scanner scanner = new Scanner(System.in);
        String password = "Home@4";
        String passwordUser;
        do{
            System.out.print("Введите пароль: ");
            passwordUser = scanner.nextLine();
        }
        while (!(passwordUser.equals(password)));
    }

    public static void printNumberto10(){
        int i = 1;
        do{
            System.out.println(i);
            i++;
        }
        while(i < 11);
    }

    public static void closeExit(){
        Scanner scanner = new Scanner(System.in);
        String command = "exit";
        String commandUser;
        do{
            System.out.print("Введите команду: ");
            commandUser = scanner.nextLine();
        }
        while (!(commandUser.equals(command)));
    }

    public static void countNumber(){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите целое число: ");
        int number = scanner.nextInt();
        int count = 0;
        do{
            number = number / 10;
            count++;
        }
        while(number > 0);
        System.out.println(count);
    }

}
