package mk.ukim.finki.wp.lab.bootstrap;

import jakarta.annotation.PostConstruct;
import mk.ukim.finki.wp.lab.model.Chef;
import mk.ukim.finki.wp.lab.model.Dish;
import mk.ukim.finki.wp.lab.model.enumerations.Cuisine;
import mk.ukim.finki.wp.lab.model.enumerations.Gender;
import mk.ukim.finki.wp.lab.repository.ChefRepository;
import mk.ukim.finki.wp.lab.repository.DishRepository;
import org.springframework.stereotype.Component;

@Component
public class DataHolder {

    private final ChefRepository chefRepository;
    private final DishRepository dishRepository;

    public DataHolder(ChefRepository chefRepository, DishRepository dishRepository) {
        this.chefRepository = chefRepository;
        this.dishRepository = dishRepository;
    }

    @PostConstruct
    public void init() {
        if (chefRepository.count() == 0) {
            Chef chef1 = new Chef("Gordon", "Ramsay", "World-renowned chef with 16 Michelin stars", Gender.MALE);
            Chef chef2 = new Chef("Jamie", "Oliver", "British chef and restaurateur known for Italian cuisine", Gender.MALE);
            Chef chef3 = new Chef("Massimo", "Bottura", "Italian chef and owner of Osteria Francescana", Gender.MALE);
            Chef chef4 = new Chef("Vikas", "Khanna", "Michelin-starred Indian chef and cookbook author", Gender.MALE);
            Chef chef5 = new Chef("Julia", "Child", "American chef who brought French cuisine to America", Gender.FEMALE);

            chefRepository.save(chef1);
            chefRepository.save(chef2);
            chefRepository.save(chef3);
            chefRepository.save(chef4);
            chefRepository.save(chef5);

            if (dishRepository.count() == 0) {
                dishRepository.save(new Dish("DISH001", "Pasta Carbonara", Cuisine.MACEDONIAN, 30, chef2));
                dishRepository.save(new Dish("DISH002", "Beef Wellington",Cuisine.GERMAN , 45, chef1));
                dishRepository.save(new Dish("DISH003", "Chicken Tikka Masala", Cuisine.ITALIAN, 40, chef4));
                dishRepository.save(new Dish("DISH004", "Sushi Roll",Cuisine.ITALIAN , 25));
                dishRepository.save(new Dish("DISH005", "Coq au Vin",Cuisine.ITALIAN , 60, chef5));
            }
        }
    }
}