public class Main {
    public static void main(String[] args) {

        Animal[] animals = new Animal[3];

        animals[0] = new Dog("Tommy", 3, 10.5, "Brown", "Labrador");
        animals[1] = new Blowfish("Bubbles", 1, 0.5, "Saltwater");
        animals[2] = new Pigeon("Piku", 2, 1.2, "Gray", "Rock Pigeon");

        for (Animal a : animals) {
            System.out.println(a);
            a.eat();
            a.getVoice();
            System.out.println("-----");
        }
    }
}

