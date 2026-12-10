package org.example.demo_demo_demo.form;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class PokemonForm {

    @NotBlank(message = "Name is required")
    @Size(max = 20, message = "Name cannot exceed 20 characters")
    private String name;

    @NotBlank(message = "Type is required")
    private String type;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }
}
