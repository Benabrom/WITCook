import java.util.HashMap;
import java.util.List;

public class FinalRecipe {
    private HashMap<String, RecipeData> recipes = new HashMap<>();
    
    // RecipeData class to store instructions, ingredients, oven preheat temp, cook time, cost, and allergy alerts
    public class RecipeData {
        String instructions;
        List<String> ingredients;
        int ovenPreheatTemp;  // Oven preheat temperature
        int ovenCookTime;     // Oven cooking time (in minutes)
        double cost;          // Cost of making the recipe (in dollars)
        String allergyAlerts; // Possible allergy alerts (e.g., "Gluten, Dairy")

        // Constructor for RecipeData class
        RecipeData(String instructions, List<String> ingredients, int ovenPreheatTemp, int ovenCookTime, double cost, String allergyAlerts) {
            this.instructions = instructions + "\n\n" +
                                
                                (allergyAlerts.isEmpty() ? "" : "⚠️ Allergy Alert: " + allergyAlerts + " ⚠️");
            this.ingredients = ingredients;
            this.ovenPreheatTemp = ovenPreheatTemp;
            this.ovenCookTime = ovenCookTime;
            this.cost = cost;
            this.allergyAlerts = allergyAlerts;
        }
    }

    // Populate recipes with their instructions, ingredients, oven preheat temp, cooking time, cost, and allergy alerts
    public FinalRecipe() {
        addRecipes();
    }

