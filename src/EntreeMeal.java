class EntreeMeal extends FoodItem {
    String preparationMethod;

    EntreeMeal(String name, String price, String calories, String nutrition, String healthBenefits,
               String trivia, String preparationMethod) {
        super(name, price, calories, nutrition, healthBenefits, trivia);
        this.preparationMethod = preparationMethod;
    }

    @Override
    void display() {
        printBaseDetails();
        System.out.println("Preparation: " + preparationMethod);
        System.out.println("Trivia: " + trivia);
    }
}
