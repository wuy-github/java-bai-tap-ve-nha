package edu.ut;


import service.ConcreateFactoryX;
import service.IAbstractFactory;
import service.IProductA;
import service.IProductB;

public class Main {
    public static void main(String[] args) {

        System.out.println("Hello and welcome!");
        IAbstractFactory factory = new ConcreateFactoryX();
        IProductA a = factory.createProductA();
        IProductB b= factory.createProductB();
//test
        a.use();
        b.use();
    }
}