import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class RecipeManager {
    private List<Recipe> recipes;
    private Scanner scanner;

    public RecipeManager() {
        recipes = new ArrayList<>();
        scanner = new Scanner(System.in);
    }

    public void addRecipe() {
        System.out.println("\n=== Add New Recipe ===");
        
        System.out.print("Enter recipe name: ");
        String name = scanner.nextLine();
        
        System.out.print("Enter recipe category: ");
        String category = scanner.nextLine();
        
        Recipe recipe = new Recipe(name, category);
        
        System.out.print("Enter preparation time (minutes): ");
        recipe.setPrepTime(Integer.parseInt(scanner.nextLine()));
        
        System.out.print("Enter cooking time (minutes): ");
        recipe.setCookTime(Integer.parseInt(scanner.nextLine()));
        
        System.out.println("\nAdd ingredients (type 'done' when finished):");
        while (true) {
            System.out.print("Ingredient: ");
            String ingredient = scanner.nextLine();
            if (ingredient.equalsIgnoreCase("done")) {
                break;
            }
            recipe.addIngredient(ingredient);
        }
        
        System.out.println("\nAdd instructions (type 'done' when finished):");
        int step = 1;
        while (true) {
            System.out.print("Step " + step + ": ");
            String instruction = scanner.nextLine();
            if (instruction.equalsIgnoreCase("done")) {
                break;
            }
            recipe.addInstruction(instruction);
            step++;
        }
        
        recipes.add(recipe);
        System.out.println("Recipe added successfully!");
    }

    public void viewAllRecipes() {
        System.out.println("\n=== All Recipes ===");
        if (recipes.isEmpty()) {
            System.out.println("No recipes found.");
            return;
        }
        
        for (int i = 0; i < recipes.size(); i++) {
            Recipe recipe = recipes.get(i);
            System.out.println((i + 1) + ". " + recipe.getName() + " (" + recipe.getCategory() + ")");
            System.out.println("   Total Time: " + recipe.getTotalTime() + " minutes");
            System.out.println();
        }
    }

    public void viewRecipeDetails() {
        if (recipes.isEmpty()) {
            System.out.println("No recipes available.");
            return;
        }
        
        viewAllRecipes();
        System.out.print("Enter recipe number to view details: ");
        int choice = Integer.parseInt(scanner.nextLine()) - 1;
        
        if (choice >= 0 && choice < recipes.size()) {
            Recipe recipe = recipes.get(choice);
            System.out.println("\n" + recipe);
        } else {
            System.out.println("Invalid recipe number.");
        }
    }

    public void searchRecipes() {
        System.out.println("\n=== Search Recipes ===");
        System.out.println("1. Search by name");
        System.out.println("2. Search by category");
        System.out.println("3. Search by ingredient");
        System.out.print("Choose search option: ");
        
        int option = Integer.parseInt(scanner.nextLine());
        System.out.print("Enter search term: ");
        String searchTerm = scanner.nextLine().toLowerCase();
        
        List<Recipe> results = new ArrayList<>();
        
        switch (option) {
            case 1:
                for (Recipe recipe : recipes) {
                    if (recipe.getName().toLowerCase().contains(searchTerm)) {
                        results.add(recipe);
                    }
                }
                break;
            case 2:
                for (Recipe recipe : recipes) {
                    if (recipe.getCategory().toLowerCase().contains(searchTerm)) {
                        results.add(recipe);
                    }
                }
                break;
            case 3:
                for (Recipe recipe : recipes) {
                    for (String ingredient : recipe.getIngredients()) {
                        if (ingredient.toLowerCase().contains(searchTerm)) {
                            results.add(recipe);
                            break;
                        }
                    }
                }
                break;
            default:
                System.out.println("Invalid option.");
                return;
        }
        
        System.out.println("\nSearch Results:");
        if (results.isEmpty()) {
            System.out.println("No recipes found matching your search.");
        } else {
            for (int i = 0; i < results.size(); i++) {
                Recipe recipe = results.get(i);
                System.out.println((i + 1) + ". " + recipe.getName() + " (" + recipe.getCategory() + ")");
            }
        }
    }

    public void run() {
        System.out.println("=== Online Recipe Organizer ===");
        
        while (true) {
            System.out.println("\nMain Menu:");
            System.out.println("1. Add new recipe");
            System.out.println("2. View all recipes");
            System.out.println("3. View recipe details");
            System.out.println("4. Search recipes");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");
            
            int choice = Integer.parseInt(scanner.nextLine());
            
            switch (choice) {
                case 1:
                    addRecipe();
                    break;
                case 2:
                    viewAllRecipes();
                    break;
                case 3:
                    viewRecipeDetails();
                    break;
                case 4:
                    searchRecipes();
                    break;
                case 5:
                    System.out.println("Thank you for using Online Recipe Organizer!");
                    return;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }
}
