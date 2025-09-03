package com.example.HomeWork_23.repository;

import com.example.HomeWork_23.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;


public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    @Query("""
            select e from Employee e
            join e.restaurant r where r.id = :restaurantId""")
    List<Employee> findEmployeesByRestaurant(@Param("restaurantId") Long restaurantId);
    @Query("""
             select r.name, sum(e.salary) from  Employee e
             join e.restaurant r group by r.name""")
    List<Object[]> getTotalSalaryPerRestaurant();
    @Query("""
            select e from Employee e
            join e.restaurant r WHERE r.name = :restaurantName""")
    List<Employee> findEmployeesByRestaurantName(@Param("restaurantName") String restaurantName);

}
