package p;
public class PizzaFactory {
    public Pizza createPizza(String type) {
        if (type == null) {
            return null;
        }
        switch (type.trim().toLowerCase()) {
            case "cheese":
                return new Cheese();
            case "greek":
                return new Greek();
            case "pepperoni":
                return new Pepperoni();
            case "glutenfree":
            case "gluten-free":
                return new GlutenFree();
            default:
                throw new IllegalArgumentException("Unknown pizza type: " + type);
        }
    }
}