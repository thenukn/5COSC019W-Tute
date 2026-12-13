package uk.ac.westminster.products_api;

public class DigitalProduct extends Product
        implements Discountable{

    private String downloadUrl;
    private double fileSizeMB;

    // no-arg constructor -Jackson needs this to build
    //an object from an incooming JSON request body

    public DigitalProduct(){

    }

    public DigitalProduct(Long id,String name, double price, String downloadUrl, double fileSizeMB) {
        super(id,name,price); //Must be the first statement
        this.downloadUrl=downloadUrl;
        this.fileSizeMB=fileSizeMB;
    }

    public String getDownloadUrl(){
        return downloadUrl;
    }

    public double getFileSizeMB(){
        return fileSizeMB;
    }

    @Override
    public String getSummary() {
        return "Digital: " + getName()
                + " | Download: " + downloadUrl;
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
