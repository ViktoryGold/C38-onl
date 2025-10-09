package HomeWork_Zarubina;

public class Lesson_1{
    public static void main(String[] args){
        System.out.println("Привет, мир!");
        createInitials();
        getAge();
        calculationValue();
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
    //Напишите приложение, которое будет рассчитывать и выведите значение по формуле:
    //а=4*(b+c-1)/2; b и c задаем в коде самостоятельно
    public static void calculationValue(){
        double a;
        int b = 15;
        int c = 45;
        a = 4 * (b + c - 1)/2;
        System.out.println("a");
    }
}
