//public class Main{
//    public static void main(String[] args){
//
////        This is first brocode practice
//        String name = "Bro code";
//        int gta =6;
//        double pi = 3.14159;
//        char gender = 'M';
//        boolean isAdmin = true;
//
//        System.out.println("His name is " + name);
//        System.out.println("His gta is " + gta);
//        System.out.println("pi nomber is " + pi);
//        System.out.println("His gender is " + gender);
//        System.out.println("is he Admin" + isAdmin);
//    }
//
//
//}

import java.util.Scanner;
public class Main{
    public static void main(String[] args){

        Scanner imput = new Scanner(System.in);

        System.out.print("what is your name: ");
        String name = imput.nextLine();

        System.out.print("what is your age: ");
        int age = imput.nextInt();

        System.out.println("nice to meet you " + name);
        System.out.println("you are " + age + " years old");







    }
}