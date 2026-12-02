package in.jsp;

import java.util.Map;

public class Restaurant {
	private String name;
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getLoc() {
		return loc;
	}
	public void setLoc(String loc) {
		this.loc = loc;
	}
	public Map<String, Double> getDishes() {
		return dishes;
	}
	public void setDishes(Map<String, Double> dishes) {
		this.dishes = dishes;
	}
	private String loc;
	private Map<String,Double> dishes;
}
