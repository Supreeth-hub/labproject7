class Mammal extends Animal {
    String furColor;

    Mammal() {}

    Mammal(String name, int age, double weight, String furColor) {
        super(name, age, weight);
        this.furColor = furColor;
    }

    void eat() {
        System.out.println("Mammal eats food");
    }

    void getVoice() {
        System.out.println("Mammal sound");
    }
}
