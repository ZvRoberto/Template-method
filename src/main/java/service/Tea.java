package service;

public class Tea extends Beverage<Tea> {

    @Override
    protected void brew() {System.out.println("remojando la bolsa de té");}

    @Override
    protected void addCondiments() {System.out.println("agregamos limón al té");}
}
