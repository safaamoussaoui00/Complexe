package tp4ex2;
import java.util.*;
import java.util.Arrays;
import java.util.List;
import java.util.function.Function;
import java.util.function.Predicate;


public class TestFunction {

	public static void main(String[] args) {
		List<String>noms=Arrays.asList("safaa", "ahmed", "yassine");
		
		Function<String,String> enMajuscules=s-> s.toUpperCase();
		Function<String,Integer>longueur= s-> s.length();
		noms.stream()
             .map(enMajuscules)
             .forEach(System.out::println);
		noms.stream()
            .map(longueur)
            .forEach(System.out::println);
}


	}


