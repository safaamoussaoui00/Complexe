package TP4ex3;
import java.util.*;
import java.util.stream.*;
import java.nio.file.*;
import java.io.IOException;

public class TestStream {

    public static void main(String[] args) throws IOException {
    	List<Etudiant> etudiants = Arrays.asList(
    	        new Etudiant("Amine", 12),
    	        new Etudiant("Yassine", 9),
    	        new Etudiant("Yasser", 15),
    	        new Etudiant("Ahmad", 18)
    	);

    
    	List<Etudiant> admis = etudiants.stream()
    	        .filter(e -> e.getMoyenne() > 10)
    	        .collect(Collectors.toList());

    	
    	admis.stream()
    	     .sorted((e1, e2) -> Double.compare(e2.getMoyenne(), e1.getMoyenne()))
    	     .forEach(e -> System.out.println(e.getNom() + " " + e.getMoyenne()));

    
    	admis.stream()
    	     .map(e -> e.getNom().toUpperCase())
    	     .forEach(System.out::println);

    	
    	double moyenneGenerale = etudiants.stream()
    	        .mapToDouble(Etudiant::getMoyenne)
    	        .average()
    	        .orElse(0);

    	System.out.println("Moyenne générale = " + moyenneGenerale);
    	Map<String, List<Etudiant>> parMention =
    	        etudiants.stream()
    	                 .collect(Collectors.groupingBy(Etudiant::getMention));

    	System.out.println(parMention);
    	DoubleSummaryStatistics stats =
    	        etudiants.stream()
    	                 .mapToDouble(Etudiant::getMoyenne)
    	                 .summaryStatistics();

    	System.out.println("Min = " + stats.getMin());
    	System.out.println("Max = " + stats.getMax());
    	System.out.println("Moyenne = " + stats.getAverage());
    	List<Etudiant> etudiantsNotes = Arrays.asList(
    	        new Etudiant("Amine", 12, Arrays.asList(10, 12, 14)),
    	        new Etudiant("Yasser", 15, Arrays.asList(15, 16, 14))
    	);

    	etudiantsNotes.stream()
    	        .flatMap(e -> e.getNotes().stream())
    	        .forEach(System.out::println);

    }}
