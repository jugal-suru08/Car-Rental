
package car_rental.dto;

public class StateResponse {

    private Long id;
    private String name;

    public StateResponse(Long id, String name) {
        this.id = id;
        this.name = name;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }
}
