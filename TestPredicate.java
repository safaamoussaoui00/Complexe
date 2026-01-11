package tp4ex2;
import java.util.*;
import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;

public class TestPredicate {
	public static void main(String[] args) {
		List<Integer>nombres=Arrays.asList(5, 3, 16, 20);
		Predicate<Integer>estPair=n -> n %2==0;
		Predicate<Integer> superieurA10= n-> n>10;
	nombres.stream()
            .filter(estPair.and(superieurA10))
            .forEach(System.out::println);
}
}
