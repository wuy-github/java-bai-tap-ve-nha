package service;

import model.ProductAY;
import model.ProductBY;

public class ConcreateFactoryY implements IAbstractFactory {
    @Override
    public IProductA createProductA() {
        return new ProductAY();
    }

    @Override
    public IProductB createProductB() {
        return new ProductBY();
    }
}
