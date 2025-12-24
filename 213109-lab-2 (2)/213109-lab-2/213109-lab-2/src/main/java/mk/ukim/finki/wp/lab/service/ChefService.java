package mk.ukim.finki.wp.lab.service;

import mk.ukim.finki.wp.lab.model.Chef;
import mk.ukim.finki.wp.lab.model.Dish;
import mk.ukim.finki.wp.lab.model.enumerations.Gender;

import java.util.List;

public interface ChefService {
    List<Chef> listChefs();
    Chef findById(Long id);
    Chef addDishToChef(Long chefId, String dishId);
    Chef create(Long id, String firstName, String lastName, String bio, Gender gender);
    Chef update(Long id, String firstName, String lastName, String bio, Gender gender);
    void delete(Long id);
}
