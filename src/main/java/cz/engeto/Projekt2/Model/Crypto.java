package cz.engeto.Projekt2.Model;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;

public class Crypto {
    @Min(value = 0, message = "Hodnota nesmí být záporné číslo")
    private Integer id;
    @NotEmpty
    private String name;
    @NotEmpty
    private String symbol;
    @Min(value = 0, message = "Hodnota nesmí být záporné číslo")
    private double price;
    @Min(value = 0, message = "Hodnota nesmí být záporné číslo")
    private double quantity;

    public Crypto(Integer id, String name, String symbol, double price, double quantity) {
        this.id = id;
        this.name = name;
        this.symbol = symbol;
        this.price = price;
        this.quantity = quantity;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSymbol() {
        return symbol;
    }

    public void setSymbol(String symbol) {
        this.symbol = symbol;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public double getQuantity() {
        return quantity;
    }

    public void setQuantity(double quantity) {
        this.quantity = quantity;
    }
}
