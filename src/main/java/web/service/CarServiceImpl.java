package web.service;

import org.springframework.stereotype.Service;
import web.entity.Car;

import java.util.ArrayList;
import java.util.List;

@Service
public class CarServiceImpl implements CarService {

    private final List<Car> cars = new ArrayList<>();

    public CarServiceImpl() {
        cars.add(new Car("Toyota Camry", 2022, "White"));
        cars.add(new Car("BMW X5", 2021, "Black"));
        cars.add(new Car("Tesla Model 3", 2023, "Red"));
        cars.add(new Car("Audi A4", 2020, "Blue"));
        cars.add(new Car("Mercedes C-Class", 2022, "Silver"));
    }

    @Override
    public List<Car> getCars(int count) {
        if (count >= cars.size() || count < 0) {
            return cars;
        }
        return cars.subList(0, count);
    }
}