
public class CalculatorDemo {

	public static void main(String[] args) {
	
        ICalculator c1 = new Calculator();
         System.out.println("The sum is : " +c1.Add(55, 78)); 
         System.out.println("The difference is : " +c1.subtract(556, 78)); 
         System.out.println("The Product is : " +c1.multiply(15, 8)); 
         System.out.println("The division is : " +c1.divide(550, 78)); 
	 System.out.println("The division is : " +c1.difference(550, 78));	
         
	}

}
