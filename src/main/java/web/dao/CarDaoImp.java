package web.dao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import web.model.Car;

import java.util.Arrays;
import java.util.List;

@Repository
public class CarDaoImp implements CarDao {
    private final List<Car> list = Arrays.asList(
            new Car("Toyota", "Supra", "Red"),
            new Car("Ford", "Mustang GT", "Teal"),
            new Car("Chevrolet", "Corvette Stingray", "Silver"),
            new Car("BMW", "M3", "Black"),
            new Car("Tesla", "Model S Plaid", "Dark Gray")
    );

    @Override
    public List<Car> getCars(int count) {
        return list;
    }
}
