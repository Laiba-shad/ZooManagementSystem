import java.util.ArrayList;

public class Main {

    static void main(String[] args) {

    //        Lion lion = new Lion("Simba", 5);
//        lion.makeSound();
//        Elephant elephant = new Elephant();
//        elephant.elephantProperties("Kiara", 7);
//        elephant.makeSound();
        Animal[] animals = new Animal[3];
        animals[0] = new Lion("Simba", 2);
        animals[1] = new Elephant();
        animals[2] = new Lion("Mufasa", 3);
        for (Animal a : animals) {
            a.makeSound();
        }

        System.out.println("Adding with arrayList");
        ArrayList<Animal> ani = new ArrayList<>();
        ani.add(new Lion("aaa", 7));
        ani.add(new Elephant());
        ani.remove(new Lion("bbb", 7));
        ani.remove(0);
        System.out.println("Siba removed");
        for (Animal animal : ani) {
            animal.makeSound();
        }
    }
}