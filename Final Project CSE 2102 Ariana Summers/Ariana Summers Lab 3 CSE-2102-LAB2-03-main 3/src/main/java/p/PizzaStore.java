package p;
public class PizzaStore {
    private PizzaFactory factory;
    public PizzaStore(PizzaFactory factory) {
        this.factory = factory;
    }
    public Pizza orderPizza(String type) {
        Pizza pizza = factory.createPizza(type);
        pizza.prepare();
        pizza.bake();
        pizza.cut();
        pizza.box();

        return pizza;
    }
    public static void main(String[] args){
        PizzaFactory factory = new PizzaFactory();
        PizzaStore store = new PizzaStore(factory);

        System.out.println("Ordered Cheese Pizza");
        store.orderPizza("cheese");

        System.out.println("Ordered a Greek Pizza");
        store.orderPizza("greek");
    
    }
}