package HomeWork_Zarubina;

public class Lesson_1{
    public static void main(String[] args){
        System.out.println("Привет, мир!");
        createInitials();
        getAge();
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
}
