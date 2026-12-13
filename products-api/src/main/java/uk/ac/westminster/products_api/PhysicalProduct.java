package uk.ac.westminster.products_api;

public class PhysicalProduct extends Product
        implements Discountable{
    private double dimensions;
    private String weightKG;

    public PhysicalProduct(){

    }

    public PhysicalProduct(Long id, String name, double price, double dimensions, String weightKG){
        super(id, name, price);
        this.dimensions=dimensions;
        this.weightKG=weightKG;
    }

    public double getDimensions(){
        return dimensions;
    }

    public String getWeightKG(){
        return weightKG;
    }

    @Override
    public String getSummary() {
        return "Physical: " + getName()
                + " | weight: " + weightKG;
    }

    private double discountedPrice;
    private boolean discountApplied;

    @Override
    public void applyDiscount(double rate) {
        if (!Double.isFinite(rate) || rate < 0 || rate > 0.20) {
            throw new IllegalArgumentException("Discount must be between 0 and 20%");
        }
        discountedPrice = getPrice() * (1 - rate);
        discountApplied = true;
    }

    @Override
    public double getDiscountedPrice() {
        return discountApplied ? discountedPrice : getPrice();
    }
}

