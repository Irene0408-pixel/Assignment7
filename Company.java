import java.util.ArrayList;

public class Company {
	private String name;
	private int hour;
	private ArrayList <Employee> employees;
	
	public Company(String name) {
		this.name=name;
		this.employees=new ArrayList<>();
	}
	
	public void addE(Employee employee) {
		this.employees.add(employee);
	}
	
	public void addWork(String name,int hour) {
		boolean found=false;
		for(Employee e:employees) {
			if(e.getName().equals(name)) {
				e.addWork(hour);
				found=true;
				break;
			}
		}
		if(!found)System.out.println("The employee is not found.");
	}
	
	public void callA(Analyzer a) {
		a.addE(employees);
		a.getInfo();
	}
	
	public void getInfo() {
		System.out.println("<Company: "+name+">");
		System.out.printf("%10s%10s%10s%10s%10s\n","Name","WorkDay","OverTime","Wage","Title");
		for(Employee e:employees) {
			String title=(e instanceof Manager)?"manager":"staff";
			System.out.printf("%10s%10s%10s%10s%10s\n",e.getName(),e.getWorkDay(),e.getOverWork(),e.payment(),title);
		}
	}

}
