public abstract class Animal {
    String name;
    int age;
    String sound;
    private static void sleep(){
        System.out.println("sleepy zzz");
    }
    abstract void makeSound();
}
class Lion extends Animal {
    @Override
    void makeSound() {
        System.out.println("lion roar sound");
    }
    Lion(String name, int age){
        this.age = age;
        this.name = name;
        System.out.println("Lion" + name + age);
    }

}
class Elephant extends Animal{
    @Override
    void makeSound() {
        String sound = "pooo";
        this.sound = sound;
        System.out.println("Elephant sound: " + sound);
    }
    void elephantProperties(String name, int age){
        System.out.println("Elephent attributes:" + name + age);
    }
}

