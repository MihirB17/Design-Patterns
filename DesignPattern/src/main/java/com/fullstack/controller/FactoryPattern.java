package com.fullstack.controller;

interface Category{

    void show();

}

class Electronics implements Category{

    @Override
    public void show() {
        IO.println("Electronics");
    }
}

class Sports implements Category{

    @Override
    public void show() {
        IO.println("Sports");
    }
}

class HealthCare implements Category{

    @Override
    public void show() {
        IO.println("Healthcare");
    }
}
class CategoryFactory{
    Category getCategory(String category){
        if (category.equals("Electronics")){
            return new Electronics();
        }else if (category.equals("Sports")){
            return new Sports();
        } else if (category.equals("Healtcare")) {
            return new HealthCare();
        }else {
            return null;
        }
    }
}
public class FactoryPattern {

    static void main() {

        CategoryFactory categoryFactory = new CategoryFactory();
        Category category = categoryFactory.getCategory("Healtcare");
        category.show();

    }


}
