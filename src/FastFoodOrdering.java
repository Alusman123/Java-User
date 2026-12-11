import java.util.Scanner;

public class FastFoodOrdering {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
// edit
        FoodItem[][] menus = {
            {
                new EntreeMeal(
                    "Chickenjoy (1 pc) with Rice",
                    "PHP 89.00",
                    "~590 kcal",
                    "25g Protein | 24g Fat | 68g Carbs",
                    "High in protein for muscle repair and paired with rice for sustained energy.",
                    "Marinated for hours and hand-breaded for crispy skin and juicy meat.",
                    "Deep-fried crispy chicken with steamed rice"
                ),
                new NoodleMeal(
                    "Jolly Spaghetti",
                    "PHP 67.00",
                    "~420 kcal",
                    "14g Protein | 12g Fat | 64g Carbs",
                    "Provides quick energy from carbohydrates plus tomato-based lycopene.",
                    "Features sweet-style sauce with sliced hotdogs, savory meat, and cheese.",
                    "Sweet-style meat sauce with hotdog slices and grated cheese"
                ),
                new EntreeMeal(
                    "Yumburger",
                    "PHP 45.00",
                    "~330 kcal",
                    "13g Protein | 15g Fat | 35g Carbs",
                    "Provides iron and B vitamins from beef in a lighter, moderate-calorie portion.",
                    "One of Jollibee's original flagship menu items since 1978.",
                    "Pan-seared beef patty on a toasted bun with signature dressing"
                ),
                new EntreeMeal(
                    "Burger Steak (1 pc) with Rice",
                    "PHP 69.00",
                    "~470 kcal",
                    "16g Protein | 18g Fat | 61g Carbs",
                    "Offers protein and dietary fiber from savory mushroom gravy and beef.",
                    "Topped with signature mushroom gravy and button mushroom slices.",
                    "Beef patty topped with mushroom gravy and served with rice"
                ),
                new NoodleMeal(
                    "Palabok Fiesta",
                    "PHP 125.00",
                    "~510 kcal",
                    "19g Protein | 17g Fat | 70g Carbs",
                    "Rich in protein from shrimp, egg, and pork toppings, plus energy-dense rice noodles.",
                    "Uses thin cornstarch noodles coated in rich shrimp-and-annatto sauce.",
                    "Annatto-shrimp sauce with egg, chicharon, and pork toppings"
                )
            },

            {
                new EntreeMeal(
                    "Big Mac",
                    "PHP 185.00",
                    "~550 kcal",
                    "25g Protein | 30g Fat | 45g Carbs",
                    "Rich in protein and iron from two beef patties to support energy and oxygen transport.",
                    "Introduced in 1967 with a three-part sesame seed bun including a middle 'club' layer.",
                    "Grilled beef patties with lettuce, cheese, pickles, onions, and special sauce"
                ),
                new EntreeMeal(
                    "1-pc Chicken McDo with Rice",
                    "PHP 92.00",
                    "~580 kcal",
                    "26g Protein | 23g Fat | 67g Carbs",
                    "Supplies complete protein for tissue recovery alongside energy-giving carbohydrates.",
                    "Seasoned with a mildly spiced crispy coating formulated for the Philippine market.",
                    "Crispy seasoned chicken paired with steamed rice"
                ),
                new NoodleMeal(
                    "McSpaghetti",
                    "PHP 69.00",
                    "~410 kcal",
                    "13g Protein | 11g Fat | 65g Carbs",
                    "Delivers fast-digesting carbohydrates for fuel and antioxidants from tomato sauce.",
                    "Created specifically for Filipino diners who prefer sweet-savory pasta.",
                    "Sweet-savory meaty tomato sauce with spaghetti noodles and cheese"
                ),
                new EntreeMeal(
                    "Quarter Pounder with Cheese",
                    "PHP 179.00",
                    "~520 kcal",
                    "30g Protein | 26g Fat | 42g Carbs",
                    "High protein and calcium content from beef and cheddar cheese support muscle and bone health.",
                    "Weighed at 4 ounces (a quarter pound) before cooking.",
                    "Quarter-pound seared beef patty with melted cheese, onions, and pickles"
                ),
                new EntreeMeal(
                    "Filet-O-Fish",
                    "PHP 145.00",
                    "~390 kcal",
                    "16g Protein | 19g Fat | 39g Carbs",
                    "Provides lean fish protein and omega-3 fatty acids that support heart and brain health.",
                    "Originally invented in 1962 in Cincinnati as a Friday meatless option.",
                    "Breaded white fish fillet with tartar sauce and cheese on a steamed bun"
                )
            },

            {
                new EntreeMeal(
                    "Chicken Inasal (Paa / Leg) with Rice",
                    "PHP 139.00",
                    "~640 kcal",
                    "32g Protein | 23g Fat | 76g Carbs",
                    "Grilled instead of deep-fried, offering lean protein and antioxidants from lemongrass and calamansi.",
                    "Originated in Bacolod, flavored with annatto oil, calamansi, and lemongrass.",
                    "Charcoal-grilled chicken leg quarter brushed with annatto oil"
                ),
                new EntreeMeal(
                    "Pork Sisig with Rice",
                    "PHP 149.00",
                    "~710 kcal",
                    "28g Protein | 39g Fat | 62g Carbs",
                    "Supplies protein, B vitamins, and zinc from pork along with vitamin C from calamansi.",
                    "Traditional sisig hails from Pampanga and is served on a sizzling plate.",
                    "Sizzling chopped pork seasoned with calamansi, chili, and aromatics"
                ),
                new EntreeMeal(
                    "Pork BBQ (2 Sticks) with Rice",
                    "PHP 129.00",
                    "~620 kcal",
                    "27g Protein | 22g Fat | 78g Carbs",
                    "Char-grilled preparation reduces excess cooking oil while delivering protein and potassium.",
                    "Marinated in a sweet-savory soy-calamansi glaze before open-flame grilling.",
                    "Skewered pork glazed and grilled over charcoal with rice"
                ),
                new EntreeMeal(
                    "Bangus Sisig with Rice",
                    "PHP 155.00",
                    "~590 kcal",
                    "29g Protein | 24g Fat | 64g Carbs",
                    "Rich in heart-healthy omega-3 fatty acids, vitamin D, and lean milkfish protein.",
                    "A lighter seafood twist on traditional pork sisig using flaked boneless milkfish.",
                    "Sizzling flaked boneless milkfish with calamansi and savory seasoning"
                ),
                new NoodleMeal(
                    "Palabok with 1-pc Chicken Inasal",
                    "PHP 189.00",
                    "~780 kcal",
                    "38g Protein | 27g Fat | 94g Carbs",
                    "Combines grilled lean poultry with protein-rich egg and shrimp toppings for high satiety.",
                    "Pairs Mang Inasal's charcoal-grilled chicken with classic Filipino fiesta noodles.",
                    "Savory palabok noodles topped and served alongside grilled Chicken Inasal"
                )
            }
        };

