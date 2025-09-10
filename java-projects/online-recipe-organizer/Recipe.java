import java.util.ArrayList;
import java.util.List;

public class Recipe {
    private String name;
    private String category;
    private List<String> ingredients;
    private List<String> instructions;
    private int prepTime; // in minutes
    private int cookTime; // in minutes

    public Recipe(String name, String category) {
        this.name = name;
        this.category = category;
        this.ingredients = new ArrayList<>();
        this.instructions = new ArrayList<>();
        this.prepTime = 0;
        this.cookTime = 0;
    }

    // Getters and setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public List<String> getIngredients() {
        return ingredients;
    }

    public void addIngredient(String ingredient) {
        ingredients.add(ingredient);
    }

    public List<String> getInstructions() {
        return instructions;
    }

    public void addInstruction(String instruction) {
        instructions.add(instruction);
    }

    public int getPrepTime() {
        return prepTime;
    }

    public void setPrepTime(int prepTime) {
        this.prepTime = prepTime;
    }

    public int getCookTime() {
        return cookTime;
    }

    public void setCookTime(int cookTime) {
        this.cookTime = cookTime;
    }

    public int getTotalTime() {
        return prepTime + cookTime;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Recipe: ").append(name).append("\n");
        sb.append("Category: ").append(category).append("\n");
        sb.append("Prep Time: ").append(prepTime).append(" minutes\n");
        sb.append("Cook Time: ").append(cookTime).append(" minutes\n");
        sb.append("Total Time: ").append(getTotalTime()).append(" minutes\n");
        
        sb.append("\nIngredients:\n");
        for (int i = 0; i < ingredients.size(); i++) {
            sb.append((i + 1)).append(". ").append(ingredients.get(i)).append("\n");
        }
        
        sb.append("\nInstructions:\n");
        for (int i = 0; i < instructions.size(); i++) {
            sb.append((i + 1)).append(". ").append(instructions.get(i)).append("\n");
        }
        
        return sb.toString();
    }
}
