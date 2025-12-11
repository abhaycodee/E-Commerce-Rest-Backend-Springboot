package com.RestApi.Model;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;




@Entity
@Table(name = "products")
public class Product {
	
	
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

	@NotBlank(message = "Name cannot be blank...")
	@NotNull(message = "Name cannot be null...")
    private String name;
	
	@Positive(message = "Price cannot be negative...")
    private Double price;
	@NotBlank(message = "Desc cannot be blank...")
	@Size(min = 15,message = "Desc size atleast 15 characters")
    private String description;

    public Product() {}

    public Product(String name, Double price, String description) {
        this.name = name;
        this.price = price;
        this.description = description;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Double getPrice() { return price; }
    public void setPrice(Double price) { this.price = price; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
	
	

    
    
    
}
