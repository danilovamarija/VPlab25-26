package mk.ukim.finki.wp.lab.service.impl;

import mk.ukim.finki.wp.lab.model.Chef;
import mk.ukim.finki.wp.lab.model.Dish;
import mk.ukim.finki.wp.lab.model.enumerations.Cuisine;
import mk.ukim.finki.wp.lab.repository.ChefRepository;
import mk.ukim.finki.wp.lab.repository.DishRepository;
import mk.ukim.finki.wp.lab.service.DishService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DishServiceImpl implements DishService {

    private final DishRepository dishRepository;
    private final ChefRepository chefRepository;

    public DishServiceImpl(DishRepository dishRepository, ChefRepository chefRepository) {
        this.dishRepository = dishRepository;
        this.chefRepository = chefRepository;
    }

    @Override
    public Dish findById(Long id) {
        return dishRepository.findById(id).orElse(null);
    }

    @Override
    public Dish create(String dishId, String name, Cuisine cuisine, int preparationTime, Long chefId) {
        Dish dish = new Dish(dishId, name, cuisine, preparationTime);

        if (chefId != null) {
            Chef chef = chefRepository.findById(chefId).orElse(null);
            dish.setChef(chef);
        }

        return dishRepository.save(dish);
    }

    @Override
    public Dish update(Long id, String dishId, String name, Cuisine cuisine, int preparationTime, Long chefId) {
        Dish existing = findById(id);

        if (existing == null) {
            return null;
        }

        existing.setDishId(dishId);
        existing.setName(name);
        existing.setCuisine(cuisine);
        existing.setPreparationTime(preparationTime);

        if (chefId != null) {
            Chef chef = chefRepository.findById(chefId).orElse(null);
            existing.setChef(chef);
        } else {
            existing.setChef(null);
        }

        return dishRepository.save(existing);
    }

    @Override
    public void delete(Long id) {
        dishRepository.deleteById(id);
    }

    @Override
    public List<Dish> listDishes() {
        return dishRepository.findAll();
    }

    @Override
    public Dish findByDishId(String dishId) {
        return dishRepository.findByDishId(dishId);
    }
}