        String[] fastfoods = {"Jollibee", "McDonald's", "Mang Inasal"};

        System.out.println("========Choose Fastfood========");
        for (int i = 0; i < fastfoods.length; i++) {
            System.out.println("        " + (i + 1) + " - " + fastfoods[i]);
        }
        System.out.println("===============================");
        System.out.print("Enter choice: ");

        if (!input.hasNextInt()) {
            System.out.println("Invalid input.");
            input.close();
            return;
        }

        int fastfoodChoice = input.nextInt();
        if (fastfoodChoice < 1 || fastfoodChoice > menus.length) {
            System.out.println("Invalid Choice");
            input.close();
            return;
        }

        FoodItem[] selectedMenu = menus[fastfoodChoice - 1];
        System.out.println("\n--- " + fastfoods[fastfoodChoice - 1] + " Menu ---");
        for (int i = 0; i < selectedMenu.length; i++) {
            System.out.println((i + 1) + " - " + selectedMenu[i].name);
        }
        System.out.print("Choose food: ");

        if (!input.hasNextInt()) {
            System.out.println("Invalid food selection.");
            input.close();
            return;
        }

        int foodChoice = input.nextInt();
        if (foodChoice < 1 || foodChoice > selectedMenu.length) {
            System.out.println("Invalid food choice.");
        } else {
            selectedMenu[foodChoice - 1].display();
        }

        input.close();
    }
}

