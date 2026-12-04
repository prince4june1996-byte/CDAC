
public class ScientificCalculator implements IScientificCalculator {

	@Override
	public double Add(int a, int b) {
		
		return a+b;
	}

	@Override
	public double subtract(int a, int b) {
		
		return a-b;
	}

	@Override
	public double multiply(int a, int b) {
		
		return a*b;
	}

	@Override
	public double divide(int a, int b) {
		
		return a/b;
	}

	@Override
	public double sin(double angle) {
	
		return Math.sin(Math.toRadians(angle));
	}

	@Override
	public double cos(double angle) {
		
		return Math.cos(Math.toRadians(angle));
	}


	public double tan(double angle) {
		
	return Math.tan(Math.toRadians(angle));
	}

	public ScientificCalculator() {
		super();
		
	}

	
	
	
	

}
