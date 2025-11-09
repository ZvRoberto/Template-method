package service;

public class Main {
    public static void main(String[] args) {
        Beverage<Tea> tea = new Tea();
        tea.prepareRecipe();

        System.out.println("--------------------");

        Beverage<Coffee> coffee = new Coffee();
        coffee.prepareRecipe();
    }
}
