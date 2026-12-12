
package car_rental.dto;

import jakarta.validation.constraints.NotBlank;

public class StateRequest {

    @NotBlank(message = "State name is required")
    private String name;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
