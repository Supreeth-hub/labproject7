class Fish extends Animal {
    String waterType;

    Fish(String name, int age, double weight, String waterType) {
        super(name, age, weight);
        this.waterType = waterType;
    }

    void eat() {
        System.out.println("Fish eats algae");
    }

    void getVoice() {
        System.out.println("Fish makes bubbles");
    }
}
