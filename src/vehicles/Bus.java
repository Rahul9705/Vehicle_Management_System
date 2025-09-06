package vehicles;

public class Bus extends Vehicle{
	
	private int totalSeats;
	private int bookedSeats; 

	public Bus(String regNo, String color, String brand,int totalSeats,int bookedSeats) {
		super(regNo, color, brand);
		
		this.totalSeats=totalSeats;
		this.bookedSeats=bookedSeats;
	}
		
		public void bookSeat() {
		
	        if(totalSeats>0) {
	        	bookedSeats++;
	        	System.out.println("Seat is booked");
	        }else {
	        	System.out.println("Seats are not available");
	        }
		}
		
		public void cancelSeat() {
			if(bookedSeats>0) {
				totalSeats--;
				System.out.println("Seat cancelled succesfully");
			}else {
				System.out.println("no bookes Seats availabel");
			}
		}
		
		public void Availableseats() {
			System.out.println("Available seats"+(bookedSeats-totalSeats));
		}

	@Override
	protected void displayInfo() {
		
		System.out.println("bus RegNo : "+regNo);
		System.out.println("bus color : "+color);
		System.out.println("bus brand : "+brand);
		System.out.println("total seats : "+totalSeats);
		System.out.println("booked seats : "+bookedSeats);
		
	}
}
