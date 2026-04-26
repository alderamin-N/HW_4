package homework_4;

import java.util.Scanner;

public class IfElseSolver {

    public static void main(String[] args){
        //checkNumber();
        //findNumber();
        //printGrade();
       // checkParity();
        //findDiscount();
        //printResult();
    }


    public static void checkNumber(){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите число: ");
        int number = scanner.nextInt();
        String result = "Число положительное";
        if(number < 0){
            result = "Число отрицательное";
        }
        else if(number == 0){
            result = "Число равно нулю";
        }
        System.out.println(result);
    }

    public static void findNumber(){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите первое число: ");
        int num1 = scanner.nextInt();
        System.out.print("Введите второе число: ");
        int num2 = scanner.nextInt();
        int result = num1;
        if (num2 > num1){
            result = num2;
        }
        System.out.println(result);
    }

    public static void printGrade(){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите любое число от 1 до 5: ");
        int grade = scanner.nextInt();
        String result = "";
        switch (grade){
            case 1:
                result = "Неудовлетворительно";
                break;
            case 2:
                result = "Неудовлетворительно";
                break;
            case 3:
                result = "Удовлетворительно";
                break;
            case 4:
                result = "Хорошо";
                break;
            case 5:
                result = "Отлично";
                break;
            default:
                result = "Нет такой оценки";
        }
        System.out.println(result);
    }

    public static void checkParity(){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите любое число: ");
        int number = scanner.nextInt();
        String result = "Число четное";
        if (!(number % 2 == 0)){
            result = "Число нечетное";
        }
        System.out.println(result);
    }
    
    public static void findDiscount(){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите свой возраст: ");
        int age = scanner.nextInt();
        int discount = 0;
        if(age > 0 && age < 18){
            discount = 25;
        } else if (age >= 65) {
            discount = 30;
        }
        else if(age < 0){
            System.out.println("Вы ввели некорректный возраст.");
        }
        System.out.println("Ваша скидка составляет: " + discount + " %");
    }

    public static void printResult(){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите свой балл: ");
        int points = scanner.nextInt();
        String grade = "Неудовлетворительно";
        if (points > 89 && points < 101){
            grade = "Отлично";
        } else if (points > 74 && points < 90) {
            grade = "Хорошо";
        } else if (points > 59 && points < 75){
            grade = "Удовлетворительно";
        } else if ((points > 100) || (points < 0)) {
            grade = "Нет такой оценки";
        }
        System.out.println("Ваша оценка по баллам: " + grade);
    }



}
