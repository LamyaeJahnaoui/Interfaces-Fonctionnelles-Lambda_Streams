
import java.util.List;
import java.util.ArrayList;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.DoubleSummaryStatistics;

public class TestOperationsAvancees {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		List<Etudiant> etd=new ArrayList<>();
		etd.add(new Etudiant("Alia",12,"AB",List.of("java","js","uml")));
		etd.add(new Etudiant("Imane",19,"TB",List.of("dev web","python")));
		etd.add(new Etudiant("Salima",16,"TB",List.of("Ml","poo")));
		etd.add(new Etudiant("Mahmoud",10,"P",List.of("java","jee")));
		etd.add(new Etudiant("Hiba",15,"B",List.of("python","php")));
		etd.add(new Etudiant("Sana",14,"B",List.of("js","html","css")));
		
		Map<String, List<Etudiant>> groupe = etd.stream()
	                .collect(Collectors.groupingBy(e->e.getMension()));

	     System.out.println("liste des etdudiant grouper par mention: ");
	     groupe.forEach((mention, liste) -> {
	            System.out.println("Mention " + mention + " :");
	            liste.forEach(e ->
	                System.out.println("  - " + e.getNom())
	            );
	        });
	     
	     
	     DoubleSummaryStatistics stats =
	    	        etd.stream()
	    	           .mapToDouble(Etudiant::getMoyenne)
	    	           .summaryStatistics();

	    	System.out.println("Note minimale : " + stats.getMin());
	    	System.out.println("Note maximale : " + stats.getMax());
	    	System.out.println("Moyenne générale : " + stats.getAverage());
	    	
	    List<String> toutesMatieres =
	                 etd.stream()
	                    .flatMap(e -> e.getMatieres().stream())
	                    .distinct()
	                    .toList();

	    System.out.println("=== Toutes les matières ===");
	    System.out.println(toutesMatieres);

	}

}
