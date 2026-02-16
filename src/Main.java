//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Animal animal = new Animal();

        Dog myDod = new Dog();
        Cat myCat = new Cat();
        Bird myBird = new Bird();

        animal.makeSound();
        System.out.println("Our dog : ");
        myDod.makeSound();
        System.out.println("Our cat : ");
        myCat.makeSound();

        myBird.fly();
        System.out.println("Our bird: ");
        myBird.fly();
        System.out.println("Our bird ");
        myBird.makeSound();


    }
}