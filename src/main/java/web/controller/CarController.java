package web.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import web.service.CarService;
import web.service.CarServiceImpl;

@Controller
@RequestMapping("/cars")
public class CarController {

    private CarService carService = new CarServiceImpl();

    @GetMapping("/cars")
    public String cars(@RequestParam(value = "count", defaultValue = "5") int count,
                       Model model) {
        model.addAttribute("cars", carService.cars(count));
        return "cars/cars";
    }
}
