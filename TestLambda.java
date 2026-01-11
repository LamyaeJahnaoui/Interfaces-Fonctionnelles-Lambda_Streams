
public class TestLambda {

	public static void main(String[] args) {
		
		Operation addition=(a,b)-> a+b;
		Operation soustraction=(a,b)->a-b;
		Operation multiplication=(a,b)->a*b;
		Operation division=(a,b)-> {
			if(b==0) {
				System.out.println("impossible d'effectuer la devision");
				return 0;
			}
			return a/b;		
		};
		
	
		System.out.println("8+9="+addition.calculer(8.0, 9.0));
		System.out.println("18 - 9 ="+soustraction.calculer(18.0, 9.0));
		System.out.println("8 x 9 ="+multiplication.calculer(8.0, 9.0));
		System.out.println("8 / 9 = "+division.calculer(8.0, 9.0));
	}

}

//try catch a l interieur du code ou a l exterieur
/*Operation division=(a,b)->{
if (b!=0)
	return a/b;
	
else
	throw new ArithmeticException("Division par ");
	
	
};*/