package dependency_injection.demo;

import org.springframework.stereotype.Component;

@Component
public class Laptop {
    private int LaptopID;
    private String brand;

    public int getLaptopID() {
        return LaptopID;
    }

    public void setLaptopID(int laptopID) {
        LaptopID = laptopID;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public void compile(){
        System.out.println("Laptop compiled");
    }
}
