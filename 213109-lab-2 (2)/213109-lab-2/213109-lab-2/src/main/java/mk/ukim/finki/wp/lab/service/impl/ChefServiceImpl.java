package mk.ukim.finki.wp.lab.service.impl;

import mk.ukim.finki.wp.lab.model.Chef;
import mk.ukim.finki.wp.lab.model.Dish;
import mk.ukim.finki.wp.lab.model.enumerations.Gender;
import mk.ukim.finki.wp.lab.repository.ChefRepository;
import mk.ukim.finki.wp.lab.repository.DishRepository;
import mk.ukim.finki.wp.lab.service.ChefService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ChefServiceImpl implements ChefService {

    private final ChefRepository chefRepository;
    private final DishRepository dishRepository;

    public ChefServiceImpl(ChefRepository chefRepository, DishRepository dishRepository) {
        this.chefRepository = chefRepository;
        this.dishRepository = dishRepository;
    }

    @Override
    public List<Chef> listChefs() {
        return chefRepository.findAll();
    }

    @Override
    public Chef findById(Long id) {
        return chefRepository.findById(id).orElse(null);
    }

    @Override
    public Chef addDishToChef(Long chefId, String dishId) {
        Chef chef = chefRepository.findById(chefId).orElse(null);
        Dish dish = dishRepository.findByDishId(dishId);

        if (chef != null && dish != null) {
            dish.setChef(chef);
            dishRepository.save(dish);
            return chef;
        }

        return null;
    }

    @Override
    public Chef create(Long id, String firstName, String lastName, String bio, Gender gender) {
        Chef chef = new Chef(id, firstName, lastName, bio, gender);
        return chefRepository.save(chef);
    }

    @Override
    public Chef update(Long id, String firstName, String lastName, String bio, Gender gender) {
        Chef existing = findById(id);

        if (existing == null) {
            return null;
        }

        existing.setId(id);
        existing.setFirstName(firstName);
        existing.setLastName(lastName);
        existing.setBio(bio);
        existing.setGender(gender);

        return chefRepository.save(existing);
    }

    @Override
    public void delete(Long id) {
        chefRepository.deleteById(id);
    }
}
