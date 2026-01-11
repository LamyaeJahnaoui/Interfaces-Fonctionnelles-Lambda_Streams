import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.function.Predicate;
import java.util.function.Function;

public class Standard_InterfaceTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		List<Integer> nbres= new ArrayList<>();
		nbres.add(12);
		nbres.add(7);
		nbres.add(16);
		nbres.add(4);
		
		Predicate<Integer> estpair= n-> n%2==0;//instantation
		Predicate<Integer> estsup10= n -> n>10;
		
		List<Integer> listPairs=new ArrayList<>();
		List<Integer> listSup10=new ArrayList<>();
		
		for ( Integer n : nbres) {
			if(estpair.test(n))
				listPairs.add(n);
			if(estsup10.test(n))
				listSup10.add(n);
		}
		List<String> strings= new ArrayList<>();
		strings.add("food");
		strings.add("fire");
		strings.add("water");
		
		Function<String,String> majiscule= v->v.toUpperCase();
		Function<String,Integer> longueur= v->v.length();
		
		List<String> enMajiscule=new ArrayList<>();
		List<Integer> Longueur=new ArrayList<>();
		
		for(String s:strings) {
			
			enMajiscule.add(majiscule.apply(s));
			Longueur.add(longueur.apply(s));
		}
		
		
		System.out.println("Liste des nbs pairs " +listPairs);
		System.out.println("Liste des nbs superierus a 10 " +listSup10);
		System.out.println("Liste en majiscules " +enMajiscule);
		System.out.println("Liste de longueur  " +Longueur);
		

		 List<Etudiant> etudiants = new ArrayList<>();
		 etudiants.add(new Etudiant("Ali", 14.5, 21));
	     etudiants.add(new Etudiant("Sara", 16.0, 20));
	     etudiants.add(new Etudiant("Omar", 12.0, 22));

	     Collections.sort(etudiants, new ComparateurMoyenne());

	     System.out.println(etudiants);

	        
	}

}
