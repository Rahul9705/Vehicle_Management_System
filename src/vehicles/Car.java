package vehicles;

public class Car extends Vehicle{
	
    private String carType;
	private int noOfSeats;

	public Car(String regNo, String color, String brand,String carType,int noOfSeats) {
		super(regNo, color, brand);
		
		this.carType=carType;
		
		if(noOfSeats>=2 && noOfSeats<=8) {
			this.noOfSeats=noOfSeats;
		}else {
			this.noOfSeats=-1;
		}
	}
	
	@Override
	protected void displayInfo() {
		System.out.println("Car details");
		System.out.println("car type : "+carType);
		System.out.println("Car brand : "+brand);
		System.out.println("car color: "+color);
		System.out.println("car registration Number : "+regNo);
		System.out.println("Enter no.of Seats : "+noOfSeats);
	}
}
