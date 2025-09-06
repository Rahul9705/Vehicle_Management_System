package vehicles;

public class VehicleValidation {
	
	public static boolean verifyRegNo(String regNo) {
		boolean condition=false;
	
		if(regNo.length()!=10) {
			condition=false;
			
				int first=regNo.charAt(0);
				int second=regNo.charAt(1);
				
				boolean isAP=(first=='A' && second=='P');
				boolean isTS=(first=='T' && second=='s');
				boolean isKA=(first=='k' && second=='A');
				
				if(!isAP || !isTS || !isKA) {
					return false;
				}
				
			for(int i=2;i<4;i++) {
				if(i<0 || i>9) {
					return false;
				}
			}
			for(int i=4;i<6;i++) {
				if(i<'A'||i>'Z') {
					return false;
				}
			}
			for(int i=6;i<=10;i++) {
				if(i<1||i>9) {
					return false;
				}
			}
		}
		return true;
	}
	
	public static boolean verifyColor(String color) {
		
		String[]choice= {"red","black","yellow","green"};
		
		for(String value:choice) {
			if(value.equalsIgnoreCase(color)) {
				return true;
			}
		}
		return false;
	}

}
