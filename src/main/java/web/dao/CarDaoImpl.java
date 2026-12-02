package web.dao;

import org.springframework.stereotype.Component;
import web.models.Car;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class CarDaoImpl implements CarDao{
    private static long CAR_COUNT;
    private List<Car> cars;

    {
        cars = new ArrayList<>();

        cars.add(new Car(++CAR_COUNT, "Toyota Sprinter Trueno GT-Apex", "AE86"));
        cars.add(new Car(++CAR_COUNT, "Mazda RX-7 Type R", "FD3S"));
        cars.add(new Car(++CAR_COUNT, "Nissan Silvia K's", "S13"));
        cars.add(new Car(++CAR_COUNT, "Nissan 180SX Type II", "RPS13"));
        cars.add(new Car(++CAR_COUNT, "Toyota Corolla Levin SR", "AE85"));
    }

    public List<Car> cars(int count) {
        if (count >= 5 || count < 0) {
            return cars;
        }
        return cars.stream().limit(count).collect(Collectors.toList());
    }
}
