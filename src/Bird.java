class Bird extends Animal {
    String featherColor;

    Bird(String name, int age, double weight, String featherColor) {
        super(name, age, weight);
        this.featherColor = featherColor;
    }

    void eat() {
        System.out.println("Bird eats seeds");
    }

    void getVoice() {
        System.out.println("Bird chirps");
    }
}