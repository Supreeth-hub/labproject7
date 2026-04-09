class Pigeon extends Bird {
    String species;

    Pigeon(String name, int age, double weight, String featherColor, String species) {
        super(name, age, weight, featherColor);
        this.species = species;
    }

    void eat() {
        System.out.println("Pigeon eats grains");
    }

    void getVoice() {
        System.out.println("Pigeon coos");
    }
}
