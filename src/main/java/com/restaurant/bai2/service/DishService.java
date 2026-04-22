package com.restaurant.bai2.service;

import com.restaurant.bai2.common.Dish;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class DishService {
    public List<Dish> getAllDishes() {
        List<Dish> dishes = new ArrayList<>();
        dishes.add(new Dish(1L, "Phở Bò Hà Nội", 55000, true));
        dishes.add(new Dish(2L, "Bún Chả", 45000, false));
        dishes.add(new Dish(3L, "Cơm Tấm Sườn Bì", 60000, true));
        dishes.add(new Dish(4L, "Bánh Mì Hội An", 30000, false));
        return dishes;
    }
}