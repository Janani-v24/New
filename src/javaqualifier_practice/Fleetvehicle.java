package javaqualifier_practice;

public class Fleetvehicle {
	String vehicleid;
	String vehicleType;
	int fuelEfficiency;
	int 	maxLoadCapacity;
	 
	public Fleetvehicle(String vehicleid,String vehicleType,int fuelEfficiency, int maxLoadCapacity) {
		this.vehicleid=vehicleid;
		this.vehicleType=vehicleType;
		this.fuelEfficiency=fuelEfficiency;
		this.maxLoadCapacity=maxLoadCapacity;
	}
	
	public String getVehicleid() {
		return vehicleid;
	}

	public void setVehicleid(String vehicleid) {
		this.vehicleid = vehicleid;
	}

	public String getVehicleType() {
		return vehicleType;
	}

	public void setVehicleType(String vehicleType) {
		this.vehicleType = vehicleType;
	}

	public int getFuelEfficiency() {
		return fuelEfficiency;
	}

	public void setFuelEfficiency(int fuelEfficiency) {
		this.fuelEfficiency = fuelEfficiency;
	}

	public int getMaxLoadCapacity() {
		return maxLoadCapacity;
	}

	public void setMaxLoadCapacity(int maxLoadCapacity) {
		this.maxLoadCapacity = maxLoadCapacity;
	}

	public static Fleetvehicle verifyVehicleDetails(String vehicleDetails)throws InvalidVehicleException {
		try {
		String[] d=vehicleDetails.split(":");
		String vid=d[0].trim();
		String vtype=d[1].trim();
		int fuel=Integer.parseInt(d[2].trim()); 
		int max=Integer.parseInt(d[3].trim());
		
		if(!(vid.matches("^VH/\\d{5}$")) ){      
			throw new InvalidVehicleException("Invalid vehicle details");
			  
		}  
		if(!(vtype.equals("Truck") || vtype.equals("Van") || vtype.equals("Bus") ||vtype.equals("Pickup") || vtype.equals("SUV"))) {
			throw new InvalidVehicleException("Invalid vehicle details");
		}
	if((fuel<=0)) {
		throw new InvalidVehicleException("Invalid vehicle details");
	}
	if((max<=0)) {
		throw new InvalidVehicleException("Invalid vehicle details");
	}
		return new Fleetvehicle(vid,vtype,fuel,max);  
		 
	} catch(Exception e){
		throw new InvalidVehicleException("Invalid vehicle details");
	}

	}
}
