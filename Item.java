package com.shopping.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name="Items")
public class Item {

	//@Id
   // @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private int id;

	    @NotBlank(message = "Name is required")
	    private String name;

	    @NotBlank(message = "Description is required")
	    private String description;

	    private double price;

	    // Constructors
	    public Item() {}

	    public Item(int id, String name, String description, double price) {
	        this.id = id;
	        this.name = name;
	        this.description = description;
	        this.price = price;
	    }

	    // Getters & Setters
	    public int getId() { return id; }
	    public void setId(int id) { this.id = id; }

	    public String getName() { return name; }
	    public void setName(String name) { this.name = name; }

	    public String getDescription() { return description; }
	    public void setDescription(String description) { this.description = description; }

	    public double getPrice() { return price; }
	    public void setPrice(double price) { this.price = price; }
	}
	