package vehicles;

public class Bike extends Vehicle{
	
	
	private int fuel;
	private int fuelCapacity;
	
	public Bike(String regNo, String color, String brand,int fuelCapacity) {
		super(regNo, color, brand);
		
		this.fuelCapacity=fuelCapacity;
		this.fuel=fuelCapacity;		
	}
	
	public void drive() {
		if(fuel>75) {
			fuel=fuel-75;
			System.out.println("Riding bike fuel left is "+fuel);
		}else {
			System.out.println("fuel is low "+fuel);
		}
	}
	
	public void fuelStatus() {
		System.out.println("Fuel status : "+fuel);
	}

	@Override
	protected void displayInfo() {
		System.out.println("Car details");
		System.out.println("Car fuel Capacity : "+fuelCapacity);
		System.out.println("Car brand : "+brand);
		System.out.println("car color: "+color);
		System.out.println("car registration Number : "+regNo);
	}
}
