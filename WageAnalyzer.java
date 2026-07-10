import java.util.ArrayList;

public class WageAnalyzer implements Analyzer{
	
	private ArrayList<Employee> employees;
	
	@Override
	public void addE(ArrayList<Employee>employees) {
		this.employees=employees;
	}
	
	@Override 
	public int count( ) {
		return employees.size();
	}
	
	@Override
	public int sum() {
		int total=0;
		for(Employee e:employees) total+=e.payment();
		return total;
	}
	
	@Override
	public double avg() {
		return count()==0?0:sum()/count();
	}
	
	@Override
	public int max() {
		int max=0;
		for(Employee e:employees) {
			if(e.payment()>max) max=e.payment();
		}
		return max;
	}
	
	@Override
	public void getInfo() {
		System.out.println("<Wage info>");
		System.out.printf("%20s%10d\n","Employees:",count());
		System.out.printf("%20s%10d\n","Total payment:",sum());
		System.out.printf("%20s%10.2f\n","Average payment:",avg());
		System.out.printf("%20s%10d\n","Max payment:",max());
	}

}
