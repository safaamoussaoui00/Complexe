package tp4ex2;
import java.util.*;
public class TestComparator {

	public static void main(String[] args) {
		List<Homme>hommes=Arrays.asList( new Homme("Yassine",22),
				new Homme("Ahmed",23),
				new Homme("Amine",30));
		hommes.sort((h1, h2)->h2.age-h1.age);
		hommes.forEach(h->
		System.out.println(h.nom+":"+h.age));

	}

}
