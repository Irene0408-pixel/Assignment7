import java.util.ArrayList;

public interface Analyzer {
	
	abstract void addE(ArrayList<Employee> employees);
	
	abstract int count();
	
	abstract int sum();
	
	abstract double avg();
	
	abstract int max();
	
	abstract void getInfo();
	

}
