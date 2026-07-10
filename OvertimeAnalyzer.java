import java.util.ArrayList;

public class OvertimeAnalyzer implements Analyzer {
	
	private ArrayList<Employee> employees;
	
	@Override
	public void addE(ArrayList<Employee>employees) {
		this.employees=employees;
	}
	
	@Override
	public int count() {
		 int count=0;
		 for(Employee e:employees) {
			 if(e.getOverWork()>0) {
				 count++;
			 }
		 }
		 return count;
	}
	
	@Override
	public int sum() {
		int total=0;
		 for(Employee e:employees)total+=e.getOverWork();//total overwork hours
		 return total;
	}
	
	@Override
	public double avg() {
		return count()==0?0:(double)sum()/count();
	}
	
	@Override
	public int max() {
		int max=0;
		for(Employee e:employees) {
			if(e.getOverWork()>max)max=e.getOverWork();
		}
		return max;
		// overTime max
	}
	
	@Override
	public void getInfo() {
		System.out.println("<Over work info>");
		System.out.printf("%20s%10d\n","Employees:",count());
		System.out.printf("%20s%10d\n","Total hours:",sum());
		System.out.printf("%20s%10.2f\n","Average hours:",avg());
		System.out.printf("%20s%10d\n","Max hours:",max());
	}

}
