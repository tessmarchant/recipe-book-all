import java.util.ArrayList;

// Class for creating a Recipe
public class Recipe {
    // Instance variables
    private ArrayList<RecipeIngredient> ingredients;
    private String recipeName;
    
    // Constructor
    public Recipe(String name) {
        this.ingredients = new ArrayList<RecipeIngredient>();
        this.recipeName = name;
    }

    // Methods here...

    public static void main(String[] args) {
        
    }
}
