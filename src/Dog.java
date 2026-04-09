class Dog extends Mammal {
    String breed;

    Dog(String name, int age, double weight, String furColor, String breed) {
        super(name, age, weight, furColor);
        this.breed = breed;
    }

    void eat() {
        System.out.println("Dog eats bones");
    }

    void getVoice() {
        System.out.println("Dog barks");
    }
}
