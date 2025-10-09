package HomeWork_Zarubina;

public class Lesson_1{
    public static void main(String[] args){
        System.out.println("Привет, мир!");
        createInitials();
        getAge();
        calculationValue();
        getSum();
    }
    public static void createInitials(){
        String name = "Виктория";
        String surname = "Зарубина";
        System.out.print("Меня зовут " + name + " " + surname + ".");
    }
    public static void getAge(){
        int age = 43;
        System.out.println(" Мне " + age + " года.");
    }
    public static void calculationValue(){
        double a;
        int b = 15;
        int c = 45;
        a = 4 * (b + c - 1)/2;
        System.out.println("Значение по формуле: " + a);
    }
    public static void getSum(){
        int n = 26;
        int c = n%10;
        int b = (n - c)/10;
        System.out.println(b + c + "(" + b + " + " + c +")");
    }
    //В переменной n хранится трёхзначное число. Создайте программу, вычисляющую и
    //выводящую на экран сумму цифр n. Например: n =126, в результате мы должны получить
    //9 (1+2+6)
}
