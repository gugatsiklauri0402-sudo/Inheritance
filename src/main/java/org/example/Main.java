package org.example;

import java.util.concurrent.Callable;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static void main(String[] args) {
ManualCourse manual1 = new ManualCourse();
manual1.name = "სალომე";
manual1.lastName = "უგუნურაშვილი";
manual1.age = 23;

        System.out.println(manual1.name+" "+manual1.lastName+" "+manual1.age+ " " + manual1.finalscore());

    AutomationCourse automation1 = new AutomationCourse();
    automation1.name = "გუგა";
    automation1.lastName = "წიკლაური";
    automation1.age = 23;
        System.out.println(automation1.name +" "+automation1.lastName + " " + automation1.age + " " + automation1.finalscore());

Dog dog1 = new Dog();
dog1.age = 3;
dog1.leg = 4;
   dog1.voice = "bark";

        System.out.println(dog1.age+" "+dog1.leg+" "+dog1.voice);
       Cat cat1 = new Cat();

cat1.voice = "meaw";
cat1.leg = 4;
cat1.age = 3;

        System.out.println(cat1.voice+" "+cat1.leg+" "+cat1.age);





    }
}