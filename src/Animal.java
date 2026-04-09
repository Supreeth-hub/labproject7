abstract class Animal {
    String name;
    int age;
    double weight;

    // Constructors
    Animal() {}

    Animal(String name, int age, double weight) {
        this.name = name;
        this.age = age;
        this.weight = weight;
    }

    // Abstract methods
    abstract void eat();
    abstract void getVoice();

    public String toString() {
        return name + " " + age + " " + weight;
    }
}
