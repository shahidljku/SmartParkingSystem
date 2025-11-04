import java.util.*;
import java.time.*;
class Vehicle
{
	String vnumber;
	String vtype;
	LocalDateTime entryTime;  
	
}
class Calculate_fee
{
	
	static double calculatefee(String vtype,double duration) //it is made static because static method can be accessed without object 
															// so it can be called from Managevehicles class methods without an object
	{
		double charge;
	double fee;
		switch(vtype)
		{
		case "car":
					charge=100;
					fee=charge*duration;
					return fee;
		case "bike":
					charge=50;
					fee=charge*duration;
					return fee;
		case "truck":
						charge=200;
						fee=charge*duration;
						return fee;
		default:
					System.out.println("Invalid Vehicle type!");
					return -1;
		}
	}
}
class Managevehicles
{
	Scanner sc= new Scanner(System.in);
	List <Vehicle> vehicles=new ArrayList<>();
	void addvehicle()
	{
	
	Vehicle v= new Vehicle();
	System.out.print("Enter Vehicle number: ");
	String vnumber= sc.nextLine().toUpperCase();
	if(!vnumber.matches("^[A-Z0-9]{5,12}$"))
		{
			System.out.println("Invalid vehicle number! Enter valid number.");
			return;
		}
	v.vnumber=vnumber;
	System.out.print("Enter Vehicle type (Car/Bike/Truck)");
	String vtype=sc.nextLine().toLowerCase();
	if(vtype.equals("car") || vtype.equals("bike") ||vtype.equals("truck"))
	{
	v.vtype=vtype;
	}
	else
	{
		System.out.println("Invalid vehicle type!");
		return;
	}
	
	v.entryTime= LocalDateTime.now();
	vehicles.add(v);
	System.out.println("Vehicle added successfully.");
	}
	void removevehicle()
	{
	System.out.print("Enter vehicle number to remove: ");
	
	String vnumber=sc.nextLine().toUpperCase(); 
	Vehicle removeVehicle=null;
	for(Vehicle v:vehicles)
	{
		if(v.vnumber.equalsIgnoreCase(vnumber))
		{
		removeVehicle=v;
		break;
		}
	}
	if(removeVehicle!=null)
	{
	calculatefee(removeVehicle);
	vehicles.remove(removeVehicle);
	System.out.println("Vehicle "+vnumber+" removed Successfully.");
	}
	else
	{
	System.out.println("Vehicle with Number "+vnumber+" not found.");
	}
	}
	void showallvehicles()
	{
		if(vehicles.isEmpty())
		{
			System.out.println("No vehicle is parked currently");
		}
		else
		{
				
				System.out.println("All parked vehicles details: ");
			for(Vehicle v: vehicles)
			{
				System.out.println("Vehicle Number: "+v.vnumber);
				System.out.println("Vehicle type: "+v.vtype);
				System.out.println("Entry time: "+v.entryTime);
				System.out.println("-----------------------------");
			}
		}
	}
	void calculatefee(Vehicle v)
	{
	LocalDateTime exitTime=LocalDateTime.now();  // stores current time
	Duration durationmin=Duration.between(v.entryTime,exitTime);  // here duration is calculated as a Duration object representing elapsed time between entryTime and exitTime
																  // v.entryTime is used because entryTime is variable of class Vehicle and is calles using object v of class vehicle
	double durationHours= durationmin.toMinutes()/60.0;   //durationmin.toMinutes() converts the Duration to total minutes before converting to fractional hours".
														  // toMinutes() is used to extract minutes from varible durationmin which has datatype Duration so
														  //it is converted to minutes since Duration datatype cannot be divided by number(60.0)
	double fee=Calculate_fee.calculatefee(v.vtype,durationHours);
	if(fee!=-1)
	{
		
	
	System.out.printf("Parking duration: %.2f hours\n", durationHours);
	System.out.printf("Parking fee: ₹%.2f\n", fee);
	}
	}
	public static void main(String[] args)
	{
		Scanner sc= new Scanner(System.in);
		Managevehicles manager= new Managevehicles();
		int choice=-1;
		while(choice!=0)
		{
			System.out.println("===========================");
			System.out.println("Press 1: To add vehicle\nPress 2: To Remove vehicle\nPress 3: To see all parked Vehicles\nPress 4: To Calculate Parking charge for a vehicle");
			System.out.println("Press 0: To exit");
			System.out.print("Choice: ");
			try
			{
			choice= sc.nextInt();
			sc.nextLine();
			}catch(InputMismatchException e){
				System.out.println("Invalid input.Please enter a number.");
				sc.nextLine();
				choice=-1;
			}
			switch(choice)
			{
				case 1: manager.addvehicle();
						break;
				case 2: manager.removevehicle();
						break;
				case 3: manager.showallvehicles();
						break;
				case 4: System.out.println("Enter vehicle number whose current charges needed: ");
						String vnumber=sc.nextLine();
						Vehicle v_found=null;
						for(Vehicle v:manager.vehicles)
						{
							if(v.vnumber.equalsIgnoreCase(vnumber))
							{
								v_found=v;
								break;
							}
						}
						if(v_found!=null)
						{
							manager.calculatefee(v_found);
						}
						else
						{
							  System.out.println("Vehicle not found.");
						}
							
						break;
			
				case 0: System.out.println("Exiting...");
						break;
				default: System.out.println("Invalid choice!");
						break;
			}
			
			
			
		}
	}
}