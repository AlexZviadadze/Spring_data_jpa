package com.example.HomeWork_23.service;

import com.example.HomeWork_23.model.Employee;
import com.example.HomeWork_23.model.Restaurant;
import com.example.HomeWork_23.repository.EmployeeRepository;
import com.example.HomeWork_23.repository.RestaurantRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;

import  java.util.List;

@Service
public class MainService {

    private  final EmployeeRepository employeeRepository;
    private  final RestaurantRepository restaurantRepository;

    public  MainService (EmployeeRepository employeeRepository,RestaurantRepository restaurantRepository){
        this.employeeRepository = employeeRepository;
        this.restaurantRepository = restaurantRepository;
    }

    @PostConstruct
    public  void loadInitialData(){

        Restaurant r1 = new Restaurant("2 Tona", "Tbilisi","Georgian", 4.5);
        Restaurant r2 = new Restaurant("HB", "Tbilisi","Geogian ",4.9);
        Restaurant r3 = new Restaurant("Sushi Bar", "Batumi","Japanese ",3.9);

        restaurantRepository.save(r1);
        restaurantRepository.save(r2);
        restaurantRepository.save(r3);

        Employee e1 = new Employee("Giorgi", "Chef", 3000.0, r1);
        Employee e2 = new Employee("Nino", "Waiter", 800.0, r1);
        Employee e3 = new Employee("Luka", "Chef", 4500.0, r3);
        Employee e4 = new Employee("Nika", "Barman", 2000.0, r2);
        Employee e5 = new Employee("Alex", "Manager", 9000.0, r2);


        employeeRepository.save(e1);
        employeeRepository.save(e2);
        employeeRepository.save(e3);
        employeeRepository.save(e4);
        employeeRepository.save(e5);

        List<Employee> tonaEmployees = employeeRepository.findEmployeesByRestaurant(r1.getId());
        System.out.println("2 Tona Employees: " + tonaEmployees);

        List<Object[]> salaries = employeeRepository.getTotalSalaryPerRestaurant();
        for (Object[] row : salaries) {
            System.out.println("Restaurant: " + row[0] + " | Total Salary: " + row[1]);
        }

        List<Employee> sushiEmployees = employeeRepository.findEmployeesByRestaurantName("HB");
        System.out.println("HB Employees: " + sushiEmployees);


    }

}
