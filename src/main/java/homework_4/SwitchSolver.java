package homework_4;

import java.sql.SQLOutput;
import java.util.Scanner;

public class SwitchSolver {

    public static void main(String[] args){
        //printDay();
       // printPrice();
       // printGrade();
       // printCommand();
        calculateNumbers();
    }


    public static void printDay(){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите число от 1 до 7: ");
        int number = scanner.nextInt();
        String resultWeek = "";
        switch(number){
            case 1:
                resultWeek = "Понедельник";
                break;
            case 2:
                resultWeek = "Вторник";
                break;
            case 3:
                resultWeek = "Среда";
                break;
            case 4:
                resultWeek = "Четверг";
                break;
            case 5:
                resultWeek = "Пятница";
                break;
            case 6:
                resultWeek = "Суббота";
                break;
            case 7:
                resultWeek = "Воскресенье";
                break;
            default:
                resultWeek = "Нет такого дня недели";
        }
        System.out.println(resultWeek);
    }

    public static void printPrice(){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите число от 1 до 7: ");
        int day = scanner.nextInt();
        int price = 0;
        if(day > 0 && day < 6){
            price = 300;
        }
        else if (day > 5 && day < 8){
            price = 450;
        }
        System.out.println("Стоимость билета составляет: " + price + " рублей");
    }

    public static void printGrade(){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите вашу оценку от 0 до 100: ");
        int points = scanner.nextInt();
        char grade = 'F';
        if (points < 101 && points > 89){
            grade = 'A';
        } else if (points < 90 && points > 79) {
            grade = 'B';
        } else if (points < 80 && points > 69) {
            grade = 'C';
        } else if (points < 70 && points > 59) {
            grade = 'D';
        }else if ((points <= 0) || (points > 100)){
            System.out.println("Такой оценки не существует");
            grade = 'N';
        }
        System.out.println(grade);
    }

    public static void printCommand(){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите команду \"start\", \"stop\",\n" +
                " \"restart\" или \"status\": ");
        String line = scanner.nextLine();
        String command = "";
        switch (line){
            case "start":
                command = "Система запущена";
                break;
            case "stop":
                command = "Система остановлена";
                break;
            case "restart":
                command = "Система запущена заново";
                break;
            case "status":
                command = "Проверка статуса системы";
                break;
            default:
                command = "Нет такой команды";
        }
        System.out.println(command);
    }

    public static void calculateNumbers(){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите оператор +, -, *, /: ");
        String operator = scanner.nextLine();
        System.out.print("Введите первое число: ");
        int num1 = scanner.nextInt();
        System.out.print("Введите второе число: ");
        int num2 = scanner.nextInt();

        int result;
        double resultTwo;
        switch (operator){
            case "+":
                result = num1 + num2;
                System.out.println(result);
                break;
            case "-":
                result = num1 - num2;
                System.out.println(result);
                break;
            case "*":
                result = num1 * num2;
                System.out.println(result);
                break;
            case "/":
                if (!(num2 == 0)){
                    resultTwo = (double) (num1 / num2);
                    System.out.println(resultTwo);
                    break;
                }
                else System.out.println("Деление на 0 невозможно.");
                break;
            default:
                System.out.println("Вы ввели неверный оператор.");
        }

    }

}
