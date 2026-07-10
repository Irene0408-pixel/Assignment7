
public class Employee  {
	
	private String name;
	private int wage;
	private int workDay;
	private int overWork;
	
	public Employee(String name,int wage) {
		this.name=name;
	    this.wage=wage; 
	    this.workDay=0;
		this.overWork=0;
		
	}
	
	public int getWage() {
		return wage;
	}
	
	public String getName() {
		return name;
	}
	
	public int getWorkDay() {
		return workDay;
	}
	
	public int getOverWork() {
		return overWork;
	}
	
	public void addWork(int hour) {
		this.workDay++;
		if(hour>8) {
			this.overWork+=(hour-8);
		}
	}
	
	public int payment() {
		int hourlyWage=wage/8;
		double total=(workDay*wage)+(overWork*1.5*hourlyWage);
		return(int)total;
	}

}
