package mk.ukim.finki.wp.lab.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import mk.ukim.finki.wp.lab.model.enumerations.Cuisine;

import java.time.LocalDateTime;

@Data
@Entity
@NoArgsConstructor
@Table(name = "dishes")
public class Dish {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDateTime dateCreated;

    private String dishId;

    private String name;

    @Enumerated(EnumType.STRING)
    private Cuisine cuisine;

    private int preparationTime;

    @ManyToOne //many to many
    @JoinColumn(name = "chef_id")
    private Chef chef; //list

    public Dish(String dishId, String name, Cuisine cuisine, int preparationTime) {
        this.dishId = dishId;
        this.name = name;
        this.cuisine = cuisine;
        this.preparationTime = preparationTime;
        this.dateCreated = LocalDateTime.now();
    }

    public Dish(String dishId, String name, Cuisine cuisine, int preparationTime, Chef chef) { //list chefs
        this.dishId = dishId;
        this.name = name;
        this.cuisine = cuisine;
        this.preparationTime = preparationTime;
        this.chef = chef;
        this.dateCreated = LocalDateTime.now();
    }
}
