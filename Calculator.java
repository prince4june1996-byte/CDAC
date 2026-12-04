
public class Calculator implements ICalculator {
	private int a;
	private int b;

	
	
	public Calculator() {
		super();
		
	}

	

	public Calculator(int a, int b) {
		super();
		this.a = a;
		this.b = b;
	}



	public double Add(int a, int b) {
		
		return a+b;
	}


	public double subtract(int a, int b) {
		
		return a-b;
	}
	public double multiply(int a, int b) {
		return a*b;
	}

	
	public double divide(int a, int b) {
		return a/b;
	}

	public double difference(double a, double b) {
		
		return |a-b|;
	}

}


	

