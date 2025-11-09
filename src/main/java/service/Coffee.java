package service;

public class Coffee extends Beverage<Coffee> {

    @Override
    protected void brew() {System.out.println("goteando cafe a traves del filtro");}

    @Override
    protected void addCondiments() {System.out.println("agregando azucar y leche al cafe");}
}
