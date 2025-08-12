package genericsExercise;

public class Borrower <T extends Number> extends CatalogItem<T> {

	public Borrower(T id, String name) {
		super(id, name);
	}
	
	
}
