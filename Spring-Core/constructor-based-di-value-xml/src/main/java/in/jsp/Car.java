package in.jsp;

public class Car {
	public String getModel() {
		return model;
	}
	public String getColor() {
		return color;
	}
	public double getPrice() {
		return price;
	}
	public String getBrand() {
		return brand;
	}
	private String model;
	private String color;
	private double price;
	private String brand;
	public Car(String model, String color, double price, String brand) {
		super();
		this.model = model;
		this.color = color;
		this.price = price;
		this.brand = brand;
	}
	
}
