
public class Manager extends Employee{
	
	private double bonusRate;
	
	public Manager(String name,int wage,double bonusRate) {
		super(name,wage);
		this.bonusRate=bonusRate;
	}
	
	@Override
		
	public int payment() {
		
		double managerWage = getWage() * bonusRate;
	    
	    int managerHourlyWage = (int)(managerWage / 8);
	    
	    double total = (getWorkDay() * managerWage) + (getOverWork() * managerHourlyWage * 1.5);
	    
	    return (int) total;
	}

}
