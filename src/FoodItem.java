abstract class FoodItem {
    String name;
    String price;
    String calories;
    String nutrition;
    String healthBenefits;
    String trivia;

    FoodItem(String name, String price, String calories, String nutrition, String healthBenefits, String trivia) {
        this.name = name;
        this.price = price;
        this.calories = calories;
        this.nutrition = nutrition;
        this.healthBenefits = healthBenefits;
        this.trivia = trivia;
    }

    protected void printBaseDetails() {
        System.out.println("\n=== " + name + " ===");
        System.out.println("Price: " + price);
        System.out.println("Calories: " + calories);
        System.out.println("Nutritional Value: " + nutrition);
        System.out.println("Health Benefits: " + healthBenefits);
    }

    abstract void display();
}
