package vehicles;

abstract class Vehicle {
	
	protected String regNo;
	protected String color;
	protected String brand;
	
	public Vehicle(String regNo,String color,String brand) {
		
		boolean regNoStatus=VehicleValidation.verifyRegNo(regNo);
		boolean colorStatus=VehicleValidation.verifyColor(color);
	
	if(regNoStatus) {
		this.regNo=regNo;
	    }else {
	    	System.out.println("invalid registered number");
	    }
	if(colorStatus) {
		this.color=color;
	}else {
		System.out.println("Invalid color");
	}
	this.brand=brand;
	}	
	
	protected abstract void displayInfo();

}
