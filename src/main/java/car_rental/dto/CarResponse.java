
package car_rental.dto;

public class CarResponse {

    private Long id;
    private String brand;
    private String model;
    private double pricePerDay;
    private String fuelType;
    private String transmission;
    private int seatingCapacity;
    private boolean available;
    private Long cityId;
    private String cityName;

    public CarResponse(
            Long id,
            String brand,
            String model,
            double pricePerDay,
            String fuelType,
            String transmission,
            int seatingCapacity,
            boolean available,
            Long cityId,
            String cityName) {
        this.id = id;
        this.brand = brand;
        this.model = model;
        this.pricePerDay = pricePerDay;
        this.fuelType = fuelType;
        this.transmission = transmission;
        this.seatingCapacity = seatingCapacity;
        this.available = available;
        this.cityId = cityId;
        this.cityName = cityName;
    }

    public Long getId() { return id; }
    public String getBrand() { return brand; }
    public String getModel() { return model; }
    public double getPricePerDay() { return pricePerDay; }
    public String getFuelType() { return fuelType; }
    public String getTransmission() { return transmission; }
    public int getSeatingCapacity() { return seatingCapacity; }
    public boolean isAvailable() { return available; }
    public Long getCityId() { return cityId; }
    public String getCityName() { return cityName; }
}
