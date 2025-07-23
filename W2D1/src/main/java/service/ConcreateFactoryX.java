package service;

import model.ProductAX;
import model.ProductBX;


public class ConcreateFactoryX implements IAbstractFactory {

    @Override
    public IProductA createProductA() {
        return new ProductAX();
    }

    @Override
    public IProductB createProductB() {
        return new ProductBX();
    }
}
