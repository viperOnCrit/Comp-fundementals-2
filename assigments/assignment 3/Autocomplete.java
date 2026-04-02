
//import java.util.Collection;
//import java.util.Collections;
//import java.text.CollationElementIterator;
import java.util.Arrays;

/**
 * Autocomplete.
 */
public class Autocomplete {

	private Term[] terms;

	/**
	 * Initializes a data structure from the given array of terms.
	 * This method throws a NullPointerException if terms is null.
	 */
	public Autocomplete(Term[] terms) {
		if (terms == null) {
			throw new NullPointerException("cannot create with Autocomplete with null terms");
		}
		this.terms = terms;
	}

	/**
	 * Returns all terms that start with the given prefix, in descending order of
	 * weight.
	 * This method throws a NullPointerException if prefix is null.
	 */
	public Term[] allMatches(String prefix) {
		Term[] result = {};

		// find the terms with the given prefix
		for (Term term : terms) {
			if (term.getQuery().contains(prefix)) {
				// add term to result
				result = Arrays.copyOf(result, result.length + 1);
				result[result.length - 1] = term;
			}
		}

		// sort result by descending order of weight
		Arrays.sort(result, Term.byDescendingWeightOrder());
		return result;
	}

}
