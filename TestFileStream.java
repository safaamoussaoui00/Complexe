package Tp4ex5;
import java.nio.file.*;
import java.io.IOException;
import java.util.*;
import java.util.stream.*;


	

	public class TestFileStream {

	    public static void main(String[] args) throws IOException {

	    	Path path = Paths.get("test.txt");


	        List<String> mots = Files.lines(path)
	                .flatMap(ligne -> Arrays.stream(ligne.split("\\s+")))
	                .collect(Collectors.toList());

	        System.out.println("Nombre de mots = " + mots.size());

	        String motPlusLong = mots.stream()
	                .max(Comparator.comparingInt(String::length))
	                .orElse("");

	        System.out.println("Mot le plus long = " + motPlusLong);

	        System.out.println("Mots commençant par une voyelle :");
	        mots.stream()
	            .filter(m -> m.matches("(?i)^[aeiou].*"))
	            .forEach(System.out::println);
	    }
	}
