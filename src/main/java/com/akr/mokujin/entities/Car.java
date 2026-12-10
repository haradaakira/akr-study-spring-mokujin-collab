package com.akr.mokujin.entities;

import com.akr.mokujin.enums.FuelType;
import com.akr.mokujin.enums.Transmission;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.awt.Color;
import java.math.BigDecimal;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Car {

    private Long id;
    private String brand;
    private String model;
    private int year;
    private BigDecimal price;
    private int mileage;
    private FuelType fuelType;
    private Transmission transmission;
    private Color color;
    private int horsepower;
    private boolean available;

    public String getFullName() {
        return brand + " " + model;
    }

    public boolean isElectric() {
        return fuelType == FuelType.ELECTRIC;
    }

    public boolean isAutomatic() {
        return transmission == Transmission.AUTOMATIC;
    }

    public boolean hasLowMileage() {
        return mileage < 30_000;
    }

    public boolean isRecent() {
        return year >= 2022;
    }

    public boolean isHighPerformance() {
        return horsepower >= 250;
    }

    public boolean isWithinPriceRange(BigDecimal minimum, BigDecimal maximum) {
        return price.compareTo(minimum) >= 0
                && price.compareTo(maximum) <= 0;
    }

    public static List<Car> createCarList() {
        return List.of(
                new Car(1L, "Toyota", "Corolla", 2022, new BigDecimal("145000.00"), 42000, FuelType.FLEX, Transmission.AUTOMATIC, Color.WHITE, 177, true),
                new Car(2L, "Honda", "Civic", 2020, new BigDecimal("138000.00"), 68000, FuelType.GASOLINE, Transmission.AUTOMATIC, Color.BLACK, 173, true),
                new Car(3L, "Volkswagen", "Golf GTI", 2019, new BigDecimal("190000.00"), 51000, FuelType.GASOLINE, Transmission.AUTOMATIC, Color.RED, 230, false),
                new Car(4L, "Ford", "Mustang GT", 2021, new BigDecimal("485000.00"), 18000, FuelType.GASOLINE, Transmission.AUTOMATIC, Color.BLUE, 483, true),
                new Car(5L, "Chevrolet", "Onix", 2023, new BigDecimal("92000.00"), 23000, FuelType.FLEX, Transmission.MANUAL, Color.LIGHT_GRAY, 116, true),
                new Car(6L, "BMW", "320i", 2022, new BigDecimal("295000.00"), 29000, FuelType.GASOLINE, Transmission.AUTOMATIC, Color.BLACK, 184, true),
                new Car(7L, "Tesla", "Model 3", 2023, new BigDecimal("310000.00"), 15000, FuelType.ELECTRIC, Transmission.AUTOMATIC, Color.WHITE, 283, false),
                new Car(8L, "Volvo", "XC40", 2022, new BigDecimal("330000.00"), 34000, FuelType.HYBRID, Transmission.AUTOMATIC, Color.GRAY, 262, true),
                new Car(9L, "Jeep", "Renegade", 2021, new BigDecimal("125000.00"), 57000, FuelType.FLEX, Transmission.AUTOMATIC, Color.GREEN, 185, true),
                new Car(10L, "Porsche", "911 Carrera", 2020, new BigDecimal("890000.00"), 12000, FuelType.GASOLINE, Transmission.AUTOMATIC, Color.YELLOW, 385, false),
                new Car(11L, "Fiat", "Pulse", 2023, new BigDecimal("118000.00"), 19000, FuelType.FLEX, Transmission.AUTOMATIC, Color.RED, 130, true),
                new Car(12L, "Audi", "A4", 2021, new BigDecimal("275000.00"), 38000, FuelType.GASOLINE, Transmission.AUTOMATIC, Color.BLUE, 190, true),
                new Car(13L, "Mercedes-Benz", "C200", 2022, new BigDecimal("325000.00"), 26000, FuelType.GASOLINE, Transmission.AUTOMATIC, Color.LIGHT_GRAY, 204, true),
                new Car(14L, "Nissan", "Sentra", 2023, new BigDecimal("165000.00"), 11000, FuelType.GASOLINE, Transmission.AUTOMATIC, Color.GRAY, 151, true),
                new Car(15L, "Hyundai", "HB20", 2022, new BigDecimal("88000.00"), 31000, FuelType.FLEX, Transmission.MANUAL, Color.WHITE, 120, true),
                new Car(16L, "Kia", "Sportage", 2021, new BigDecimal("210000.00"), 47000, FuelType.GASOLINE, Transmission.AUTOMATIC, Color.BLACK, 167, false),
                new Car(17L, "Renault", "Kwid", 2023, new BigDecimal("72000.00"), 14000, FuelType.FLEX, Transmission.MANUAL, Color.ORANGE, 71, true),
                new Car(18L, "Peugeot", "208", 2022, new BigDecimal("98000.00"), 27000, FuelType.FLEX, Transmission.AUTOMATIC, Color.BLUE, 116, true),
                new Car(19L, "Citroen", "C4 Cactus", 2021, new BigDecimal("112000.00"), 44000, FuelType.FLEX, Transmission.AUTOMATIC, Color.WHITE, 173, false),
                new Car(20L, "Mitsubishi", "Eclipse Cross", 2022, new BigDecimal("215000.00"), 35000, FuelType.GASOLINE, Transmission.AUTOMATIC, Color.RED, 165, true),
                new Car(21L, "Subaru", "Forester", 2020, new BigDecimal("195000.00"), 61000, FuelType.GASOLINE, Transmission.AUTOMATIC, Color.GREEN, 182, true),
                new Car(22L, "Land Rover", "Range Rover Evoque", 2021, new BigDecimal("410000.00"), 33000, FuelType.DIESEL, Transmission.AUTOMATIC, Color.BLACK, 180, false),
                new Car(23L, "Ram", "Rampage", 2024, new BigDecimal("255000.00"), 8000, FuelType.DIESEL, Transmission.AUTOMATIC, Color.GRAY, 170, true),
                new Car(24L, "Chevrolet", "S10", 2022, new BigDecimal("245000.00"), 39000, FuelType.DIESEL, Transmission.AUTOMATIC, Color.WHITE, 200, true),
                new Car(25L, "Toyota", "Hilux", 2021, new BigDecimal("265000.00"), 52000, FuelType.DIESEL, Transmission.AUTOMATIC, Color.LIGHT_GRAY, 204, true),
                new Car(26L, "Ford", "Ranger", 2023, new BigDecimal("290000.00"), 17000, FuelType.DIESEL, Transmission.AUTOMATIC, Color.BLUE, 250, false),
                new Car(27L, "Volkswagen", "T-Cross", 2022, new BigDecimal("142000.00"), 28000, FuelType.FLEX, Transmission.AUTOMATIC, Color.GRAY, 150, true),
                new Car(28L, "Honda", "HR-V", 2023, new BigDecimal("180000.00"), 13000, FuelType.FLEX, Transmission.AUTOMATIC, Color.WHITE, 177, true),
                new Car(29L, "Toyota", "Yaris", 2021, new BigDecimal("105000.00"), 49000, FuelType.FLEX, Transmission.AUTOMATIC, Color.RED, 110, false),
                new Car(30L, "Fiat", "Fastback", 2023, new BigDecimal("145000.00"), 16000, FuelType.FLEX, Transmission.AUTOMATIC, Color.BLACK, 185, true),
                new Car(31L, "BMW", "X1", 2021, new BigDecimal("285000.00"), 37000, FuelType.GASOLINE, Transmission.AUTOMATIC, Color.WHITE, 192, true),
                new Car(32L, "Audi", "Q3", 2022, new BigDecimal("310000.00"), 24000, FuelType.GASOLINE, Transmission.AUTOMATIC, Color.GRAY, 231, false),
                new Car(33L, "Mercedes-Benz", "GLA 200", 2023, new BigDecimal("350000.00"), 12000, FuelType.GASOLINE, Transmission.AUTOMATIC, Color.BLACK, 163, true),
                new Car(34L, "Volvo", "XC60", 2022, new BigDecimal("420000.00"), 22000, FuelType.HYBRID, Transmission.AUTOMATIC, Color.BLUE, 462, true),
                new Car(35L, "BYD", "Dolphin", 2024, new BigDecimal("150000.00"), 5000, FuelType.ELECTRIC, Transmission.AUTOMATIC, Color.WHITE, 95, true),
                new Car(36L, "BYD", "Seal", 2024, new BigDecimal("295000.00"), 3000, FuelType.ELECTRIC, Transmission.AUTOMATIC, Color.GRAY, 531, true),
                new Car(37L, "GWM", "Haval H6", 2023, new BigDecimal("220000.00"), 14000, FuelType.HYBRID, Transmission.AUTOMATIC, Color.BLACK, 243, true),
                new Car(38L, "Mini", "Cooper S", 2021, new BigDecimal("230000.00"), 31000, FuelType.GASOLINE, Transmission.AUTOMATIC, Color.GREEN, 192, false),
                new Car(39L, "Lexus", "NX 350h", 2023, new BigDecimal("415000.00"), 10000, FuelType.HYBRID, Transmission.AUTOMATIC, Color.LIGHT_GRAY, 246, true),
                new Car(40L, "Porsche", "Taycan", 2022, new BigDecimal("780000.00"), 9000, FuelType.ELECTRIC, Transmission.AUTOMATIC, Color.BLACK, 476, false)
        );
    }
}