    // Adds recipes to the map
    private void addRecipes() {
    	// 1. Easy Ramen Upgrade
    	recipes.put("Easy Ramen Upgrade", new RecipeData(
    	    "1. Cook 1 package instant ramen (discard seasoning packet). Drain.\n" +
    	    "2. In same pot, heat 1 tbsp oil. Sauté 1 minced garlic clove and 1/2 cup frozen veggies 2 mins.\n" +
    	    "3. Add cooked noodles, 1 cup water, 1 tbsp soy sauce, 1 tsp sesame oil, and 1/2 tsp chili flakes.\n" +
    	    "4. Simmer 2 mins. Top with soft-boiled egg (optional) and green onions.",
    	    List.of("instant ramen", "oil", "garlic", "frozen vegetables", "soy sauce", "sesame oil", "chili flakes", "egg", "green onions"),
    	    0, 0, 3.50, "None"));

    	// 2. Microwave Quesadilla
    	recipes.put("Microwave Quesadilla", new RecipeData(
    	    "1. Place 1 flour tortilla on microwave-safe plate.\n" +
    	    "2. Sprinkle with 1/2 cup shredded cheese and any fillings.\n" +
    	    "3. Top with second tortilla. Microwave 1 minute until cheese melts.\n" +
    	    "4. Let stand 30 seconds before cutting. Serve with salsa.",
    	    List.of("flour tortillas", "shredded cheese", "salsa"),
    	    0, 0, 2.75, "Dairy, Wheat"));

    	// 3. 3-Ingredient Pancakes
    	recipes.put("3-Ingredient Pancakes", new RecipeData(
    	    "1. Mash 1 ripe banana in bowl. Mix in 2 eggs and 1/4 cup flour.\n" +
    	    "2. Heat butter in pan over medium. Pour 1/4 cup batter per pancake.\n" +
    	    "3. Cook 2 mins per side until golden. Serve with syrup.",
    	    List.of("banana", "eggs", "flour", "butter", "syrup"),
    	    0, 0, 2.25, "Eggs, Wheat"));

    	// 4. Tuna Pasta Salad
    	recipes.put("Tuna Pasta Salad", new RecipeData(
    	    "1. Cook 2 cups pasta shapes. Drain and rinse with cold water.\n" +
    	    "2. Mix pasta with 1 can drained tuna, 1/2 cup mayo, 1/4 diced onion.\n" +
    	    "3. Add salt, pepper, and any extras. Chill 1 hour before serving.",
    	    List.of("pasta", "canned tuna", "mayonnaise", "onion", "salt", "pepper"),
    	    0, 0, 5.00, "Eggs"));

    	// 5. Microwave Mug Cake
    	recipes.put("Microwave Mug Cake", new RecipeData(
    	    "1. In large mug, whisk 4 tbsp flour, 3 tbsp sugar, 2 tbsp cocoa powder, 1/4 tsp baking powder.\n" +
    	    "2. Mix in 3 tbsp milk, 2 tbsp oil, and 1/4 tsp vanilla until smooth.\n" +
    	    "3. Microwave 1 minute 30 seconds. Let cool 1 min before eating.",
    	    List.of("flour", "sugar", "cocoa powder", "baking powder", "milk", "oil", "vanilla"),
    	    0, 0, 1.50, "Dairy"));

    	// 6. Vegan Bean Burritos
    	recipes.put("Vegan Bean Burritos", new RecipeData(
    	    "1. Heat 1 can refried beans in pan with 1 tsp cumin and 1/2 tsp garlic powder.\n" +
    	    "2. Warm tortillas. Spread beans, then add rice, salsa, and avocado if available.\n" +
    	    "3. Roll up tightly. Optional: Toast in dry pan 1 min per side.",
    	    List.of("tortillas", "refried beans", "cumin", "garlic powder", "salsa", "vegan"),
    	    0, 0, 4.25, "Wheat"));

    	// 7. Egg Fried Rice
    	recipes.put("Egg Fried Rice", new RecipeData(
    	    "1. Heat 1 tbsp oil in pan. Scramble 2 eggs, then remove from pan.\n" +
    	    "2. In same pan, sauté 1/2 cup frozen mixed veggies until thawed.\n" +
    	    "3. Add 2 cups cooked rice, 1 tbsp soy sauce, and eggs. Stir-fry 3 mins until hot.",
    	    List.of("rice", "eggs", "oil", "frozen vegetables", "soy sauce"),
    	    0, 0, 3.00, "Eggs"));

    	// 8. Grilled Cheese
    	recipes.put("Grilled Cheese", new RecipeData(
    	    "1. Butter one side of 2 bread slices.\n" +
    	    "2. Place 1-2 cheese slices between unbuttered sides.\n" +
    	    "3. Cook in pan over medium heat 3 mins per side until golden.",
    	    List.of("bread", "cheese", "butter"),
    	    0, 0, 2.00, "Dairy, Wheat"));

    	// 9. Peanut Butter Banana Sandwich
    	recipes.put("Peanut Butter Banana Sandwich", new RecipeData(
    	    "1. Spread 2 tbsp peanut butter on bread.\n" +
    	    "2. Top with banana slices and drizzle with honey if desired.",
    	    List.of("bread", "peanut butter", "banana", "honey"),
    	    0, 0, 1.75, "Peanuts, Wheat"));

    	// 10. Garlic Butter Pasta
    	recipes.put("Garlic Butter Pasta", new RecipeData(
    	    "1. Cook 8 oz pasta. Reserve 1/2 cup pasta water, then drain.\n" +
    	    "2. Melt 3 tbsp butter in pan. Cook 2 minced garlic cloves 1 min.\n" +
    	    "3. Toss pasta with butter, pasta water, and parmesan if available.",
    	    List.of("pasta", "butter", "garlic", "parmesan"),
    	    0, 0, 3.25, "Dairy, Wheat"));

    	// 11. Microwave Baked Potato
    	recipes.put("Microwave Baked Potato", new RecipeData(
    	    "1. Pierce potato all over with fork. Microwave 5 mins, flip, microwave 5 more mins.\n" +
    	    "2. Let stand 2 mins. Top with butter, cheese, or canned chili.",
    	    List.of("potato", "butter"),
    	    0, 0, 1.00, "Dairy"));

    	// 12. Oatmeal
    	recipes.put("Oatmeal", new RecipeData(
    	    "1. Mix 1/2 cup oats, 1 cup water/milk, pinch salt in bowl.\n" +
    	    "2. Microwave 2 mins, stir, then microwave 1 more min.\n" +
    	    "3. Stir in sweetener and toppings.",
    	    List.of("oats", "water", "salt", "vegan"),
    	    0, 0, 0.75, "Wheat"));

    	// 13. Scrambled Eggs with Toast
    	recipes.put("Scrambled Eggs with Toast", new RecipeData(
    	    "1. Whisk 2 eggs with 1 tbsp milk, salt and pepper.\n" +
    	    "2. Melt butter in pan over low heat. Add eggs and stir gently until set.\n" +
    	    "3. Serve with toasted bread.",
    	    List.of("eggs", "milk", "butter", "bread", "salt", "pepper"),
    	    0, 0, 2.50, "Dairy, Eggs, Wheat"));

    	// 14. Tuna Melt
    	recipes.put("Tuna Melt", new RecipeData(
    	    "1. Mix 1 can tuna with 2 tbsp mayo and 1 tbsp relish.\n" +
    	    "2. Spread on bread, top with cheese slice.\n" +
    	    "3. Broil 2-3 mins until cheese melts.",
    	    List.of("bread", "canned tuna", "mayonnaise", "relish", "cheese"),
    	    0, 0, 4.00, "Wheat"));

    	// 15. Veggie Stir Fry
    	recipes.put("Veggie Stir Fry", new RecipeData(
    	    "1. Heat oil in pan. Add frozen stir-fry veggies and cook 5 mins.\n" +
    	    "2. Add 2 tbsp soy sauce and 1 tsp sugar. Cook 2 more mins.\n" +
    	    "3. Serve over instant rice.",
    	    List.of("frozen vegetables", "oil", "soy sauce", "sugar", "Vegan"),
    	    0, 0, 3.50, "Soy"));

    	// 16. PB&J Sandwich
    	recipes.put("PB&J Sandwich", new RecipeData(
    	    "1. Spread 2 tbsp peanut butter on one bread slice.\n" +
    	    "2. Spread 1 tbsp jelly on other slice.\n" +
    	    "3. Press together and cut in half.",
    	    List.of("bread", "peanut butter", "jelly"),
    	    0, 0, 1.25, "Peanuts, Wheat"));

    	// 17. Microwave Scrambled Eggs
    	recipes.put("Microwave Scrambled Eggs", new RecipeData(
    	    "1. Whisk 2 eggs with 1 tbsp milk in microwave-safe bowl.\n" +
    	    "2. Microwave 45 seconds, stir, then microwave 30 more seconds.\n" +
    	    "3. Season with salt and pepper.",
    	    List.of("eggs", "milk", "salt", "pepper"),
    	    0, 0, 1.00, "Dairy"));

    	// 18. Spaghetti with Marinara
    	recipes.put("Spaghetti with Marinara", new RecipeData(
    	    "1. Cook spaghetti according to package directions.\n" +
    	    "2. Heat 1 cup marinara sauce in separate pan.\n" +
    	    "3. Drain pasta and toss with sauce. Top with parmesan if desired.",
    	    List.of("spaghetti", "marinara sauce", "parmesan", "vegan"),
    	    0, 0, 3.00, "Dairy, Wheat"));

    	// 19. Cheese Omelet
    	recipes.put("Cheese Omelet", new RecipeData(
    	    "1. Beat 2 eggs with 1 tbsp milk, salt and pepper.\n" +
    	    "2. Melt butter in pan over medium heat. Pour in eggs.\n" +
    	    "3. When edges set, add 1/4 cup shredded cheese. Fold and cook 1 more minute.",
    	    List.of("eggs", "milk", "butter", "cheese", "salt", "pepper"),
    	    0, 0, 2.75, "Dairy"));

    	// 20. Avocado Toast
    	recipes.put("Avocado Toast", new RecipeData(
    	    "1. Toast 1 slice bread.\n" +
    	    "2. Mash 1/2 avocado with salt, pepper, and lime juice if available.\n" +
    	    "3. Spread on toast. Top with red pepper flakes or everything seasoning.",
    	    List.of("bread", "avocado", "salt", "pepper", "Vegan"),
    	    0, 0, 2.00, "Wheat"));

    	// 21. Microwave Mac and Cheese
    	recipes.put("Microwave Mac and Cheese", new RecipeData(
    	    "1. In large microwave-safe bowl, combine 1/2 cup pasta and 1 cup water.\n" +
    	    "2. Microwave 5 mins, stirring halfway. Drain if needed.\n" +
    	    "3. Stir in 1/4 cup milk and 1/2 cup shredded cheese. Microwave 1 more minute.",
    	    List.of("pasta", "water", "milk", "cheese"),
    	    0, 0, 2.50, "Dairy, Wheat"));

    	// 22. Banana Smoothie
    	recipes.put("Banana Smoothie", new RecipeData(
    	    "1. In blender, combine 1 banana, 1 cup milk, and 1/2 cup yogurt.\n" +
    	    "2. Blend until smooth. Add honey or peanut butter if desired.",
    	    List.of("banana", "milk", "yogurt"),
    	    0, 0, 2.00, "Dairy"));

    	// 23. Hummus Wrap
    	recipes.put("Hummus Wrap", new RecipeData(
    	    "1. Spread 2 tbsp hummus on tortilla.\n" +
    	    "2. Add sliced veggies (cucumber, bell pepper, spinach).\n" +
    	    "3. Roll up tightly and cut in half.",
    	    List.of("tortilla", "hummus", "vegetables", "Vegan"),
    	    0, 0, 3.00, "Wheat"));

    	// 24. Fried Egg Sandwich
    	recipes.put("Fried Egg Sandwich", new RecipeData(
    	    "1. Fry 1 egg in butter until yolk is desired doneness.\n" +
    	    "2. Place on toasted bread with cheese slice if desired.\n" +
    	    "3. Add salt, pepper, and hot sauce to taste.",
    	    List.of("bread", "egg", "butter", "cheese", "salt", "pepper"),
    	    0, 0, 2.00, "Eggs, Dairy, Wheat"));

    	// 25. Cinnamon Sugar Toast
    	recipes.put("Cinnamon Sugar Toast", new RecipeData(
    	    "1. Toast bread slice.\n" +
    	    "2. Spread with butter, then sprinkle with mix of 1 tsp sugar and 1/4 tsp cinnamon.",
    	    List.of("bread", "butter", "sugar", "cinnamon"),
    	    0, 0, 0.75, "Dairy, Wheat"));

    	// 26. Microwave Potato Chips
    	recipes.put("Microwave Potato Chips", new RecipeData(
    	    "1. Thinly slice 1 potato. Pat dry with paper towels.\n" +
    	    "2. Arrange in single layer on microwave-safe plate. Spray with cooking oil.\n" +
    	    "3. Microwave 3-5 mins until crisp. Season with salt.",
    	    List.of("potato", "oil", "salt","Vegan"),
    	    0, 0, 1.00, "None"));

    	// 27. Egg Salad Sandwich
    	recipes.put("Egg Salad Sandwich", new RecipeData(
    	    "1. Hard boil 2 eggs (10 mins in boiling water), then chop.\n" +
    	    "2. Mix with 2 tbsp mayo, 1 tsp mustard, salt and pepper.\n" +
    	    "3. Spread on bread with lettuce if available.",
    	    List.of("eggs", "mayonnaise", "mustard", "bread", "salt", "pepper"),
    	    0, 0, 3.00, "Eggs, Dairy, Wheat"));

    	// 28. Microwave Steamed Vegetables
    	recipes.put("Microwave Steamed Vegetables", new RecipeData(
    	    "1. Place 1 cup frozen veggies in microwave-safe bowl.\n" +
    	    "2. Add 1 tbsp water. Cover with plate.\n" +
    	    "3. Microwave 3 mins. Drain and season with butter or salt.",
    	    List.of("frozen vegetables", "water", "butter"),
    	    0, 0, 1.50, "Dairy"));

    	// 29. Chocolate Banana Smoothie
    	recipes.put("Chocolate Banana Smoothie", new RecipeData(
    	    "1. Blend 1 banana, 1 cup milk, 1 tbsp cocoa powder, and 1 tsp honey.\n" +
    	    "2. Add ice cubes if desired and blend until smooth.",
    	    List.of("banana", "milk", "cocoa powder", "honey"),
    	    0, 0, 2.25, "Dairy"));

    	// 30. Tomato Soup with Grilled Cheese
    	recipes.put("Tomato Soup with Grilled Cheese", new RecipeData(
    	    "1. Heat 1 can tomato soup with 1 can milk or water.\n" +
    	    "2. Make grilled cheese sandwich to serve alongside.",
    	    List.of("tomato soup", "milk", "bread", "cheese", "butter"),
    	    0, 0, 4.00, "Dairy, Wheat"));

    	// 31. Microwave Rice Bowl
    	recipes.put("Microwave Rice Bowl", new RecipeData(
    	    "1. Microwave 1 cup instant rice according to package.\n" +
    	    "2. Top with canned beans, frozen veggies, and sauce of choice.",
    	    List.of("instant rice", "canned beans", "frozen vegetables", "sauce","none"),
    	    0, 0, 3.00, "None"));

    	// 32. French Toast
    	recipes.put("French Toast", new RecipeData(
    	    "1. Whisk 1 egg, 1/4 cup milk, 1/2 tsp cinnamon, and 1 tsp sugar.\n" +
    	    "2. Dip bread slices in mixture, coating both sides.\n" +
    	    "3. Cook in buttered pan 2-3 mins per side until golden.",
    	    List.of("bread", "egg", "milk", "cinnamon", "sugar", "butter"),
    	    0, 0, 2.50, "Dairy, Wheat"));

    	// 33. Microwave Nachos
    	recipes.put("Microwave Nachos", new RecipeData(
    	    "1. Arrange tortilla chips on microwave-safe plate.\n" +
    	    "2. Sprinkle with shredded cheese and canned beans if desired.\n" +
    	    "3. Microwave 1 minute until cheese melts. Top with salsa.",
    	    List.of("tortilla chips", "cheese", "salsa"),
    	    0, 0, 3.50, "Dairy"));

    	// 34. Yogurt Parfait
    	recipes.put("Yogurt Parfait", new RecipeData(
    	    "1. Layer 1 cup yogurt with 1/2 cup granola and fresh/frozen fruit.\n" +
    	    "2. Drizzle with honey if desired.",
    	    List.of("yogurt", "granola", "fruit", "honey"),
    	    0, 0, 3.00, "Dairy"));

    	// 35. Microwave Pizza
    	recipes.put("Microwave Pizza", new RecipeData(
    	    "1. Spread 2 tbsp tomato sauce on English muffin half.\n" +
    	    "2. Top with shredded cheese and toppings if desired.\n" +
    	    "3. Microwave 1 minute until cheese melts.",
    	    List.of("english muffin", "tomato sauce", "cheese"),
    	    0, 0, 2.00, "Dairy, Wheat"));

    	// 36. Hard Boiled Eggs
    	recipes.put("Simple Hard Boiled Eggs", new RecipeData(
    	    "1. Place eggs in pot and cover with cold water by 1 inch.\n" +
    	    "2. Bring to boil, then cover and remove from heat.\n" +
    	    "3. Let sit 10-12 mins. Cool in ice water before peeling.",
    	    List.of("eggs", "water","Simple"),
    	    0, 0, 1.00, "Eggs"));

    	// 37. Microwave Popcorn
    	recipes.put("Microwave Popcorn", new RecipeData(
    	    "1. Place 1/4 cup popcorn kernels in paper lunch bag.\n" +
    	    "2. Fold top over twice. Microwave 2-3 mins until popping slows.\n" +
    	    "3. Season with salt or melted butter.",
    	    List.of("popcorn kernels", "salt","vegan"),
    	    0, 0, 0.50, "None"));

    	// 38. Tuna Salad
    	recipes.put("Tuna Salad", new RecipeData(
    	    "1. Drain 1 can tuna and mix with 2 tbsp mayo.\n" +
    	    "2. Add 1/4 cup diced celery and onion if available.\n" +
    	    "3. Season with salt, pepper, and lemon juice.",
    	    List.of("canned tuna", "mayonnaise", "celery", "onion", "lemon"),
    	    0, 0, 3.50, "None"));

    	// 39. Microwave Baked Apple
    	recipes.put("Microwave Baked Apple", new RecipeData(
    	    "1. Core apple and place in microwave-safe dish.\n" +
    	    "2. Fill center with 1 tsp brown sugar and 1/4 tsp cinnamon.\n" +
    	    "3. Microwave 2 mins until tender.",
    	    List.of("apple", "brown sugar", "cinnamon", "vegan"),
    	    0, 0, 1.00, "None"));

    	// 40. Cheese and Crackers
    	recipes.put("Cheese and Crackers", new RecipeData(
    	    "1. Arrange crackers on plate with cheese slices.\n" +
    	    "2. Add grapes or apple slices if available.",
    	    List.of("crackers", "cheese"),
    	    0, 0, 3.00, "Dairy"));

    	// 41. Microwave Scrambled Tofu (Vegan)
    	recipes.put("Microwave Scrambled Tofu", new RecipeData(
    	    "1. Crumble 1/2 block firm tofu into microwave-safe bowl.\n" +
    	    "2. Mix with 1/4 tsp turmeric, 1/4 tsp garlic powder, and salt.\n" +
    	    "3. Microwave 2 mins, stir, then microwave 1 more minute.",
    	    List.of("tofu", "turmeric", "garlic powder", "salt", "vegan"),
    	    0, 0, 2.50, "None"));

    	// 42. PB Banana Oatmeal
    	recipes.put("PB Banana Oatmeal", new RecipeData(
    	    "1. Cook 1/2 cup oats with 1 cup water/milk.\n" +
    	    "2. Stir in 1 tbsp peanut butter and 1/2 sliced banana.\n" +
    	    "3. Top with drizzle of honey if desired.",
    	    List.of("oats", "water", "peanut butter", "banana", "honey"),
    	    0, 0, 2.00, "Peanuts, Wheat"));

    	// 43. Microwave Frittata
    	recipes.put("Microwave Frittata", new RecipeData(
    	    "1. Whisk 2 eggs with 1 tbsp milk and chopped veggies if desired.\n" +
    	    "2. Pour into greased microwave-safe mug.\n" +
    	    "3. Microwave 1 min, stir, then microwave 30-60 more seconds until set.",
    	    List.of("eggs", "milk", "vegetables"),
    	    0, 0, 2.00, "Eggs, Dairy"));

    	// 44. Canned Soup Upgrade
    	recipes.put("Canned Soup Upgrade", new RecipeData(
    	    "1. Heat canned soup according to package.\n" +
    	    "2. Add frozen veggies, cooked rice/pasta, or spices to enhance.",
    	    List.of("canned soup", "frozen vegetables"),
    	    0, 0, 2.50, "None"));

    	// 45. Microwave Sweet Potato
    	recipes.put("Microwave Sweet Potato", new RecipeData(
    	    "1. Pierce sweet potato all over with fork.\n" +
    	    "2. Microwave 5 mins, flip, microwave 3-5 more mins until tender.\n" +
    	    "3. Top with butter, cinnamon, or brown sugar.",
    	    List.of("sweet potato", "butter", "cinnamon", "vegan"),
    	    0, 0, 1.50, "Dairy"));

    	// 46. Cottage Cheese Bowl
    	recipes.put("Cottage Cheese Bowl", new RecipeData(
    	    "1. Scoop 1/2 cup cottage cheese into bowl.\n" +
    	    "2. Top with fruit, nuts, or everything bagel seasoning.",
    	    List.of("cottage cheese", "fruit"),
    	    0, 0, 2.00, "Dairy"));

    	// 47. Microwave Corn on the Cob
    	recipes.put("Microwave Corn on the Cob", new RecipeData(
    	    "1. Leave corn in husk. Microwave 3-4 mins.\n" +
    	    "2. Let cool 1 min before removing husk and silk.\n" +
    	    "3. Serve with butter and salt.",
    	    List.of("corn", "butter", "salt"),
    	    0, 0, 1.50, "Dairy"));

    	// 48. Nut-Free Trail Mix
    	recipes.put("Nut-Free Trail Mix", new RecipeData(
    	    "1. Mix 1 cup cheerios, 1/2 cup sunflower seeds, 1/2 cup raisins.\n" +
    	    "2. Add chocolate chips if desired.",
    	    List.of("cheerios", "sunflower seeds", "raisins", "chocolate chips"),
    	    0, 0, 4.00, "None"));

    	// 49. Microwave Poached Egg
    	recipes.put("Microwave Poached Egg", new RecipeData(
    	    "1. Fill mug with 1/2 cup water. Crack in egg (don't stir).\n" +
    	    "2. Microwave 45 seconds. Let stand 1 min before removing.",
    	    List.of("egg", "water"),
    	    0, 0, 0.50, "Eggs"));

    	// 50. Spaghetti with Olive Oil
    	recipes.put("Spaghetti with Olive Oil", new RecipeData(
    	    "1. Cook pasta. Drain, reserving 1/4 cup water.\n" +
    	    "2. Toss with 2 tbsp olive oil, garlic powder, red pepper flakes.\n" +
    	    "3. Top with parmesan if available.",
    	    List.of("spaghetti", "olive oil", "garlic powder", "red pepper flakes", "vegan"),
    	    0, 0, 2.25, "Wheat"));

    	// 51. Chicken Alfredo Pasta
    	recipes.put("Chicken Alfredo Pasta", new RecipeData(
    	    "1. Cook 8 oz fettuccine according to package. Drain, reserving 1/2 cup pasta water.\n" +
    	    "2. Season 1 chicken breast with salt/pepper. Cook in skillet 6-7 mins per side. Slice.\n" +
    	    "3. In same skillet, melt 2 tbsp butter. Add 1 minced garlic clove, cook 30 secs.\n" +
    	    "4. Stir in 1 cup heavy cream and 1/2 cup grated parmesan until thickened.\n" +
    	    "5. Toss pasta with sauce, adding pasta water as needed. Top with chicken.",
    	    List.of("fettuccine", "chicken breast", "butter", "garlic", "heavy cream", "parmesan", "salt", "pepper"),
    	    0, 0, 12.50, "Dairy, Wheat"));

    	// 52. Beef Tacos
    	recipes.put("Beef Tacos", new RecipeData(
    	    "1. Brown 1 lb ground beef in skillet over medium heat. Drain fat.\n" +
    	    "2. Add 1 packet taco seasoning + 2/3 cup water. Simmer 5 mins.\n" +
    	    "3. Warm 8 taco shells according to package.\n" +
    	    "4. Assemble with beef, shredded lettuce, diced tomatoes, and shredded cheese.",
    	    List.of("ground beef", "taco seasoning", "taco shells", "lettuce", "tomato", "cheese"),
    	    0, 0, 14.00, "Dairy"));

    	// 53. Baked Ziti
    	recipes.put("Baked Ziti", new RecipeData(
    	    "1. Cook 12 oz ziti pasta until al dente. Drain.\n" +
    	    "2. Mix pasta with 2 cups marinara sauce and 1 cup ricotta cheese.\n" +
    	    "3. Layer half in baking dish, top with 1 cup shredded mozzarella.\n" +
    	    "4. Add remaining pasta, then 1 more cup mozzarella.\n" +
    	    "5. Bake at 375°F for 20 mins until bubbly and golden.",
    	    List.of("ziti", "marinara sauce", "ricotta", "mozzarella"),
    	    375, 20, 11.75, "Dairy"));

    	// 54. Pork Chops with Apples
    	recipes.put("Pork Chops with Apples", new RecipeData(
    	    "1. Season 4 pork chops with salt/pepper. Brown in skillet 3 mins per side. Remove.\n" +
    	    "2. In same skillet, melt 2 tbsp butter. Add 2 sliced apples and 1 sliced onion.\n" +
    	    "3. Cook 5 mins until softened. Stir in 1 tbsp brown sugar and 1/2 tsp cinnamon.\n" +
    	    "4. Return chops to skillet. Cover and simmer 10 mins until pork reaches 145°F.",
    	    List.of("pork chops", "butter", "apples", "onion", "brown sugar", "cinnamon", "salt", "pepper"),
    	    0, 0, 15.25, "Dairy"));

    	// 55. Shrimp Scampi
    	recipes.put("Shrimp Scampi", new RecipeData(
    	    "1. Cook 8 oz linguine according to package. Drain.\n" +
    	    "2. In large skillet, melt 3 tbsp butter with 2 tbsp olive oil over medium heat.\n" +
    	    "3. Add 3 minced garlic cloves and 1 lb peeled shrimp. Cook 2 mins per side.\n" +
    	    "4. Stir in 1/4 cup lemon juice, 1/4 cup parsley, and red pepper flakes to taste.\n" +
    	    "5. Toss with pasta and serve immediately.",
    	    List.of("linguine", "butter", "olive oil", "garlic", "shrimp", "lemon", "parsley", "red pepper flakes"),
    	    0, 0, 18.50, "Wheat, Dairy"));

    	// 56. Meatloaf
    	recipes.put("Meatloaf", new RecipeData(
    	    "1. Mix 1 lb ground beef, 1/2 cup breadcrumbs, 1/4 cup ketchup, 1 egg, 1 tbsp Worcestershire.\n" +
    	    "2. Add 1/4 cup minced onion, 1 tsp garlic powder, 1/2 tsp each salt & pepper.\n" +
    	    "3. Shape into loaf in baking dish. Top with 1/4 cup more ketchup.\n" +
    	    "4. Bake at 350°F for 1 hour. Let rest 10 mins before slicing.",
    	    List.of("ground beef", "breadcrumbs", "ketchup", "egg", "Worcestershire", "onion", "garlic powder", "salt", "pepper"),
    	    350, 60, 9.75, "Wheat, Dairy, Eggs"));

    	// 57. Chicken Noodle Soup
    	recipes.put("Chicken Noodle Soup", new RecipeData(
    	    "1. In large pot, sauté 1 diced onion, 2 diced carrots, 2 diced celery stalks in 2 tbsp oil.\n" +
    	    "2. Add 8 cups chicken broth and bring to boil.\n" +
    	    "3. Add 2 cups shredded cooked chicken and 2 cups egg noodles.\n" +
    	    "4. Simmer 10 mins until noodles are tender. Season with salt/pepper.",
    	    List.of("onion", "carrots", "celery", "oil", "chicken broth", "chicken", "egg noodles", "salt", "pepper"),
    	    0, 0, 12.00, "Eggs, Wheat"));

    	// 58. Shepherd's Pie
    	recipes.put("Shepherd's Pie", new RecipeData(
    	    "1. Boil 2 lbs potatoes until tender. Mash with 1/4 cup milk and 2 tbsp butter.\n" +
    	    "2. Brown 1 lb ground beef with 1 diced onion. Drain fat.\n" +
    	    "3. Stir in 1 cup frozen mixed veggies and 1 cup beef gravy.\n" +
    	    "4. Spread in baking dish, top with mashed potatoes.\n" +
    	    "5. Bake at 400°F for 20 mins until bubbling.",
    	    List.of("potatoes", "milk", "butter", "ground beef", "onion", "frozen vegetables", "beef gravy"),
    	    400, 20, 14.50, "Dairy"));

    	// 59. Baked Salmon
    	recipes.put("Baked Salmon", new RecipeData(
    	    "1. Place 4 salmon fillets on baking sheet. Drizzle with 1 tbsp olive oil.\n" +
    	    "2. Season with salt, pepper, and 1 tsp lemon pepper seasoning.\n" +
    	    "3. Bake at 375°F for 12-15 mins until flakes easily.\n" +
    	    "4. Squeeze fresh lemon over before serving.",
    	    List.of("salmon fillets", "olive oil", "lemon pepper", "lemon", "salt", "pepper"),
    	    375, 15, 16.75, "None"));

    	// 60. Chicken Parmesan
    	recipes.put("Chicken Parmesan", new RecipeData(
    	    "1. Dip 4 chicken breasts in beaten egg, then in mix of 1 cup breadcrumbs + 1/4 cup parmesan.\n" +
    	    "2. Brown in oil 3-4 mins per side. Transfer to baking dish.\n" +
    	    "3. Top each with 1/4 cup marinara and 1/4 cup shredded mozzarella.\n" +
    	    "4. Bake at 375°F for 15 mins until cheese melts. Serve over pasta.",
    	    List.of("chicken breasts", "egg", "breadcrumbs", "parmesan", "oil", "marinara", "mozzarella"),
    	    375, 15, 17.25, "Eggs, Dairy, Wheat"));

    	// 61. Beef and Broccoli Stir Fry
    	recipes.put("Beef and Broccoli Stir Fry", new RecipeData(
    	    "1. Slice 1 lb flank steak against grain. Marinate in 1/4 cup soy sauce + 1 tbsp cornstarch.\n" +
    	    "2. Stir-fry 4 cups broccoli florets in 1 tbsp oil 3 mins. Remove.\n" +
    	    "3. Stir-fry beef 2 mins per side. Add 2 minced garlic cloves and 1 tsp ginger.\n" +
    	    "4. Return broccoli. Add 1/4 cup beef broth and 1 tbsp brown sugar. Cook 2 mins more.",
    	    List.of("flank steak", "soy sauce", "cornstarch", "broccoli", "oil", "garlic", "ginger", "beef broth", "brown sugar"),
    	    0, 0, 15.50, "Soy"));

    	// 62. Chicken Fajitas
    	recipes.put("Chicken Fajitas", new RecipeData(
    	    "1. Slice 2 chicken breasts and marinate in 2 tbsp lime juice + 1 tbsp fajita seasoning.\n" +
    	    "2. Sauté 1 sliced onion and 2 sliced bell peppers in oil 5 mins. Remove.\n" +
    	    "3. Cook chicken in same pan 5-6 mins until done. Return veggies.\n" +
    	    "4. Serve with warm tortillas, sour cream, and guacamole.",
    	    List.of("chicken breasts", "lime", "fajita seasoning", "onion", "bell peppers", "tortillas", "sour cream", "guacamole"),
    	    0, 0, 14.75, "Wheat, Dairy"));

    	// 63. Pot Roast
    	recipes.put("Pot Roast", new RecipeData(
    	    "1. Season 3 lb chuck roast with salt/pepper. Brown in oil in Dutch oven. Remove.\n" +
    	    "2. Sauté 1 chopped onion, 3 minced garlic cloves, and 2 sliced carrots.\n" +
    	    "3. Return roast. Add 2 cups beef broth and 1 tbsp Worcestershire.\n" +
    	    "4. Cover and simmer 3 hours until tender. Add potatoes last hour if desired.",
    	    List.of("chuck roast", "oil", "onion", "garlic", "carrots", "beef broth", "Worcestershire", "potatoes"),
    	    0, 0, 22.00, "None"));

    	// 64. Stuffed Bell Peppers
    	recipes.put("Stuffed Bell Peppers", new RecipeData(
    	    "1. Cut tops off 4 bell peppers. Remove seeds.\n" +
    	    "2. Mix 1 lb cooked ground beef, 1 cup cooked rice, 1 can diced tomatoes, 1/2 cup shredded cheese.\n" +
    	    "3. Stuff peppers and place in baking dish. Pour 1 cup tomato sauce around peppers.\n" +
    	    "4. Cover and bake at 350°F for 45 mins. Uncover, top with more cheese, bake 15 more mins.",
    	    List.of("bell peppers", "ground beef", "rice", "diced tomatoes", "cheese", "tomato sauce"),
    	    350, 60, 13.25, "None"));

    	// 65. Chicken Pot Pie
    	recipes.put("Chicken Pot Pie", new RecipeData(
    	    "1. Sauté 1/2 cup each diced onion, carrot, and celery in 3 tbsp butter.\n" +
    	    "2. Stir in 1/4 cup flour, then 2 cups chicken broth and 1/2 cup milk to make sauce.\n" +
    	    "3. Add 2 cups cooked chicken and 1 cup frozen peas.\n" +
    	    "4. Pour into pie dish. Top with pie crust. Vent and bake at 375°F for 40 mins.",
    	    List.of("onion", "carrot", "celery", "butter", "flour", "chicken broth", "milk", "chicken", "peas", "pie crust"),
    	    375, 40, 16.00, "Dairy, Wheat"));

    	// 66. Beef Burgers
    	recipes.put("Beef Burgers", new RecipeData(
    	    "1. Mix 1 lb ground beef with 1 egg, 1/4 cup breadcrumbs, 1 tbsp Worcestershire.\n" +
    	    "2. Form into 4 patties. Season with salt/pepper.\n" +
    	    "3. Grill or pan-fry 4-5 mins per side until 160°F internal temp.\n" +
    	    "4. Serve on buns with lettuce, tomato, and condiments.",
    	    List.of("ground beef", "egg", "breadcrumbs", "Worcestershire", "burger buns", "lettuce", "tomato"),
    	    0, 0, 11.50, "Eggs, Wheat"));

    	// 67. Lemon Garlic Chicken
    	recipes.put("Lemon Garlic Chicken", new RecipeData(
    	    "1. Season 4 chicken thighs with salt/pepper. Brown in oil 5 mins per side. Remove.\n" +
    	    "2. Sauté 4 minced garlic cloves in same pan 30 secs. Add 1 cup chicken broth and 1/4 cup lemon juice.\n" +
    	    "3. Return chicken. Simmer covered 15 mins until cooked through.\n" +
    	    "4. Stir in 2 tbsp butter and 1/4 cup parsley before serving.",
    	    List.of("chicken thighs", "oil", "garlic", "chicken broth", "lemon", "butter", "parsley", "salt", "pepper"),
    	    0, 0, 12.75, "Dairy"));

    	// 68. Pork Fried Rice
    	recipes.put("Pork Fried Rice", new RecipeData(
    	    "1. Scramble 2 eggs in oil. Remove from pan.\n" +
    	    "2. Sauté 1 cup diced cooked pork, 1/2 cup each diced carrot and peas.\n" +
    	    "3. Add 3 cups cooked rice, 2 tbsp soy sauce, and 1 tsp sesame oil.\n" +
    	    "4. Return eggs. Stir-fry 3 mins. Top with green onions.",
    	    List.of("eggs", "cooked pork", "carrot", "peas", "rice", "soy sauce", "sesame oil", "green onions"),
    	    0, 0, 10.50, "Eggs, Soy"));

    	// 69. Beef Stew
    	recipes.put("Beef Stew", new RecipeData(
    	    "1. Brown 2 lbs cubed beef in oil. Remove.\n" +
    	    "2. Sauté 1 diced onion, 3 minced garlic cloves, and 3 sliced carrots.\n" +
    	    "3. Return beef. Add 4 cups beef broth, 2 tbsp tomato paste, 1 tsp thyme.\n" +
    	    "4. Simmer covered 2 hours. Add 2 diced potatoes last 45 mins.",
    	    List.of("beef cubes", "oil", "onion", "garlic", "carrots", "beef broth", "tomato paste", "thyme", "potatoes"),
    	    0, 0, 18.75, "None"));

    	// 70. Honey Glazed Ham
    	recipes.put("Honey Glazed Ham", new RecipeData(
    	    "1. Score 5 lb precooked ham. Place in roasting pan.\n" +
    	    "2. Mix 1/2 cup honey, 1/4 cup brown sugar, and 2 tbsp mustard for glaze.\n" +
    	    "3. Bake at 325°F for 1.5 hours, basting with glaze every 30 mins.\n" +
    	    "4. Let rest 15 mins before slicing.",
    	    List.of("precooked ham", "honey", "brown sugar", "mustard"),
    	    325, 90, 25.00, "None"));

    	// 71. Simple One-Pan Sausage and Peppers
    	recipes.put("Simple One-Pan Sausage and Peppers", new RecipeData(
    	    "1. Slice 4 Italian sausages, 2 bell peppers, and 1 onion.\n" +
    	    "2. Heat 1 tbsp oil in skillet over medium-high. Add sausages, cook 5 mins until browned.\n" +
    	    "3. Add peppers and onion. Cook 10 mins, stirring occasionally.\n" +
    	    "4. Season with salt, pepper, and Italian seasoning to taste.",
    	    List.of("Italian sausages", "bell peppers", "onion", "oil", "salt", "pepper", "Italian seasoning", "simple"),
    	    0, 0, 8.75, "None"));

    	// 72. Simple 3-Ingredient BBQ Chicken
    	recipes.put("Simple 3-Ingredient BBQ Chicken", new RecipeData(
    	    "1. Place 4 chicken thighs in baking dish. Season with salt and pepper.\n" +
    	    "2. Pour 1 cup BBQ sauce over chicken, turning to coat.\n" +
    	    "3. Bake at 375°F for 35 mins until chicken reaches 165°F.",
    	    List.of("chicken thighs", "BBQ sauce", "salt", "pepper", "simple","chicken"),
    	    375, 35, 7.50, "None"));

    	// 73. Simple Tomato Basil Pasta
    	recipes.put("Simple Tomato Basil Pasta", new RecipeData(
    	    "1. Cook 8 oz spaghetti according to package. Drain, reserving 1/2 cup pasta water.\n" +
    	    "2. In same pot, heat 2 tbsp olive oil with 2 minced garlic cloves for 1 min.\n" +
    	    "3. Add 1 can (14 oz) diced tomatoes and 1/4 cup chopped basil. Simmer 5 mins.\n" +
    	    "4. Toss with pasta, adding reserved water as needed. Top with parmesan.",
    	    List.of("spaghetti", "olive oil", "garlic", "diced tomatoes", "basil", "parmesan", "simple"),
    	    0, 0, 6.25, "Wheat, Dairy, Eggs"));

    	// 74. Simple Tuna Melt
    	recipes.put("Simple Tuna Melt", new RecipeData(
    	    "1. Mix 1 can tuna with 2 tbsp mayo and 1 tbsp relish.\n" +
    	    "2. Spread on 2 slices bread. Top with cheese slice.\n" +
    	    "3. Broil 2-3 mins until cheese melts. Cut diagonally.",
    	    List.of("canned tuna", "mayonnaise", "relish", "bread", "cheese", "simple"),
    	    0, 0, 4.00, "Dairy, Wheat"));

    	// 75. Simple Egg Drop Soup
    	recipes.put("Simple Egg Drop Soup", new RecipeData(
    	    "1. Bring 4 cups chicken broth to simmer in pot.\n" +
    	    "2. Whisk 2 eggs with 1 tbsp water. Slowly drizzle into broth while stirring.\n" +
    	    "3. Season with 1/2 tsp ginger powder and 1 tbsp chopped green onions.",
    	    List.of("chicken broth", "eggs", "ginger powder", "green onions", "simple"),
    	    0, 0, 3.25, "Eggs"));

    	// 76. Simple Garlic Butter Steak
    	recipes.put("Simple Garlic Butter Steak", new RecipeData(
    	    "1. Season 1 lb sirloin steak with salt and pepper.\n" +
    	    "2. Heat 1 tbsp oil in skillet over high heat. Cook steak 4 mins per side for medium-rare.\n" +
    	    "3. In last minute, add 2 tbsp butter and 2 crushed garlic cloves. Baste steak.\n" +
    	    "4. Rest 5 mins before slicing.",
    	    List.of("sirloin steak", "oil", "butter", "garlic", "salt", "pepper", "simple"),
    	    0, 0, 14.50, "Dairy"));

    	// 77. Simple Ham and Cheese Omelet
    	recipes.put("Simple Ham and Cheese Omelet", new RecipeData(
    	    "1. Beat 2 eggs with 1 tbsp milk, salt and pepper.\n" +
    	    "2. Melt 1 tsp butter in pan over medium. Pour in eggs.\n" +
    	    "3. When edges set, add 1/4 cup diced ham and 1/4 cup shredded cheese.\n" +
    	    "4. Fold in half. Cook 1 more minute.",
    	    List.of("eggs", "milk", "butter", "ham", "cheese", "salt", "pepper", "simple"),
    	    0, 0, 4.25, "Eggs, Dairy"));

    	// 78. Simple Baked Chicken Drumsticks
    	recipes.put("Simple Baked Chicken Drumsticks", new RecipeData(
    	    "1. Toss 6 chicken drumsticks with 2 tbsp oil, 1 tsp paprika, salt and pepper.\n" +
    	    "2. Arrange on baking sheet. Bake at 400°F for 35-40 mins until 165°F.\n" +
    	    "3. Optional: Broil last 2 mins for crispier skin.",
    	    List.of("chicken drumsticks", "oil", "paprika", "salt", "pepper", "simple"),
    	    400, 35, 8.00, "None"));

    	// 79. Simple Cabbage Stir Fry
    	recipes.put("Simple Cabbage Stir Fry", new RecipeData(
    	    "1. Heat 1 tbsp oil in wok. Add 1/2 sliced onion and 4 cups shredded cabbage.\n" +
    	    "2. Stir-fry 5 mins until softened. Add 1 tbsp soy sauce and 1 tsp sesame oil.\n" +
    	    "3. Optional: Add cooked noodles or rice for complete meal.",
    	    List.of("cabbage", "onion", "oil", "soy sauce", "sesame oil", "simple"),
    	    0, 0, 3.50, "Sesame, Soy"));

    	// 80. Simple Chocolate Pudding
    	recipes.put("Simple Chocolate Pudding", new RecipeData(
    	    "1. Whisk 1/4 cup sugar, 2 tbsp cocoa powder, 2 tbsp cornstarch, and pinch salt in saucepan.\n" +
    	    "2. Gradually whisk in 2 cups milk. Cook over medium heat until thickened.\n" +
    	    "3. Remove from heat. Stir in 1 tsp vanilla. Chill 2 hours.",
    	    List.of("sugar", "cocoa powder", "cornstarch", "milk", "vanilla", "salt", "simple"),
    	    0, 0, 4.00, "Dairy"));

    	// 81. Chicken Marsala
    	recipes.put("Chicken Marsala", new RecipeData(
    	    "1. Pound 4 chicken breasts to 1/2\" thickness. Dredge in flour seasoned with salt/pepper.\n" +
    	    "2. Brown in 2 tbsp butter + 1 tbsp oil 3-4 mins per side. Remove.\n" +
    	    "3. Sauté 8 oz sliced mushrooms in same pan. Add 1/2 cup Marsala wine and 1/2 cup chicken broth.\n" +
    	    "4. Simmer 5 mins until reduced by half. Return chicken to heat through.",
    	    List.of("chicken breasts", "flour", "butter", "oil", "mushrooms", "Marsala wine", "chicken broth"),
    	    0, 0, 16.25, "Dairy"));

    	// 82. Beef Bulgogi
    	recipes.put("Beef Bulgogi", new RecipeData(
    	    "1. Thinly slice 1.5 lbs flank steak against grain.\n" +
    	    "2. Marinate in 1/4 cup soy sauce, 2 tbsp brown sugar, 1 tbsp sesame oil, 3 minced garlic cloves, and 1 tsp ginger for 1 hour.\n" +
    	    "3. Stir-fry in batches over high heat 2-3 mins per batch.\n" +
    	    "4. Garnish with sesame seeds and green onions.",
    	    List.of("flank steak", "soy sauce", "brown sugar", "sesame oil", "garlic", "ginger", "sesame seeds", "green onions"),
    	    0, 0, 18.50, "Soy"));

    	// 83. Shrimp and Grits
    	recipes.put("Shrimp and Grits", new RecipeData(
    	    "1. Cook 1 cup grits according to package with 1/2 tsp salt.\n" +
    	    "2. Sauté 1 lb shrimp in 2 tbsp butter with 2 minced garlic cloves until pink.\n" +
    	    "3. Stir in 1/4 cup chicken broth, 1 tbsp lemon juice, and hot sauce to taste.\n" +
    	    "4. Serve shrimp over grits, garnished with chopped parsley.",
    	    List.of("grits", "shrimp", "butter", "garlic", "chicken broth", "lemon", "hot sauce", "parsley"),
    	    0, 0, 15.75, "Dairy"));

    	// 84. Pork Tonkatsu
    	recipes.put("Pork Tonkatsu", new RecipeData(
    	    "1. Pound 4 pork chops to 1/2\" thickness. Season with salt/pepper.\n" +
    	    "2. Dredge in flour, then beaten egg, then panko breadcrumbs.\n" +
    	    "3. Fry in 1/2\" oil at 350°F 3-4 mins per side until golden.\n" +
    	    "4. Slice and serve with tonkatsu sauce and shredded cabbage.",
    	    List.of("pork chops", "flour", "egg", "panko", "oil", "tonkatsu sauce", "cabbage"),
    	    0, 0, 14.25, "Eggs, Dairy, Wheat, Soy"));

    	// 85. Miso Salmon
    	recipes.put("Miso Salmon", new RecipeData(
    	    "1. Mix 3 tbsp white miso paste, 1 tbsp mirin, 1 tbsp sake, and 1 tbsp sugar.\n" +
    	    "2. Marinate 4 salmon fillets in mixture for 30 mins.\n" +
    	    "3. Broil 6-8 mins until caramelized and cooked through.\n" +
    	    "4. Garnish with sliced scallions.",
    	    List.of("salmon fillets", "miso paste", "mirin", "sake", "sugar", "scallions"),
    	    0, 0, 17.00, "None"));

    	// 86. Chicken Cordon Bleu
    	recipes.put("Chicken Cordon Bleu", new RecipeData(
    	    "1. Pound 4 chicken breasts thin. Layer each with 1 slice ham and 1 slice Swiss cheese.\n" +
    	    "2. Roll up and secure with toothpicks. Dredge in flour, egg, then breadcrumbs.\n" +
    	    "3. Bake at 375°F for 25-30 mins until golden and 165°F internal temp.",
    	    List.of("chicken breasts", "ham", "Swiss cheese", "flour", "egg", "breadcrumbs"),
    	    375, 30, 16.50, "Egg, Dairy, Wheat"));

    	// 87. Beef Rendang
    	recipes.put("Beef Rendang", new RecipeData(
    	    "1. Blend 6 shallots, 4 garlic cloves, 1\" ginger, and 2 chili peppers into paste.\n" +
    	    "2. Brown 2 lbs beef chunks. Remove. Sauté paste in same pot with 1 tbsp oil.\n" +
    	    "3. Return beef. Add 1 can coconut milk, 1 lemongrass stalk, and 1 tsp turmeric.\n" +
    	    "4. Simmer 2.5 hours until tender and sauce reduces.",
    	    List.of("beef chuck", "shallots", "garlic", "ginger", "chili peppers", "coconut milk", "lemongrass", "turmeric"),
    	    0, 0, 19.75, "None"));

    	// 88. Duck à l'Orange
    	recipes.put("Duck à l'Orange", new RecipeData(
    	    "1. Score duck breast skin in crosshatch. Season with salt/pepper.\n" +
    	    "2. Cook skin-side down in cold skillet over medium heat 8 mins until crispy.\n" +
    	    "3. Flip and cook 4 mins. Remove and rest.\n" +
    	    "4. Deglaze pan with 1/2 cup orange juice and 1 tbsp honey. Simmer 3 mins.",
    	    List.of("duck breast", "orange juice", "honey", "salt", "pepper"),
    	    0, 0, 22.50, "None"));

    	// 89. Lobster Thermidor
    	recipes.put("Lobster Thermidor", new RecipeData(
    	    "1. Cook 2 lobster tails (7-8 oz each) in boiling water 5 mins. Remove meat and chop.\n" +
    	    "2. Make sauce: Melt 2 tbsp butter, whisk in 2 tbsp flour, then add 1 cup milk, 1 tbsp mustard, and 1/4 cup grated cheese.\n" +
    	    "3. Mix sauce with lobster meat. Stuff shells and broil 3 mins until golden.",
    	    List.of("lobster tails", "butter", "flour", "milk", "mustard", "cheese"),
    	    0, 0, 28.75, "Egg, Dairy, Wheat"));

    	// 90. Coq au Vin
    	recipes.put("Coq au Vin", new RecipeData(
    	    "1. Brown 6 chicken thighs in 2 tbsp butter. Remove.\n" +
    	    "2. Sauté 8 oz mushrooms, 8 pearl onions, and 3 bacon slices in same pot.\n" +
    	    "3. Return chicken. Add 2 cups red wine, 1 cup chicken stock, and 2 tbsp tomato paste.\n" +
    	    "4. Simmer 1.5 hours until chicken is tender.",
    	    List.of("chicken thighs", "butter", "mushrooms", "pearl onions", "bacon", "red wine", "chicken stock", "tomato paste"),
    	    0, 0, 21.50, "Dairy"));
    	
    	// 1. Simple 3-Ingredient Peanut Butter Cookies (Nut Allergy)
    	recipes.put("Simple 3-Ingredient Peanut Butter Cookies", new RecipeData(
    	    "1. Mix 1 cup peanut butter, 1 cup sugar, and 1 egg until smooth.\n" +
    	    "2. Roll into 1-inch balls and place on baking sheet.\n" +
    	    "3. Flatten with fork in crisscross pattern.\n" +
    	    "4. Bake at 350°F for 10-12 minutes until edges are golden.",
    	    List.of("peanut butter", "sugar", "egg", "simple", "dessert"),
    	    350, 12, 3.50, "Nut"));

    	// 2. Simple Microwave Chocolate Lava Cake (Dairy option)
    	recipes.put("Simple Microwave Chocolate Lava Cake", new RecipeData(
    	    "1. In mug, whisk 4 tbsp flour, 3 tbsp sugar, 2 tbsp cocoa powder, 1/4 tsp baking powder.\n" +
    	    "2. Add 3 tbsp milk, 2 tbsp oil, and 1/4 tsp vanilla. Mix well.\n" +
    	    "3. Drop 1 tbsp chocolate chips in center (don't stir).\n" +
    	    "4. Microwave 1 minute. Let cool 1 minute before eating.",
    	    List.of("flour", "sugar", "cocoa powder", "baking powder", "milk", "oil", "vanilla", "chocolate chips", "simple", "dessert"),
    	    0, 0, 2.25, "Dairy"));

    	// 3. Classic Tiramisu (Alcohol, Dairy, Egg)
    	recipes.put("Classic Tiramisu", new RecipeData(
    	    "1. Beat 4 egg yolks with 1/2 cup sugar until pale. Mix in 1 cup mascarpone.\n" +
    	    "2. Dip 24 ladyfingers in 1 cup cooled espresso (mix with 2 tbsp rum if desired).\n" +
    	    "3. Layer soaked ladyfingers and mascarpone cream in dish.\n" +
    	    "4. Dust top with cocoa powder. Chill 6 hours minimum.",
    	    List.of("egg yolks", "sugar", "mascarpone", "ladyfingers", "espresso", "rum", "cocoa powder", "dessert"),
    	    0, 0, 18.75, "Dairy, Egg, Alcohol"));

    	// 4. Simple No-Bake Cheesecake (Dairy)
    	recipes.put("Simple No-Bake Cheesecake", new RecipeData(
    	    "1. Mix 1.5 cups crushed graham crackers with 6 tbsp melted butter. Press into pan.\n" +
    	    "2. Beat 16 oz cream cheese with 1/2 cup sugar until smooth.\n" +
    	    "3. Fold in 8 oz whipped topping. Spread over crust.\n" +
    	    "4. Chill 4 hours. Top with fruit if desired.",
    	    List.of("graham crackers", "butter", "cream cheese", "sugar", "whipped topping", "simple", "dessert"),
    	    0, 0, 12.50, "Dairy"));

    	// 5. Crème Brûlée (Dairy, Egg)
    	recipes.put("Crème Brûlée", new RecipeData(
    	    "1. Heat 2 cups heavy cream with 1 tsp vanilla until steaming.\n" +
    	    "2. Whisk 5 egg yolks with 1/3 cup sugar. Slowly add hot cream.\n" +
    	    "3. Pour into ramekins. Bake in water bath at 325°F for 40 mins.\n" +
    	    "4. Chill 4 hours. Sprinkle with sugar and torch until caramelized.",
    	    List.of("heavy cream", "vanilla", "egg yolks", "sugar", "dessert"),
    	    325, 40, 14.00, "Dairy, Egg"));

    	// 6. Simple Banana Pudding (Dairy)
    	recipes.put("Simple Banana Pudding", new RecipeData(
    	    "1. Layer 1 box vanilla wafers, 3 sliced bananas, and 1 box instant vanilla pudding (prepared with milk) in dish.\n" +
    	    "2. Repeat layers. Top with whipped cream.\n" +
    	    "3. Chill 2 hours before serving.",
    	    List.of("vanilla wafers", "bananas", "instant pudding", "milk", "whipped cream", "simple", "dessert"),
    	    0, 0, 8.25, "Dairy"));

    	// 7. Chocolate Soufflé (Dairy, Egg)
    	recipes.put("Chocolate Soufflé", new RecipeData(
    	    "1. Melt 4 oz dark chocolate with 3 tbsp butter. Cool slightly.\n" +
    	    "2. Whisk 3 egg yolks into chocolate. Beat 4 egg whites with 1/4 cup sugar to stiff peaks.\n" +
    	    "3. Fold egg whites into chocolate mixture. Pour into ramekins.\n" +
    	    "4. Bake at 375°F for 15-18 minutes until puffed.",
    	    List.of("dark chocolate", "butter", "eggs", "sugar", "dessert"),
    	    375, 18, 13.50, "Dairy, Egg"));

    	// 8. Simple Rice Krispie Treats (None)
    	recipes.put("Simple Rice Krispie Treats", new RecipeData(
    	    "1. Melt 3 tbsp butter in large pot. Add 10 oz marshmallows and stir until melted.\n" +
    	    "2. Remove from heat. Stir in 6 cups Rice Krispies cereal.\n" +
    	    "3. Press into greased pan. Let cool completely before cutting.",
    	    List.of("butter", "marshmallows", "Rice Krispies", "simple", "dessert"),
    	    0, 0, 5.00, "None"));

    	// 9. Baklava (Nut)
    	recipes.put("Baklava", new RecipeData(
    	    "1. Layer 1 lb phyllo dough sheets in buttered pan, brushing each with melted butter.\n" +
    	    "2. Every 5 sheets, add mixture of 2 cups chopped nuts and 1 tsp cinnamon.\n" +
    	    "3. Cut into diamonds before baking at 350°F for 45 mins.\n" +
    	    "4. Pour 1 cup honey syrup over hot baklava.",
    	    List.of("phyllo dough", "butter", "nuts", "cinnamon", "honey", "dessert"),
    	    350, 45, 16.25, "Nut"));

    	// 10. Simple Chocolate Covered Strawberries (Dairy option)
    	recipes.put("Simple Chocolate Covered Strawberries", new RecipeData(
    	    "1. Melt 8 oz chocolate chips with 1 tsp coconut oil in microwave (30 sec intervals).\n" +
    	    "2. Dip 1 lb washed/dried strawberries in chocolate.\n" +
    	    "3. Place on parchment paper. Chill 30 mins until set.",
    	    List.of("chocolate chips", "coconut oil", "strawberries", "simple", "dessert"),
    	    0, 0, 9.50, "Dairy"));

    	// 11. Panna Cotta (Dairy)
    	recipes.put("Panna Cotta", new RecipeData(
    	    "1. Bloom 2 tsp gelatin in 1/4 cup cold milk for 5 mins.\n" +
    	    "2. Heat 2 cups heavy cream with 1/3 cup sugar until steaming.\n" +
    	    "3. Dissolve gelatin in warm cream. Add 1 tsp vanilla.\n" +
    	    "4. Pour into ramekins. Chill 4 hours minimum.",
    	    List.of("gelatin", "milk", "heavy cream", "sugar", "vanilla", "dessert"),
    	    0, 0, 10.75, "Dairy"));

    	// 12. Simple Apple Crisp (None)
    	recipes.put("Simple Apple Crisp", new RecipeData(
    	    "1. Toss 4 sliced apples with 2 tbsp sugar and 1 tsp cinnamon.\n" +
    	    "2. Mix 1/2 cup flour, 1/2 cup oats, 1/3 cup brown sugar, and 1/3 cup cold butter into crumbs.\n" +
    	    "3. Layer apples and topping in baking dish.\n" +
    	    "4. Bake at 375°F for 35 mins until golden.",
    	    List.of("apples", "sugar", "cinnamon", "flour", "oats", "brown sugar", "butter", "simple", "dessert"),
    	    375, 35, 7.25, "None"));

    	// 13. Chocolate Mousse (Dairy, Egg)
    	recipes.put("Chocolate Mousse", new RecipeData(
    	    "1. Melt 6 oz semisweet chocolate. Cool slightly.\n" +
    	    "2. Whip 1 cup heavy cream to soft peaks.\n" +
    	    "3. Fold chocolate into cream with 3 beaten egg yolks.\n" +
    	    "4. Chill 4 hours before serving with whipped cream.",
    	    List.of("semisweet chocolate", "heavy cream", "eggs", "dessert"),
    	    0, 0, 11.00, "Dairy, Egg"));

    	// 14. Simple Lemon Bars (Dairy, Egg)
    	recipes.put("Simple Lemon Bars", new RecipeData(
    	    "1. Mix 1 cup flour, 1/4 cup sugar, and 1/2 cup cold butter into crust. Bake at 350°F for 15 mins.\n" +
    	    "2. Whisk 2 eggs, 3/4 cup sugar, 2 tbsp flour, 1/4 cup lemon juice, and zest of 1 lemon.\n" +
    	    "3. Pour over hot crust. Bake 20 mins more.\n" +
    	    "4. Cool completely before dusting with powdered sugar.",
    	    List.of("flour", "sugar", "butter", "eggs", "lemon", "powdered sugar", "simple", "dessert"),
    	    350, 35, 8.50, "Dairy, Egg"));

    	// 15. Bread Pudding (Dairy, Egg)
    	recipes.put("Bread Pudding", new RecipeData(
    	    "1. Toss 6 cups cubed stale bread with 1/2 cup raisins in baking dish.\n" +
    	    "2. Whisk 4 eggs, 2 cups milk, 1/2 cup sugar, 1 tsp cinnamon, and 1 tsp vanilla.\n" +
    	    "3. Pour over bread. Let soak 30 mins.\n" +
    	    "4. Bake at 350°F for 45 mins until set.",
    	    List.of("bread", "raisins", "eggs", "milk", "sugar", "cinnamon", "vanilla", "dessert"),
    	    350, 45, 9.25, "Dairy, Egg"));

    	// 16. Simple Chocolate Dipped Pretzels (Dairy option)
    	recipes.put("Simple Chocolate Dipped Pretzels", new RecipeData(
    	    "1. Melt 12 oz chocolate chips with 1 tbsp coconut oil.\n" +
    	    "2. Dip 30 pretzel rods halfway into chocolate.\n" +
    	    "3. Sprinkle with toppings if desired. Place on parchment.\n" +
    	    "4. Chill 15 mins until set.",
    	    List.of("chocolate chips", "coconut oil", "pretzel rods", "simple", "dessert"),
    	    0, 0, 6.50, "Dairy"));

    	// 17. Tres Leches Cake (Dairy, Egg)
    	recipes.put("Tres Leches Cake", new RecipeData(
    	    "1. Bake 1 box yellow cake mix according to package in 9x13 pan.\n" +
    	    "2. Mix 1 can evaporated milk, 1 can sweetened condensed milk, and 1/4 cup regular milk.\n" +
    	    "3. Poke holes in warm cake with fork. Slowly pour milk mixture over.\n" +
    	    "4. Chill 4 hours. Top with whipped cream.",
    	    List.of("yellow cake mix", "evaporated milk", "sweetened condensed milk", "milk", "whipped cream", "dessert"),
    	    0, 0, 12.00, "Dairy, Egg"));

    	// 18. Simple Fruit Salad (None)
    	recipes.put("Simple Fruit Salad", new RecipeData(
    	    "1. Chop 2 cups watermelon, 1 cup pineapple, 1 cup grapes, and 2 kiwis.\n" +
    	    "2. Toss with juice of 1 lime and 1 tbsp honey.\n" +
    	    "3. Chill 1 hour before serving.",
    	    List.of("watermelon", "pineapple", "grapes", "kiwi", "lime", "honey", "simple", "dessert"),
    	    0, 0, 7.00, "None"));

    	// 19. Chocolate Éclairs (Dairy, Egg)
    	recipes.put("Chocolate Éclairs", new RecipeData(
    	    "1. Make pâte à choux: Boil 1 cup water with 1/2 cup butter. Add 1 cup flour all at once.\n" +
    	    "2. Cool slightly. Beat in 4 eggs one at a time. Pipe into logs.\n" +
    	    "3. Bake at 425°F for 15 mins, then 375°F for 20 mins until golden.\n" +
    	    "4. Fill with pastry cream and dip in chocolate glaze.",
    	    List.of("water", "butter", "flour", "eggs", "pastry cream", "chocolate", "dessert"),
    	    425, 35, 15.75, "Dairy, Egg"));

    	// 20. Simple Mug Brownie (Dairy option)
    	recipes.put("Simple Mug Brownie", new RecipeData(
    	    "1. In mug, mix 4 tbsp flour, 4 tbsp sugar, 2 tbsp cocoa powder, pinch salt.\n" +
    	    "2. Stir in 3 tbsp milk and 2 tbsp oil until smooth.\n" +
    	    "3. Microwave 1 minute. Let cool 2 mins before eating.",
    	    List.of("flour", "sugar", "cocoa powder", "salt", "milk", "oil", "simple", "dessert"),
    	    0, 0, 1.50, "Dairy"));
    	

        // Add more recipes here with appropriate oven preheat temp and cook time
    }

    // Get all recipes
    public HashMap<String, RecipeData> getRecipes() {
        return recipes;
    }

    // Get recipes by ingredient
    public HashMap<String, RecipeData> getRecipesByIngredient(String ingredient) {
        HashMap<String, RecipeData> filteredRecipes = new HashMap<>();

        for (String recipeName : recipes.keySet()) {
            RecipeData data = recipes.get(recipeName);
            if (data.ingredients.contains(ingredient.toLowerCase())) {
                filteredRecipes.put(recipeName, data);
            }
        }

        return filteredRecipes;
    }
}
