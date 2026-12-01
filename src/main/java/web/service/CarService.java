package web.service;

import org.springframework.stereotype.Service;
import web.model.Car;

import java.util.ArrayList;
import java.util.List;

@Service
public class CarService {
    private final List<Car> cars = new ArrayList<>();

    public CarService() {
        // Создаем список из 5 машин (Пункт 3)
        cars.add(new Car("Toyota Camry", 2022, "White"));
        cars.add(new Car("BMW X5", 2021, "Black"));
        cars.add(new Car("Tesla Model 3", 2023, "Red"));
        cars.add(new Car("Audi A4", 2020, "Blue"));
        cars.add(new Car("Mercedes C-Class", 2022, "Silver"));
    }

    // Метод, возвращающий указанное число машин (Пункт 4)
    public List<Car> getCars(int count) {
        // Если count >= 5 (размер списка), возвращаем весь список
        if (count >= cars.size() || count < 0) {
            return cars;
        }
        // Иначе возвращаем первые count машин
        return cars.subList(0, count);
    }
}
