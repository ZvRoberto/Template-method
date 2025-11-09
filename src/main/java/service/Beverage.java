package service;

public abstract class Beverage<T extends Beverage<T>> {
    protected String name;

    public final void prepareRecipe() {
        try {
            boilWater();
            brew();
            pourInCup();
            addCondiments();
        } catch (Exception e) {
            System.out.println("no se pudo preparar la bebida: " + e.getMessage());
        }
    }

    protected void boilWater() {System.out.println("el agua esta hirviendo");}

    protected void pourInCup() {System.out.println("lo servimos en la taza");}

    protected abstract void brew();
    protected abstract void addCondiments();
}
