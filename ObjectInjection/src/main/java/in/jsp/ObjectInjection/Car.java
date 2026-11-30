package in.jsp.ObjectInjection;

public class Car {

	private Engine engine;



	public void setEngine(Engine engine) {
		this.engine = engine;
	}



	public Engine getEngine() {
		return engine;
	}

	public void drive() {
		engine.start();
		System.out.println("Drive car");
	}

}
