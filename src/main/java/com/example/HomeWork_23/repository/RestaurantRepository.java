package com.example.HomeWork_23.repository;

import com.example.HomeWork_23.model.Restaurant;
import org.springframework.data.jpa.repository.JpaRepository;


import java.util.List;

public interface RestaurantRepository extends JpaRepository<Restaurant,Long> {

    Restaurant findByName(String name);
    List<Restaurant>findByCuisineType(String cuisineType);
}
