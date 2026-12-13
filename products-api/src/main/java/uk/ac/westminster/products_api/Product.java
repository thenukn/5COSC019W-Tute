package uk.ac.westminster.products_api;

public abstract class Product {

    private Long id;
    private String name;
    private double price;

    public Product(){

    }

    public Product(Long id, String name, double price) {
        this.id= id;
        this.name=name;
        setPrice(price);

    }

    //tute 5
    public abstract String getSummary();


    //


    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setPrice(double price) {
        if (!Double.isFinite(price) || price < 0) {
            throw new IllegalArgumentException("Price must be a finite, non-negative value");
        }
        this.price = price;
    }

    public void setName(String name) {
        this.name = name;
    }


}





