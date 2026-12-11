class NoodleMeal extends FoodItem {
    String sauceOrPairing;

    NoodleMeal(String name, String price, String calories, String nutrition, String healthBenefits,
               String trivia, String sauceOrPairing) {
        super(name, price, calories, nutrition, healthBenefits, trivia);
        this.sauceOrPairing = sauceOrPairing;
    }

    @Override
    void display() {
        printBaseDetails();
        System.out.println("Sauce / Pairing: " + sauceOrPairing);
        System.out.println("Trivia: " + trivia);
    }
}
