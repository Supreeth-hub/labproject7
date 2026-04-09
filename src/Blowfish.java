class Blowfish extends Fish {

    Blowfish(String name, int age, double weight, String waterType) {
        super(name, age, weight, waterType);
    }

    void eat() {
        System.out.println("Blowfish eats small creatures");
    }

    void getVoice() {
        System.out.println("Blowfish sound");
    }
}
